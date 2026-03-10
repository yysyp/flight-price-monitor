#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
通用机票价格爬虫框架
支持多平台：携程、飞猪、去哪儿等
集成监控、提醒功能
"""

from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.chrome.service import Service
from selenium.webdriver.chrome.options import Options
import time
import json
from datetime import datetime, timedelta
import logging
import smtplib
from email.mime.text import MIMEText
from email.header import Header
from typing import Dict, List, Optional
import re
import os

# 配置日志
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.FileHandler('flight_scraper.log', encoding='utf-8'),
        logging.StreamHandler()
    ]
)
logger = logging.getLogger(__name__)


class FlightScraper:
    """机票价格爬虫"""
    
    def __init__(self, config: Dict):
        """
        初始化爬虫
        
        Args:
            config: 配置字典
        """
        self.config = config
        self.driver = None
        self.headless = config.get('headless', True)
        self.departure = config.get('departure', 'SHA')
        self.destination = config.get('destination', 'CAN')
        self.budget = config.get('budget', 500)
        self.check_interval = config.get('check_interval', 3600)
        self.platform = config.get('platform', 'ctrip')  # ctrip 或 fliggy
        
        logger.info(f"初始化爬虫：{self.departure} -> {self.destination}")
        logger.info(f"平台：{self.platform}，预算：{self.budget}元")
        
    def setup_driver(self):
        """设置浏览器驱动"""
        try:
            chrome_options = Options()
            
            if self.headless:
                chrome_options.add_argument('--headless')
            
            # 设置浏览器选项
            chrome_options.add_argument('--no-sandbox')
            chrome_options.add_argument('--disable-dev-shm-usage')
            chrome_options.add_argument('--disable-gpu')
            chrome_options.add_argument('--window-size=1920,1080')
            chrome_options.add_argument('--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36')
            
            # 禁用图片加载
            prefs = {
                'profile.managed_default_content_settings.images': 2
            }
            chrome_options.add_experimental_option('prefs', prefs)
            
            self.driver = webdriver.Chrome(options=chrome_options)
            self.driver.implicitly_wait(10)
            
            logger.info("浏览器驱动初始化成功")
            
        except Exception as e:
            logger.error(f"浏览器驱动初始化失败: {str(e)}")
            raise
    
    def get_url(self, date: str) -> str:
        """
        根据平台获取URL
        
        Args:
            date: 日期
            
        Returns:
            URL字符串
        """
        if self.platform == 'ctrip':
            return f"https://flights.ctrip.com/online/list/oneway-{self.departure}-{self.destination}?depdate={date}&cabin=y_s_0"
        elif self.platform == 'fliggy':
            return f"https://www.fliggy.com/flight/search/?depCity={self.departure}&arrCity={self.destination}&depDate={date}"
        else:
            raise ValueError(f"不支持的平台: {self.platform}")
    
    def search_flights(self, date: str) -> List[Dict]:
        """
        搜索航班信息
        
        Args:
            date: 日期 (YYYY-MM-DD)
            
        Returns:
            航班信息列表
        """
        try:
            url = self.get_url(date)
            logger.info(f"访问URL: {url}")
            
            self.driver.get(url)
            time.sleep(8)
            
            # 处理可能的弹窗
            self._handle_popups()
            
            # 等待页面加载
            flights = self._parse_page()
            
            logger.info(f"成功获取 {len(flights)} 个航班信息")
            return flights
            
        except Exception as e:
            logger.error(f"搜索航班失败: {str(e)}")
            return []
    
    def _handle_popups(self):
        """处理弹窗"""
        try:
            # 尝试关闭各种弹窗
            close_selectors = [
                '.close', '[class*="close"]', '[aria-label="close"]',
                '.modal-close', '.popup-close', '[class*="modal-close"]'
            ]
            
            for selector in close_selectors:
                try:
                    elements = self.driver.find_elements(By.CSS_SELECTOR, selector)
                    for elem in elements:
                        if elem.is_displayed():
                            elem.click()
                            logger.info("关闭了弹窗")
                            time.sleep(0.5)
                except:
                    continue
        except:
            pass
    
    def _parse_page(self) -> List[Dict]:
        """解析页面"""
        flights = []
        
        try:
            # 获取页面源码
            page_source = self.driver.page_source
            
            # 方法1: 尝试使用CSS选择器解析
            selectors = [
                '.flight-item', '.search-item',
                '[class*="flightList"] > div', '[class*="ticket"]'
            ]
            
            for selector in selectors:
                try:
                    items = self.driver.find_elements(By.CSS_SELECTOR, selector)
                    if items:
                        logger.info(f"使用选择器 {selector} 找到 {len(items)} 个元素")
                        for item in items:
                            flight = self._parse_flight_element(item)
                            if flight:
                                flights.append(flight)
                        break
                except:
                    continue
            
            # 方法2: 如果选择器失败，尝试解析源码
            if not flights:
                logger.info("尝试从页面源码解析")
                flights = self._parse_from_source(page_source)
            
        except Exception as e:
            logger.error(f"解析页面失败: {str(e)}")
        
        return flights
    
    def _parse_flight_element(self, element) -> Optional[Dict]:
        """解析航班元素"""
        try:
            text = element.text
            
            # 提取信息
            airline = self._extract_airline(text)
            flight_no = self._extract_flight_no(text)
            departure_time, arrival_time = self._extract_times(text)
            price = self._extract_price(text)
            
            if price > 0:
                return {
                    'airline': airline,
                    'flight_no': flight_no,
                    'departure_time': departure_time,
                    'arrival_time': arrival_time,
                    'price': price,
                    'platform': self.platform,
                    'crawl_time': datetime.now().strftime('%Y-%m-%d %H:%M:%S')
                }
        except:
            pass
        
        return None
    
    def _parse_from_source(self, source: str) -> List[Dict]:
        """从源码解析"""
        flights = []
        
        try:
            # 提取价格
            price_pattern = r'[¥￥]\s*(\d{3,4})'
            prices = re.findall(price_pattern, source)
            
            # 提取时间
            time_pattern = r'\d{1,2}:\d{2}'
            times = re.findall(time_pattern, source)
            
            # 提取航班号
            flight_no_pattern = r'[A-Z]{2}\d{4}'
            flight_nos = re.findall(flight_no_pattern, source)
            
            # 组装数据
            min_len = min(len(prices), len(times) // 2, len(flight_nos))
            
            for i in range(min_len):
                flights.append({
                    'airline': '未知',
                    'flight_no': flight_nos[i] if i < len(flight_nos) else '未知',
                    'departure_time': times[i*2] if i*2 < len(times) else '未知',
                    'arrival_time': times[i*2+1] if i*2+1 < len(times) else '未知',
                    'price': int(prices[i]) if i < len(prices) else 0,
                    'platform': self.platform,
                    'source': 'html_source',
                    'crawl_time': datetime.now().strftime('%Y-%m-%d %H:%M:%S')
                })
            
        except Exception as e:
            logger.error(f"从源码解析失败: {str(e)}")
        
        return flights
    
    def _extract_airline(self, text: str) -> str:
        """提取航空公司"""
        airlines = ['东方航空', '南方航空', '中国国航', '春秋航空', '吉祥航空', 
                    '海南航空', '厦门航空', '山东航空', '四川航空', '深圳航空']
        for airline in airlines:
            if airline in text:
                return airline
        return '未知'
    
    def _extract_flight_no(self, text: str) -> str:
        """提取航班号"""
        match = re.search(r'[A-Z]{2}\d{4}', text)
        return match.group() if match else '未知'
    
    def _extract_times(self, text: str) -> tuple:
        """提取起降时间"""
        matches = re.findall(r'\d{1,2}:\d{2}', text)
        if len(matches) >= 2:
            return matches[0], matches[1]
        return '未知', '未知'
    
    def _extract_price(self, text: str) -> int:
        """提取价格"""
        match = re.search(r'[¥￥]\s*(\d{3,4})', text)
        return int(match.group(1)) if match else 0
    
    def filter_deals(self, flights: List[Dict]) -> List[Dict]:
        """筛选优惠航班"""
        deals = []
        
        for flight in flights:
            # 价格低于预算
            if flight['price'] <= self.budget:
                # 筛选白天时段
                if self._is_daytime(flight['departure_time']):
                    deals.append(flight)
        
        return deals
    
    def _is_daytime(self, time_str: str) -> bool:
        """判断是否白天"""
        try:
            hour = int(time_str.split(':')[0])
            return 6 <= hour < 18
        except:
            return True
    
    def send_email(self, deals: List[Dict], date: str):
        """发送邮件通知"""
        if not self.config.get('email'):
            return
        
        try:
            email_cfg = self.config['email']
            subject = f"【机票优惠提醒】{date} {self.departure}->{self.destination} 发现{len(deals)}个优惠航班"
            
            content = f"""
            <html>
            <body>
                <h2>🎉 机票优惠提醒</h2>
                <p><strong>航线：</strong>{self.departure} -> {self.destination}</p>
                <p><strong>日期：</strong>{date}</p>
                <p><strong>平台：</strong>{self.platform}</p>
                <p><strong>预算：</strong>{self.budget}元</p>
                <hr>
                <h3>优惠航班：</h3>
                <table border="1" cellpadding="10" cellspacing="0">
                    <tr style="background-color:#f0f0f0;">
                        <th>航空公司</th>
                        <th>航班号</th>
                        <th>起飞</th>
                        <th>到达</th>
                        <th>价格</th>
                    </tr>
            """
            
            for deal in deals:
                content += f"""
                    <tr>
                        <td>{deal['airline']}</td>
                        <td>{deal['flight_no']}</td>
                        <td>{deal['departure_time']}</td>
                        <td>{deal['arrival_time']}</td>
                        <td style="color:red;font-weight:bold;">{deal['price']}元</td>
                    </tr>
                """
            
            content += """
                </table>
            </body>
            </html>
            """
            
            msg = MIMEText(content, 'html', 'utf-8')
            msg['From'] = email_cfg['from']
            msg['To'] = email_cfg['to']
            msg['Subject'] = Header(subject, 'utf-8')
            
            with smtplib.SMTP_SSL(email_cfg['smtp_host'], email_cfg['smtp_port']) as server:
                server.login(email_cfg['smtp_user'], email_cfg['smtp_password'])
                server.send_message(msg)
            
            logger.info(f"邮件已发送至 {email_cfg['to']}")
            
        except Exception as e:
            logger.error(f"发送邮件失败: {str(e)}")
    
    def save_data(self, data: Dict, filename: str):
        """保存数据"""
        try:
            with open(filename, 'w', encoding='utf-8') as f:
                json.dump(data, f, ensure_ascii=False, indent=2)
            logger.info(f"数据已保存至 {filename}")
        except Exception as e:
            logger.error(f"保存数据失败: {str(e)}")
    
    def monitor_once(self):
        """执行一次监控"""
        # 获取未来周末日期
        dates = self._get_weekend_dates()
        
        logger.info(f"检查日期：{', '.join(dates)}")
        
        all_deals = []
        
        for date in dates:
            logger.info(f"检查日期：{date}")
            
            # 搜索航班
            flights = self.search_flights(date)
            
            if not flights:
                logger.warning(f"未找到 {date} 的航班信息")
                continue
            
            # 筛选优惠
            deals = self.filter_deals(flights)
            
            if deals:
                all_deals.extend(deals)
                
                # 保存数据
                filename = f"deals_{self.platform}_{date}.json"
                self.save_data({
                    'date': date,
                    'deals': deals,
                    'count': len(deals)
                }, filename)
                
                # 发送通知
                self.send_email(deals, date)
            
            time.sleep(3)
        
        return all_deals
    
    def _get_weekend_dates(self) -> List[str]:
        """获取未来周末日期"""
        dates = []
        today = datetime.now()
        
        for i in range(4):
            next_sat = today + timedelta(days=(5 - today.weekday() + 7 * i) % 7 + 7)
            dates.append(next_sat.strftime('%Y-%m-%d'))
        
        return dates
    
    def start_monitoring(self):
        """启动持续监控"""
        logger.info("=" * 50)
        logger.info("机票监控系统已启动")
        logger.info("=" * 50)
        
        self.setup_driver()
        
        try:
            while True:
                try:
                    self.monitor_once()
                    
                    logger.info(f"等待 {self.check_interval} 秒后进行下次检查...")
                    time.sleep(self.check_interval)
                    
                except KeyboardInterrupt:
                    logger.info("收到中断信号，停止监控")
                    break
                except Exception as e:
                    logger.error(f"监控过程出错: {str(e)}")
                    time.sleep(60)
        finally:
            self.close()
    
    def close(self):
        """关闭浏览器"""
        if self.driver:
            self.driver.quit()
            logger.info("浏览器已关闭")


def load_config() -> Dict:
    """加载配置"""
    config = {
        'departure': 'SHA',
        'destination': 'CAN',
        'budget': 500,
        'check_interval': 3600,
        'headless': True,
        'platform': 'ctrip',  # ctrip 或 fliggy
        'email': {
            'from': 'your_email@example.com',
            'to': 'recipient@example.com',
            'smtp_host': 'smtp.gmail.com',
            'smtp_port': 465,
            'smtp_user': 'your_email@example.com',
            'smtp_password': 'your_password'
        }
    }
    
    # 尝试加载用户配置
    try:
        with open('scraper_config.json', 'r', encoding='utf-8') as f:
            user_config = json.load(f)
            config.update(user_config)
    except FileNotFoundError:
        logger.info("使用默认配置")
    
    return config


def test_scraper():
    """测试爬虫"""
    logger.info("=" * 50)
    logger.info("机票爬虫测试")
    logger.info("=" * 50)
    
    config = load_config()
    config['headless'] = False  # 显示浏览器便于调试
    
    scraper = FlightScraper(config)
    
    try:
        scraper.setup_driver()
        
        # 执行一次检查
        deals = scraper.monitor_once()
        
        if deals:
            print(f"\n共发现 {len(deals)} 个优惠航班")
        else:
            print("\n未发现优惠航班")
            
    except Exception as e:
        logger.error(f"测试失败: {str(e)}")
    finally:
        scraper.close()


if __name__ == '__main__':
    test_scraper()

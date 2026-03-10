#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
携程机票价格爬虫
使用 Selenium 爬取携程网的真实机票价格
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
from typing import Dict, List, Optional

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


class CtripFlightScraper:
    """携程机票爬虫"""
    
    def __init__(self, headless: bool = True):
        """
        初始化爬虫
        
        Args:
            headless: 是否使用无头模式（不显示浏览器窗口）
        """
        self.driver = None
        self.headless = headless
        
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
            
            # 禁用图片加载，提高速度
            prefs = {
                'profile.managed_default_content_settings.images': 2,
                'profile.managed_default_content_settings.javascript': 1
            }
            chrome_options.add_experimental_option('prefs', prefs)
            
            # 初始化驱动
            self.driver = webdriver.Chrome(options=chrome_options)
            self.driver.implicitly_wait(10)
            
            logger.info("浏览器驱动初始化成功")
            
        except Exception as e:
            logger.error(f"浏览器驱动初始化失败: {str(e)}")
            raise
    
    def search_flights(self, departure: str, destination: str, date: str) -> List[Dict]:
        """
        搜索航班信息
        
        Args:
            departure: 出发地城市代码或名称
            destination: 目的地城市代码或名称
            date: 出发日期 (YYYY-MM-DD)
            
        Returns:
            航班信息列表
        """
        try:
            # 构建URL
            url = f"https://flights.ctrip.com/online/list/oneway-{departure}-{destination}?depdate={date}&cabin=y_s_0"
            logger.info(f"访问URL: {url}")
            
            # 访问页面
            self.driver.get(url)
            
            # 等待页面加载
            time.sleep(5)
            
            # 等待航班列表加载
            try:
                wait = WebDriverWait(self.driver, 30)
                wait.until(
                    EC.presence_of_element_located((By.CSS_SELECTOR, '.flight-item'))
                )
                logger.info("航班列表加载成功")
            except:
                logger.warning("等待航班列表超时，尝试获取已加载的内容")
                time.sleep(5)
            
            # 获取航班信息
            flights = self._parse_flight_list()
            
            logger.info(f"成功获取 {len(flights)} 个航班信息")
            return flights
            
        except Exception as e:
            logger.error(f"搜索航班失败: {str(e)}")
            return []
    
    def _parse_flight_list(self) -> List[Dict]:
        """
        解析航班列表页面
        
        Returns:
            航班信息列表
        """
        flights = []
        
        try:
            # 查找所有航班项
            flight_items = self.driver.find_elements(By.CSS_SELECTOR, '.flight-item')
            
            for idx, item in enumerate(flight_items):
                try:
                    flight_info = self._parse_flight_item(item)
                    if flight_info:
                        flights.append(flight_info)
                except Exception as e:
                    logger.warning(f"解析第 {idx+1} 个航班失败: {str(e)}")
                    continue
            
        except Exception as e:
            logger.error(f"解析航班列表失败: {str(e)}")
        
        return flights
    
    def _parse_flight_item(self, flight_element) -> Optional[Dict]:
        """
        解析单个航班元素
        
        Args:
            flight_element: 航班元素
            
        Returns:
            航班信息字典
        """
        try:
            # 获取航空公司
            airline = flight_element.find_element(By.CSS_SELECTOR, '.airline-name').text.strip()
            
            # 获取航班号
            flight_no = flight_element.find_element(By.CSS_SELECTOR, '.flight-no').text.strip()
            
            # 获取起飞时间
            departure_time = flight_element.find_element(By.CSS_SELECTOR, '.departure-time').text.strip()
            
            # 获取到达时间
            arrival_time = flight_element.find_element(By.CSS_SELECTOR, '.arrival-time').text.strip()
            
            # 获取价格
            price_text = flight_element.find_element(By.CSS_SELECTOR, '.price').text.strip()
            price = self._extract_price(price_text)
            
            flight_info = {
                'airline': airline,
                'flight_no': flight_no,
                'departure_time': departure_time,
                'arrival_time': arrival_time,
                'price': price,
                'crawl_time': datetime.now().strftime('%Y-%m-%d %H:%M:%S')
            }
            
            logger.debug(f"解析航班: {airline} {flight_no} - {price}元")
            
            return flight_info
            
        except Exception as e:
            logger.debug(f"解析航班元素失败: {str(e)}")
            return None
    
    def _extract_price(self, price_text: str) -> int:
        """
        从价格文本中提取数字
        
        Args:
            price_text: 价格文本
            
        Returns:
            价格（整数）
        """
        try:
            # 移除所有非数字字符
            price_str = ''.join(filter(str.isdigit, price_text))
            return int(price_str) if price_str else 0
        except:
            return 0
    
    def save_flights(self, flights: List[Dict], filename: str):
        """
        保存航班信息到文件
        
        Args:
            flights: 航班信息列表
            filename: 文件名
        """
        try:
            data = {
                'flights': flights,
                'total_count': len(flights),
                'crawl_time': datetime.now().strftime('%Y-%m-%d %H:%M:%S')
            }
            
            with open(filename, 'w', encoding='utf-8') as f:
                json.dump(data, f, ensure_ascii=False, indent=2)
            
            logger.info(f"航班信息已保存至 {filename}")
            
        except Exception as e:
            logger.error(f"保存航班信息失败: {str(e)}")
    
    def close(self):
        """关闭浏览器"""
        if self.driver:
            self.driver.quit()
            logger.info("浏览器已关闭")


def test_scraper():
    """测试爬虫功能"""
    logger.info("=" * 50)
    logger.info("携程机票爬虫测试")
    logger.info("=" * 50)
    
    # 创建爬虫实例
    scraper = CtripFlightScraper(headless=False)  # 显示浏览器窗口便于调试
    
    try:
        # 初始化驱动
        scraper.setup_driver()
        
        # 搜索航班（测试查询本周六的航班）
        today = datetime.now()
        next_sat = today + timedelta(days=(5 - today.weekday() + 7) % 7 + 7)
        date_str = next_sat.strftime('%Y-%m-%d')
        
        logger.info(f"搜索航班：上海(SHA) -> 广州(CAN)，日期：{date_str}")
        
        # 搜索航班
        flights = scraper.search_flights('SHA', 'CAN', date_str)
        
        if flights:
            # 显示前10个航班
            print("\n" + "=" * 50)
            print(f"找到 {len(flights)} 个航班")
            print("=" * 50)
            
            for i, flight in enumerate(flights[:10], 1):
                print(f"\n航班 {i}:")
                print(f"  航空公司: {flight.get('airline', 'N/A')}")
                print(f"  航班号: {flight.get('flight_no', 'N/A')}")
                print(f"  起飞时间: {flight.get('departure_time', 'N/A')}")
                print(f"  到达时间: {flight.get('arrival_time', 'N/A')}")
                print(f"  价格: {flight.get('price', 0)}元")
            
            # 保存到文件
            filename = f"flights_{date_str}.json"
            scraper.save_flights(flights, filename)
            
            print("\n" + "=" * 50)
            print(f"完整数据已保存至: {filename}")
            print("=" * 50)
        else:
            logger.warning("未找到航班信息")
            
    except Exception as e:
        logger.error(f"测试失败: {str(e)}")
        
    finally:
        # 关闭浏览器
        scraper.close()
        logger.info("测试结束")


if __name__ == '__main__':
    test_scraper()

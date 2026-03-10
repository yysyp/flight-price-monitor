#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
机票价格监控脚本
监控上海到广州周末白天的机票价格，发现优惠时提醒用户
"""

import requests
import time
import json
from datetime import datetime, timedelta
from typing import Dict, List, Optional
import smtplib
from email.mime.text import MIMEText
from email.header import Header
import logging

# 配置日志
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.FileHandler('flight_monitor.log', encoding='utf-8'),
        logging.StreamHandler()
    ]
)
logger = logging.getLogger(__name__)


class FlightMonitor:
    """机票价格监控器"""
    
    def __init__(self, config: Dict):
        """
        初始化监控器
        
        Args:
            config: 配置字典，包含出发地、目的地、预算等信息
        """
        self.departure = config.get('departure', 'SHA')  # 上海
        self.destination = config.get('destination', 'CAN')  # 广州
        self.budget = config.get('budget', 500)  # 预算价格
        self.departure_times = config.get('departure_times', ['06:00-12:00', '12:00-18:00'])  # 白天时段
        self.check_interval = config.get('check_interval', 3600)  # 检查间隔（秒）
        self.lowest_price = config.get('lowest_price', None)  # 历史最低价
        
        # 邮件通知配置（可选）
        self.email_config = config.get('email', {})
        
        logger.info(f"初始化监控器：{self.departure} -> {self.destination}")
        logger.info(f"预算价格：{self.budget}元，检查间隔：{self.check_interval}秒")
    
    def get_flight_prices(self, date: str) -> List[Dict]:
        """
        获取指定日期的机票价格
        
        Args:
            date: 日期，格式：YYYY-MM-DD
            
        Returns:
            航班信息列表
        """
        # 这里使用模拟数据，实际应用中需要调用真实的机票API
        # 可以集成：Skyscanner API、飞猪API、携程API等
        
        # 模拟API返回数据
        mock_flights = [
            {
                'airline': '中国东方航空',
                'flight_no': 'MU5301',
                'departure_time': '08:30',
                'arrival_time': '11:00',
                'price': 380,
                'date': date
            },
            {
                'airline': '中国南方航空',
                'flight_no': 'CZ3521',
                'departure_time': '09:15',
                'arrival_time': '11:45',
                'price': 420,
                'date': date
            },
            {
                'airline': '春秋航空',
                'flight_no': '9C8821',
                'departure_time': '10:30',
                'arrival_time': '12:55',
                'price': 299,  # 优惠价
                'date': date
            },
            {
                'airline': '吉祥航空',
                'flight_no': 'HO1201',
                'departure_time': '14:00',
                'arrival_time': '16:30',
                'price': 450,
                'date': date
            }
        ]
        
        logger.info(f"获取到 {len(mock_flights)} 个航班信息")
        return mock_flights
    
    def filter_daytime_flights(self, flights: List[Dict]) -> List[Dict]:
        """
        过滤白天时段的航班
        
        Args:
            flights: 所有航班信息
            
        Returns:
            白天时段的航班
        """
        daytime_flights = []
        
        for flight in flights:
            departure_time = flight['departure_time']
            hour = int(departure_time.split(':')[0])
            
            # 假设白天是 6:00-18:00
            if 6 <= hour < 18:
                daytime_flights.append(flight)
        
        logger.info(f"筛选出 {len(daytime_flights)} 个白天航班")
        return daytime_flights
    
    def check_deals(self, flights: List[Dict]) -> List[Dict]:
        """
        检查优惠航班
        
        Args:
            flights: 航班信息列表
            
        Returns:
            优惠航班列表
        """
        deals = []
        
        for flight in flights:
            price = flight['price']
            
            # 价格低于预算
            if price <= self.budget:
                deals.append(flight)
                logger.info(f"发现优惠：{flight['airline']} {flight['flight_no']} - {price}元")
        
        return deals
    
    def send_email_notification(self, deals: List[Dict], date: str):
        """
        发送邮件通知
        
        Args:
            deals: 优惠航班列表
            date: 日期
        """
        if not self.email_config:
            logger.warning("未配置邮件，跳过邮件通知")
            return
        
        try:
            # 构建邮件内容
            subject = f"【机票优惠提醒】{date} 上海->广州 发现{len(deals)}个优惠航班"
            
            content = f"""
            <html>
            <body>
                <h2>🎉 机票优惠提醒</h2>
                <p><strong>航线：</strong>上海(SHA) -> 广州(CAN)</p>
                <p><strong>日期：</strong>{date}</p>
                <p><strong>您的预算：</strong>{self.budget}元</p>
                <hr>
                <h3>发现以下优惠航班：</h3>
                <table border="1" cellpadding="10" cellspacing="0">
                    <tr style="background-color:#f0f0f0;">
                        <th>航空公司</th>
                        <th>航班号</th>
                        <th>起飞时间</th>
                        <th>到达时间</th>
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
                <hr>
                <p><em>此邮件由机票价格监控系统自动发送</em></p>
            </body>
            </html>
            """
            
            # 发送邮件
            msg = MIMEText(content, 'html', 'utf-8')
            msg['From'] = self.email_config['from']
            msg['To'] = self.email_config['to']
            msg['Subject'] = Header(subject, 'utf-8')
            
            with smtplib.SMTP_SSL(self.email_config['smtp_host'], self.email_config['smtp_port']) as server:
                server.login(self.email_config['smtp_user'], self.email_config['smtp_password'])
                server.send_message(msg)
            
            logger.info(f"邮件通知已发送至 {self.email_config['to']}")
            
        except Exception as e:
            logger.error(f"发送邮件失败：{str(e)}")
    
    def save_deals(self, deals: List[Dict], date: str):
        """
        保存优惠航班信息到文件
        
        Args:
            deals: 优惠航班列表
            date: 日期
        """
        try:
            filename = f"deals_{date}.json"
            
            data = {
                'date': date,
                'departure': self.departure,
                'destination': self.destination,
                'budget': self.budget,
                'deals': deals,
                'update_time': datetime.now().strftime('%Y-%m-%d %H:%M:%S')
            }
            
            with open(filename, 'w', encoding='utf-8') as f:
                json.dump(data, f, ensure_ascii=False, indent=2)
            
            logger.info(f"优惠航班信息已保存至 {filename}")
            
        except Exception as e:
            logger.error(f"保存文件失败：{str(e)}")
    
    def monitor_once(self):
        """执行一次监控检查"""
        # 获取未来4个周末的日期
        today = datetime.now()
        weekend_dates = []
        
        for i in range(4):
            # 找到下一个周六
            next_sat = today + timedelta(days=(5 - today.weekday() + 7 * i) % 7 + 7)
            weekend_dates.append(next_sat.strftime('%Y-%m-%d'))
        
        logger.info(f"开始检查以下周末日期：{', '.join(weekend_dates)}")
        
        all_deals = []
        
        for date in weekend_dates:
            logger.info(f"检查日期：{date}")
            
            # 获取航班价格
            flights = self.get_flight_prices(date)
            
            # 过滤白天航班
            daytime_flights = self.filter_daytime_flights(flights)
            
            # 检查优惠
            deals = self.check_deals(daytime_flights)
            
            if deals:
                all_deals.extend(deals)
                
                # 保存到文件
                self.save_deals(deals, date)
                
                # 发送邮件通知
                self.send_email_notification(deals, date)
            
            time.sleep(2)  # 避免请求过快
        
        if all_deals:
            logger.info(f"共发现 {len(all_deals)} 个优惠航班")
        else:
            logger.info("未发现优惠航班")
        
        return all_deals
    
    def start_monitoring(self):
        """启动持续监控"""
        logger.info("=" * 50)
        logger.info("机票价格监控系统已启动")
        logger.info("=" * 50)
        
        while True:
            try:
                self.monitor_once()
                
                logger.info(f"等待 {self.check_interval} 秒后进行下次检查...")
                time.sleep(self.check_interval)
                
            except KeyboardInterrupt:
                logger.info("收到中断信号，停止监控")
                break
            except Exception as e:
                logger.error(f"监控过程出错：{str(e)}")
                logger.info("等待60秒后重试...")
                time.sleep(60)


def load_config() -> Dict:
    """加载配置"""
    config = {
        'departure': 'SHA',  # 上海
        'destination': 'CAN',  # 广州
        'budget': 500,  # 预算价格（元）
        'departure_times': ['06:00-12:00', '12:00-18:00'],  # 白天时段
        'check_interval': 3600,  # 检查间隔（秒）, 1小时
        
        # 邮件通知配置（可选）
        # 'email': {
        #     'from': 'your_email@example.com',
        #     'to': 'recipient@example.com',
        #     'smtp_host': 'smtp.gmail.com',
        #     'smtp_port': 465,
        #     'smtp_user': 'your_email@example.com',
        #     'smtp_password': 'your_password'
        # }
    }
    
    # 尝试从配置文件加载
    try:
        with open('flight_config.json', 'r', encoding='utf-8') as f:
            user_config = json.load(f)
            config.update(user_config)
    except FileNotFoundError:
        logger.info("未找到配置文件，使用默认配置")
    
    return config


def main():
    """主函数"""
    print("=" * 50)
    print("机票价格监控系统")
    print("=" * 50)
    print()
    print("功能说明：")
    print("- 监控上海到广州周末白天的机票价格")
    print("- 发现低于预算的优惠航班时自动提醒")
    print("- 支持邮件通知和文件记录")
    print()
    print("按 Ctrl+C 停止监控")
    print("=" * 50)
    print()
    
    # 加载配置
    config = load_config()
    
    # 创建监控器
    monitor = FlightMonitor(config)
    
    # 启动监控
    monitor.start_monitoring()


if __name__ == '__main__':
    main()

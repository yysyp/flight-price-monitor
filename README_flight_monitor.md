# 机票价格监控系统

## 功能介绍

这个脚本可以自动监控上海到广州周末白天的机票价格，当发现优惠航班时会自动提醒您。

### 主要功能

- ✅ 自动查询未来4个周末的航班信息
- ✅ 筛选白天时段的航班（6:00-18:00）
- ✅ 检测低于预算的优惠航班
- ✅ 保存优惠航班信息到文件
- ✅ 支持邮件通知（可选）
- ✅ 持续监控，定期自动检查

## 使用方法

### 1. 安装依赖

```bash
pip install requests
```

### 2. 配置参数

编辑 `flight_config.json` 文件，设置您的监控参数：

```json
{
  "departure": "SHA",        // 出发地（上海）
  "destination": "CAN",      // 目的地（广州）
  "budget": 500,            // 预算价格（元）
  "departure_times": ["06:00-12:00", "12:00-18:00"],  // 白天时段
  "check_interval": 3600    // 检查间隔（秒），默认1小时
}
```

### 3. 配置邮件通知（可选）

如需邮件通知，请在 `flight_config.json` 中填写邮箱配置：

```json
{
  "email": {
    "from": "your_email@example.com",
    "to": "recipient@example.com",
    "smtp_host": "smtp.gmail.com",
    "smtp_port": 465,
    "smtp_user": "your_email@example.com",
    "smtp_password": "your_password"
  }
}
```

**常用邮箱SMTP配置：**

- **Gmail**: smtp.gmail.com:465
- **QQ邮箱**: smtp.qq.com:465（需要开启SMTP服务并获取授权码）
- **163邮箱**: smtp.163.com:465
- **Outlook**: smtp-mail.outlook.com:587

### 4. 运行监控

```bash
python flight_monitor.py
```

### 5. 停止监控

按 `Ctrl+C` 停止监控程序

## 输出文件

监控过程中会生成以下文件：

- `flight_monitor.log` - 运行日志
- `deals_YYYY-MM-DD.json` - 优惠航班信息记录

## 单次检查

如果只想执行一次检查，可以修改代码在 `main()` 函数中调用：

```python
monitor.monitor_once()  # 执行一次检查
```

而不是：

```python
monitor.start_monitoring()  # 持续监控
```

## 注意事项

### ⚠️ 当前版本使用模拟数据

当前脚本使用的是模拟航班数据，用于演示功能。如需获取真实航班价格，需要：

#### 方案1：集成真实API（推荐）

可以使用以下机票API：

1. **Skyscanner API**
   - 需要注册开发者账号
   - 免费额度：每月1000次请求
   - 文档：https://partners.skyscanner.net/

2. **飞猪开放平台**
   - 阿里巴巴旗下平台
   - 需要申请开发者权限
   - 文档：https://open.taobao.com/

3. **携程开放平台**
   - 提供机票查询接口
   - 需要企业认证
   - 文档：https://open.ctrip.com/

#### 方案2：网页爬虫

可以使用 Selenium 或 requests 爬取携程、飞猪等网站：

```python
# 示例：使用Selenium爬取携程
from selenium import webdriver
from selenium.webdriver.common.by import By

driver = webdriver.Chrome()
driver.get("https://flights.ctrip.com/")
# 查找元素并输入查询信息
# ...
```

### 定时任务

如果想让脚本在后台持续运行，可以使用以下方法：

#### Windows 任务计划程序

1. 打开"任务计划程序"
2. 创建基本任务
3. 设置触发器（每天启动）
4. 操作为"启动程序"，选择 `python.exe` 和 `flight_monitor.py`

#### Linux/Mac crontab

```bash
# 编辑 crontab
crontab -e

# 添加定时任务（每小时检查一次）
0 * * * * cd /path/to/project && python flight_monitor.py
```

## 部署到服务器（持续运行）

如果需要24小时持续监控，可以部署到云服务器：

1. **使用 nohup**
   ```bash
   nohup python flight_monitor.py > monitor.out 2>&1 &
   ```

2. **使用 systemd（Linux）**
   ```bash
   # 创建服务文件
   sudo nano /etc/systemd/system/flight-monitor.service
   
   # 内容
   [Unit]
   Description=Flight Price Monitor
   
   [Service]
   User=your_user
   WorkingDirectory=/path/to/project
   ExecStart=/usr/bin/python3 flight_monitor.py
   Restart=always
   
   [Install]
   WantedBy=multi-user.target
   
   # 启动服务
   sudo systemctl enable flight-monitor
   sudo systemctl start flight-monitor
   ```

## 常见问题

### Q: 如何修改监控的航线？

修改 `flight_config.json` 中的 `departure` 和 `destination` 参数。

### Q: 如何只监控特定日期？

修改代码中的 `monitor_once()` 方法，指定特定日期。

### Q: 邮件通知不工作怎么办？

- 检查SMTP配置是否正确
- 检查邮箱是否开启了SMTP服务
- 查看日志文件 `flight_monitor.log` 获取详细错误信息

### Q: 如何加快检查频率？

修改 `check_interval` 参数（单位：秒），例如：
- 1800 = 30分钟
- 600 = 10分钟

## 技术支持

如有问题，请查看：
1. `flight_monitor.log` 日志文件
2. 控制台输出的错误信息
3. 根据错误信息进行调试

---

**免责声明**: 本工具仅供个人学习和研究使用，机票价格以实际预订平台为准。请遵守相关网站的使用条款和法律法规。

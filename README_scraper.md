# 机票价格爬虫使用指南

## 📦 已创建的文件

```
c:/Users/yysyp/WorkBuddy/Claw/
├── flight_scraper_selenium.py    # 通用爬虫框架（推荐使用）
├── flight_scraper_ctrip.py       # 携程专用爬虫
├── flight_scraper_fliggy.py      # 飞猪专用爬虫
├── scraper_config.json           # 配置文件
├── requirements.txt             # Python依赖
└── README_scraper.md             # 本文档
```

## 🚀 快速开始

### 1. 安装依赖

```bash
pip install -r requirements.txt
```

### 2. 安装 Chrome 浏览器驱动

**方法一：自动安装（推荐）**

修改 `flight_scraper_selenium.py`，添加自动下载驱动的功能：

```python
from webdriver_manager.chrome import ChromeDriverManager

# 将 setup_driver 方法中的驱动初始化改为：
self.driver = webdriver.Chrome(
    service=Service(ChromeDriverManager().install()),
    options=chrome_options
)
```

**方法二：手动安装**

1. 下载 ChromeDriver：https://chromedriver.chromium.org/downloads
2. 确保版本与您的 Chrome 浏览器版本匹配
3. 将 chromedriver.exe 放到 PATH 环境变量中或脚本同一目录

### 3. 配置参数

编辑 `scraper_config.json`：

```json
{
  "departure": "SHA",      // 出发地（上海）
  "destination": "CAN",    // 目的地（广州）
  "budget": 500,          // 预算价格
  "headless": false,      // 是否隐藏浏览器窗口（true=后台运行）
  "platform": "ctrip"     // 平台选择：ctrip 或 fliggy
}
```

### 4. 运行爬虫

```bash
python flight_scraper_selenium.py
```

## 📋 功能说明

### 主要功能

- ✅ 自动爬取携程/飞猪的真实机票价格
- ✅ 支持多平台切换
- ✅ 筛选白天时段航班（6:00-18:00）
- ✅ 价格低于预算时自动提醒
- ✅ 支持邮件通知
- ✅ 持续监控模式
- ✅ 数据保存到JSON文件

### 三种爬虫版本

#### 1. flight_scraper_selenium.py（推荐）

**通用框架，功能最全**

- 支持携程和飞猪双平台
- 集成监控和提醒功能
- 可配置性强
- 支持持续运行

**适用场景**：日常监控、长期使用

#### 2. flight_scraper_ctrip.py

**携程专用爬虫**

- 专门针对携程页面优化
- 选择器更精准
- 数据提取更准确

**适用场景**：只使用携程平台

#### 3. flight_scraper_fliggy.py

**飞猪专用爬虫**

- 专门针对飞猪页面优化
- 处理飞猪特有的页面结构

**适用场景**：只使用飞猪平台

## 🔧 高级配置

### 邮件通知配置

在 `scraper_config.json` 中配置：

```json
{
  "email": {
    "from": "your_email@qq.com",
    "to": "recipient@qq.com",
    "smtp_host": "smtp.qq.com",
    "smtp_port": 465,
    "smtp_user": "your_email@qq.com",
    "smtp_password": "授权码"  // 不是邮箱密码，是SMTP授权码
  }
}
```

**获取SMTP授权码：**

**QQ邮箱：**
1. 登录QQ邮箱
2. 设置 -> 账户
3. 开启"POP3/SMTP服务"
4. 生成授权码

**Gmail：**
1. Google账户设置
2. 安全设置 -> 两步验证
3. 应用密码 -> 生成专用密码

### 检查频率设置

```json
{
  "check_interval": 3600  // 检查间隔（秒）
}
```

- 3600 = 1小时
- 1800 = 30分钟
- 600 = 10分钟

### 无头模式设置

```json
{
  "headless": true  // true=后台运行，false=显示浏览器窗口
}
```

## 📊 输出文件

运行后会生成以下文件：

```
flights_YYYY-MM-DD.json           # 完整航班数据
deals_ctrip_YYYY-MM-DD.json       # 优惠航班记录（携程）
deals_fliggy_YYYY-MM-DD.json      # 优惠航班记录（飞猪）
flight_scraper.log                # 运行日志
```

### JSON数据格式

```json
{
  "date": "2024-03-16",
  "flights": [
    {
      "airline": "中国东方航空",
      "flight_no": "MU5301",
      "departure_time": "08:30",
      "arrival_time": "11:00",
      "price": 380,
      "platform": "ctrip",
      "crawl_time": "2024-03-10 14:30:00"
    }
  ],
  "total_count": 10
}
```

## 🐛 常见问题

### Q1: 运行报错 "chromedriver not in PATH"

**解决方案：**
- 使用 webdriver-manager 自动安装（推荐）
- 或手动下载 chromedriver.exe 并放到 PATH 环境变量

### Q2: 找不到航班信息

**可能原因：**
- 页面结构变化，选择器失效
- 网站检测到爬虫，返回空数据
- 网络问题导致页面加载失败

**解决方案：**
- 设置 `headless: false`，查看浏览器实际显示
- 增加等待时间 `time.sleep()`
- 更新页面选择器

### Q3: ChromeDriver 版本不匹配

**错误信息：**
```
This version of ChromeDriver only supports Chrome version XX
```

**解决方案：**
- 更新 ChromeDriver 到对应版本
- 或使用 webdriver-manager 自动管理

### Q4: 爬虫被网站识别并拦截

**表现：**
- 页面显示验证码
- 数据为空
- 访问频率限制

**解决方案：**
```python
# 在 chrome_options 中添加更多反检测选项
chrome_options.add_argument('--disable-blink-features=AutomationControlled')
chrome_options.add_experimental_option("excludeSwitches", ["enable-automation"])
chrome_options.add_experimental_option('useAutomationExtension', False)
```

### Q5: 邮件发送失败

**检查项：**
1. SMTP配置是否正确
2. 是否获取了授权码（不是邮箱密码）
3. 防火墙是否阻止了SMTP端口
4. 查看日志文件 `flight_scraper.log` 获取详细错误

## 🔄 持续运行

### Windows 任务计划程序

1. 打开"任务计划程序"
2. 创建基本任务
3. 触发器：每天启动
4. 操作：启动程序
   - 程序：`python.exe` 的完整路径
   - 参数：`flight_scraper_selenium.py` 的完整路径
   - 起始于：脚本所在目录

### Linux/Mac crontab

```bash
# 编辑 crontab
crontab -e

# 每小时检查一次
0 * * * * cd /path/to/project && python flight_scraper_selenium.py

# 每30分钟检查一次
*/30 * * * * cd /path/to/project && python flight_scraper_selenium.py
```

### 使用 nohup（后台运行）

```bash
nohup python flight_scraper_selenium.py > monitor.out 2>&1 &

# 查看输出
tail -f monitor.out

# 停止进程
ps aux | grep flight_scraper
kill [PID]
```

## 📈 性能优化

### 提高爬取速度

1. **禁用图片加载**（已默认启用）
2. **减少等待时间**：根据实际情况调整 `time.sleep()`
3. **使用无头模式**：`headless: true`
4. **并行爬取**：多线程爬取不同日期

### 降低被检测风险

1. **随机延迟**：在请求间添加随机延迟
2. **使用代理IP**：轮换IP地址
3. **模拟人类行为**：随机滚动、移动鼠标
4. **降低频率**：增加检查间隔

## ⚠️ 注意事项

### 法律合规

- 遵守目标网站的 robots.txt
- 控制爬取频率，避免对服务器造成压力
- 仅供个人学习和研究使用
- 不得用于商业用途

### 使用建议

1. **测试模式**：首次运行时设置 `headless: false`，观察爬取过程
2. **小范围测试**：先测试单个日期，确认无误后再扩大范围
3. **日志监控**：定期查看日志文件，及时发现问题
4. **备选方案**：爬虫可能失效，建议同时使用APP的降价提醒功能

## 🎯 使用示例

### 示例1：单次检查

```python
from flight_scraper_selenium import FlightScraper, load_config

config = load_config()
config['headless'] = False

scraper = FlightScraper(config)
scraper.setup_driver()

deals = scraper.monitor_once()

if deals:
    print(f"发现 {len(deals)} 个优惠航班")
else:
    print("未发现优惠航班")

scraper.close()
```

### 示例2：持续监控

```python
from flight_scraper_selenium import FlightScraper, load_config

config = load_config()
config['headless'] = True  # 后台运行

scraper = FlightScraper(config)
scraper.start_monitoring()  # 持续运行
```

## 📞 技术支持

如有问题：
1. 查看 `flight_scraper.log` 日志文件
2. 检查控制台错误信息
3. 尝试其他平台（ctrip/fliggy）
4. 联系技术支持

---

**免责声明**: 本工具仅供个人学习和研究使用。使用时请遵守相关法律法规和网站服务条款。机票价格以实际预订平台为准。

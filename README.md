# 机票价格监控系统

自动监控上海到广州周末白天机票价格，发现优惠时提醒您。

## 📦 项目包含

### 1. PPT演示文稿
- `frontend/` - 完整的Web PPT项目
- 访问地址：`http://localhost:5173/`

### 2. 机票监控系统

#### 模拟数据版本（快速测试）
- `flight_monitor.py` - 使用模拟数据的监控脚本
- `flight_config.json` - 配置文件

#### 网页爬虫版本（推荐，获取真实数据）
- `flight_scraper_selenium.py` - ⭐ 通用爬虫框架
- `flight_scraper_ctrip.py` - 携程专用爬虫
- `flight_scraper_fliggy.py` - 飞猪专用爬虫
- `scraper_config.json` - 爬虫配置文件

## 🚀 快速开始

### 运行爬虫（获取真实机票数据）

#### Windows用户（最简单）
```bash
双击 test_scraper.bat 文件
```

#### 命令行运行
```bash
# 1. 安装依赖
pip install -r requirements.txt

# 2. 配置参数
编辑 scraper_config.json

# 3. 运行爬虫
python flight_scraper_selenium.py
```

### 运行PPT演示
```bash
cd frontend
npm install
npm run dev
# 访问 http://localhost:5173/
```

## ✨ 主要功能

### 爬虫功能
- ✅ 自动爬取携程/飞猪真实机票价格
- ✅ 支持多平台切换
- ✅ 筛选白天时段航班（6:00-18:00）
- ✅ 价格低于预算时自动提醒
- ✅ 支持邮件通知
- ✅ 持续监控模式
- ✅ 数据保存到JSON文件

### PPT功能
- 📊 酒吧行业调查报告（14页）
- 🎨 现代商务风格设计
- ⌨️ 支持键盘翻页（←→方向键、空格键）

## 📋 配置说明

### 爬虫配置 (scraper_config.json)
```json
{
  "departure": "SHA",      // 出发地
  "destination": "CAN",    // 目的地
  "budget": 500,          // 预算价格
  "platform": "ctrip",    // 平台：ctrip 或 fliggy
  "headless": false      // 是否隐藏浏览器
}
```

### 邮件通知配置
在配置文件中填写邮箱信息（QQ邮箱、Gmail等）

## 📊 输出文件

- `flights_YYYY-MM-DD.json` - 完整航班数据
- `deals_ctrip_YYYY-MM-DD.json` - 优惠航班记录
- `flight_scraper.log` - 运行日志

## 📖 详细文档

- `README_scraper.md` - 爬虫使用详细指南
- `README_flight_monitor.md` - 模拟数据版本说明

## ⚠️ 注意事项

### 首次运行
1. 安装 Python 3.7+
2. 安装依赖：`pip install -r requirements.txt`
3. 安装 ChromeDriver（或使用 webdriver-manager 自动安装）
4. 配置 `scraper_config.json`

### 调试建议
- 首次运行设置 `headless: false`，可以看到浏览器实际爬取过程
- 查看日志文件 `flight_scraper.log` 了解运行情况

## 🔄 持续运行

### Windows 任务计划程序
创建定时任务，自动定期检查

### Linux/Mac crontab
```bash
# 每小时检查一次
0 * * * * cd /path/to/project && python flight_scraper_selenium.py
```

## 📝 技术栈

- **后端**: Python 3.7+, Selenium, requests
- **前端**: Vite, JavaScript
- **PPT**: 原生 JavaScript + CSS

## ⚖️ 法律声明

本工具仅供个人学习和研究使用。使用时请遵守相关法律法规和目标网站的服务条款。

## 📞 联系方式

如有问题或建议，欢迎提交 Issue。

## 🙏 致谢

- Selenium WebDriver
- ChromeDriver
- 携程、飞猪等平台

---

**免责声明**: 机票价格以实际预订平台为准。本工具不承担任何使用后果。

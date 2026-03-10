@echo off
chcp 65001 >nul
echo ====================================
echo 机票价格爬虫 - 快速启动脚本
echo ====================================
echo.

echo [1/3] 检查Python环境...
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Python，请先安装Python
    pause
    exit /b 1
)
echo [完成] Python环境正常
echo.

echo [2/3] 检查依赖...
pip show selenium >nul 2>&1
if %errorlevel% neq 0 (
    echo [提示] 正在安装依赖包...
    pip install -r requirements.txt
)
echo [完成] 依赖包检查通过
echo.

echo [3/3] 启动爬虫...
echo.
echo 提示：首次运行时建议修改 scraper_config.json 中的配置
echo.

python flight_scraper_selenium.py

echo.
echo ====================================
echo 爬虫已停止
echo ====================================
pause

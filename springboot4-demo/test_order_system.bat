@echo off
echo ====================================
echo 订单系统 API 测试脚本
echo ====================================
echo.

echo [1] 测试健康检查
curl http://localhost:8080/actuator/health
echo.
echo.

echo [2] 查看所有商品
curl http://localhost:8080/api/products
echo.
echo.

echo [3] 查看所有客户
curl http://localhost:8080/api/customers
echo.
echo.

echo [4] 创建订单（客户1购买1台笔记本电脑和2个鼠标）
curl -X POST http://localhost:8080/api/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"customerId\": 1, \"items\": [{\"productId\": 1, \"quantity\": 1}, {\"productId\": 2, \"quantity\": 2}]}"
echo.
echo.

echo [5] 查看订单详情
curl http://localhost:8080/api/orders/1000
echo.
echo.

echo [6] 更新订单状态为已支付
curl -X PUT http://localhost:8080/api/orders/1000/status ^
  -H "Content-Type: application/json" ^
  -d "{\"status\": \"PAID\"}"
echo.
echo.

echo [7] 更新订单状态为已发货
curl -X PUT http://localhost:8080/api/orders/1000/status ^
  -H "Content-Type: application/json" ^
  -d "{\"status\": \"SHIPPED\"}"
echo.
echo.

echo [8] 创建第二个订单
curl -X POST http://localhost:8080/api/orders ^
  -H "Content-Type: application/json" ^
  -d "{\"customerId\": 2, \"items\": [{\"productId\": 3, \"quantity\": 1}, {\"productId\": 4, \"quantity\": 5}]}"
echo.
echo.

echo [9] 取消第二个订单
curl -X PUT http://localhost:8080/api/orders/1001/cancel
echo.
echo.

echo [10] 查看所有订单
curl http://localhost:8080/api/orders
echo.
echo.

echo ====================================
echo 测试完成！
echo ====================================
pause

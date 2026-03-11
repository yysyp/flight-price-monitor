# 订单系统 API 文档

## 项目概述

这是一个基于 Spring Boot 3.3.5 的简单订单管理系统，实现了完整的订单流程，包括客户管理、商品管理、订单创建和状态管理等功能。

## 技术栈

- **Spring Boot 3.3.5**
- **Java 17**
- **Maven**
- **Lombok**

## 快速开始

### 运行应用

```bash
# 编译项目
mvn clean compile

# 运行应用
mvn spring-boot:run

# 或者打包后运行
mvn clean package
java -jar target/springboot4-demo-1.0.0.jar
```

应用将在 `http://localhost:8080` 启动。

---

## API 端点

### 基础信息

- `GET /actuator/health` - 健康检查
- `GET /actuator/info` - 应用信息
- `GET /actuator/metrics` - 监控指标

---

## 1. 商品管理 API

### 获取所有商品

```bash
GET /api/products
```

**响应示例：**
```json
[
  {
    "id": 1,
    "name": "笔记本电脑",
    "description": "高性能笔记本电脑，16GB内存，512GB固态硬盘",
    "price": 5999.00,
    "stock": 50,
    "category": "电子产品",
    "active": true
  }
]
```

### 获取单个商品

```bash
GET /api/products/{id}
```

**示例：**
```bash
curl http://localhost:8080/api/products/1
```

### 搜索商品

```bash
GET /api/products/search?keyword={keyword}
```

**示例：**
```bash
curl http://localhost:8080/api/products/search?keyword=电脑
```

### 创建商品

```bash
POST /api/products
Content-Type: application/json
```

**请求体：**
```json
{
  "name": "新产品",
  "description": "产品描述",
  "price": 199.00,
  "stock": 100,
  "category": "电子产品"
}
```

**示例：**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "耳机",
    "description": "无线降噪耳机",
    "price": 299.00,
    "stock": 80,
    "category": "电子产品"
  }'
```

### 更新商品

```bash
PUT /api/products/{id}
Content-Type: application/json
```

**示例：**
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "笔记本电脑（更新）",
    "description": "高性能笔记本电脑，32GB内存，1TB固态硬盘",
    "price": 6999.00,
    "stock": 45,
    "category": "电子产品"
  }'
```

### 删除商品（软删除）

```bash
DELETE /api/products/{id}
```

**示例：**
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

---

## 2. 客户管理 API

### 获取所有客户

```bash
GET /api/customers
```

**响应示例：**
```json
[
  {
    "id": 1,
    "name": "张三",
    "email": "zhangsan@example.com",
    "phone": "13800138000",
    "address": "北京市朝阳区",
    "createTime": "2025-03-11T10:00:00"
  }
]
```

### 获取单个客户

```bash
GET /api/customers/{id}
```

**示例：**
```bash
curl http://localhost:8080/api/customers/1
```

### 搜索客户

```bash
GET /api/customers/search?keyword={keyword}
```

**示例：**
```bash
curl http://localhost:8080/api/customers/search?keyword=张
```

### 创建客户

```bash
POST /api/customers
Content-Type: application/json
```

**请求体：**
```json
{
  "name": "新客户",
  "email": "newcustomer@example.com",
  "phone": "13900139000",
  "address": "新地址"
}
```

**示例：**
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "赵六",
    "email": "zhaoliu@example.com",
    "phone": "13900139000",
    "address": "深圳市南山区"
  }'
```

### 更新客户

```bash
PUT /api/customers/{id}
Content-Type: application/json
```

**示例：**
```bash
curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "张三（更新）",
    "email": "zhangsan_new@example.com",
    "phone": "13800138000",
    "address": "北京市海淀区"
  }'
```

### 删除客户

```bash
DELETE /api/customers/{id}
```

**示例：**
```bash
curl -X DELETE http://localhost:8080/api/customers/1
```

---

## 3. 订单管理 API

### 获取所有订单

```bash
GET /api/orders
```

**响应示例：**
```json
[
  {
    "id": 1000,
    "orderNumber": "ORD123456789012345",
    "customerId": 1,
    "customerName": "张三",
    "totalAmount": 6298.00,
    "status": "PENDING",
    "createTime": "2025-03-11T10:00:00",
    "updateTime": "2025-03-11T10:00:00"
  }
]
```

### 获取订单详情（包含订单项）

```bash
GET /api/orders/{id}
```

**示例：**
```bash
curl http://localhost:8080/api/orders/1000
```

**响应示例：**
```json
{
  "id": 1000,
  "orderNumber": "ORD123456789012345",
  "customerId": 1,
  "customerName": "张三",
  "totalAmount": 6298.00,
  "status": "PENDING",
  "createTime": "2025-03-11T10:00:00",
  "updateTime": "2025-03-11T10:00:00",
  "items": [
    {
      "id": 1,
      "orderId": 1000,
      "productId": 1,
      "productName": "笔记本电脑",
      "unitPrice": 5999.00,
      "quantity": 1,
      "totalPrice": 5999.00
    },
    {
      "id": 2,
      "orderId": 1000,
      "productId": 5,
      "productName": "手机支架",
      "unitPrice": 59.00,
      "quantity": 5,
      "totalPrice": 295.00
    }
  ]
}
```

### 获取客户的订单

```bash
GET /api/orders/customer/{customerId}
```

**示例：**
```bash
curl http://localhost:8080/api/orders/customer/1
```

### 根据状态获取订单

```bash
GET /api/orders/status/{status}
```

**有效状态：** `PENDING`, `PAID`, `SHIPPED`, `COMPLETED`, `CANCELLED`

**示例：**
```bash
curl http://localhost:8080/api/orders/status/PENDING
```

### 创建订单

```bash
POST /api/orders
Content-Type: application/json
```

**请求体：**
```json
{
  "customerId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 1
    },
    {
      "productId": 2,
      "quantity": 2
    }
  ]
}
```

**示例：**
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "items": [
      {
        "productId": 1,
        "quantity": 1
      },
      {
        "productId": 3,
        "quantity": 2
      }
    ]
  }'
```

**成功响应：**
```json
{
  "id": 1000,
  "orderNumber": "ORD123456789012345",
  "customerId": 1,
  "customerName": "张三",
  "totalAmount": 6597.00,
  "status": "PENDING",
  "createTime": "2025-03-11T10:00:00",
  "updateTime": "2025-03-11T10:00:00"
}
```

### 更新订单状态

```bash
PUT /api/orders/{id}/status
Content-Type: application/json
```

**请求体：**
```json
{
  "status": "PAID"
}
```

**示例：**
```bash
curl -X PUT http://localhost:8080/api/orders/1000/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "PAID"
  }'
```

### 取消订单

```bash
PUT /api/orders/{id}/cancel
```

**示例：**
```bash
curl -X PUT http://localhost:8080/api/orders/1000/cancel
```

**注意：** 只有状态为 `PENDING` 的订单可以被取消，取消后商品库存会自动恢复。

---

## 完整业务流程示例

### 1. 查看可用商品

```bash
curl http://localhost:8080/api/products
```

### 2. 查看客户信息

```bash
curl http://localhost:8080/api/customers
```

### 3. 创建订单

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "items": [
      {
        "productId": 1,
        "quantity": 1
      },
      {
        "productId": 2,
        "quantity": 3
      }
    ]
  }'
```

### 4. 查看订单详情

```bash
curl http://localhost:8080/api/orders/1000
```

### 5. 更新订单状态

```bash
curl -X PUT http://localhost:8080/api/orders/1000/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "PAID"
  }'
```

### 6. 继续更新订单状态

```bash
curl -X PUT http://localhost:8080/api/orders/1000/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "SHIPPED"
  }'
```

### 7. 完成订单

```bash
curl -X PUT http://localhost:8080/api/orders/1000/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "COMPLETED"
  }'
```

---

## 错误处理

所有 API 在出错时会返回相应的 HTTP 状态码和错误信息：

- **400 Bad Request** - 请求参数错误
- **404 Not Found** - 资源不存在
- **500 Internal Server Error** - 服务器内部错误

**错误响应示例：**
```json
{
  "error": "客户不存在"
}
```

---

## 数据存储说明

当前版本使用内存存储（ConcurrentHashMap），数据在应用重启后会丢失。如需持久化存储，可以集成数据库（如 MySQL、PostgreSQL 等）。

---

## 监控和管理

### 健康检查

```bash
curl http://localhost:8080/actuator/health
```

**响应：**
```json
{
  "status": "UP"
}
```

### 应用信息

```bash
curl http://localhost:8080/actuator/info
```

### 监控指标

```bash
curl http://localhost:8080/actuator/metrics
```

---

## 许可证

MIT License

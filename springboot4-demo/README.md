# Spring Boot 订单管理系统

这是一个基于 Spring Boot 3.3.5 的简单订单管理系统，展示了现代 Spring Boot 应用的核心功能。

## 项目特性

- 完整的订单管理流程
- 商品管理（增删改查）
- 客户管理（增删改查）
- 订单创建和状态管理
- 库存管理
- RESTful API 设计
- 内存数据存储（可扩展为数据库）

## 技术栈

- **Spring Boot 3.3.5**
- **Java 17**
- **Maven**
- **Lombok**
- **Spring Boot Actuator**

## 项目结构

```
springboot4-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java              # 主应用类
│   │   │   ├── controller/
│   │   │   │   ├── OrderController.java           # 订单 API
│   │   │   │   ├── ProductController.java         # 商品 API
│   │   │   │   ├── CustomerController.java        # 客户 API
│   │   │   │   ├── HelloController.java           # Hello API
│   │   │   │   └── UserController.java            # User CRUD API
│   │   │   ├── service/
│   │   │   │   ├── OrderService.java             # 订单服务
│   │   │   │   ├── ProductService.java           # 商品服务
│   │   │   │   └── CustomerService.java          # 客户服务
│   │   │   └── model/
│   │   │       ├── Order.java                    # 订单模型
│   │   │       ├── OrderItem.java                # 订单项模型
│   │   │       ├── Product.java                  # 商品模型
│   │   │       ├── Customer.java                 # 客户模型
│   │   │       └── User.java                     # 用户模型
│   │   └── resources/
│   │       └── application.yml                    # 应用配置
├── API_DOCUMENTATION.md                          # API 详细文档
├── README.md                                      # 项目说明
└── pom.xml                                        # Maven配置
```

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.6+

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

## 订单系统功能演示

本项目包含一个完整的订单管理系统，主要功能包括：

### 1. 商品管理
- 查看所有商品
- 获取单个商品详情
- 搜索商品（按名称、描述、分类）
- 创建新商品
- 更新商品信息
- 删除商品（软删除）

### 2. 客户管理
- 查看所有客户
- 获取单个客户详情
- 搜索客户（按姓名、邮箱、电话）
- 创建新客户
- 更新客户信息
- 删除客户

### 3. 订单管理
- 查看所有订单
- 获取订单详情（包含订单项）
- 查看客户订单
- 按状态筛选订单
- 创建新订单（自动检查库存并扣减）
- 更新订单状态
- 取消订单（自动恢复库存）

### 订单状态流转

```
PENDING（待支付）
    ↓
PAID（已支付）
    ↓
SHIPPED（已发货）
    ↓
COMPLETED（已完成）

任何阶段都可以 → CANCELLED（已取消）
```

## 快速开始

### 前置条件

- JDK 17+
- Maven 3.6+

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

## API 端点

### 订单管理 API

- `GET /api/orders` - 获取所有订单
- `GET /api/orders/{id}` - 获取订单详情（包含订单项）
- `GET /api/orders/customer/{customerId}` - 获取客户的订单
- `GET /api/orders/status/{status}` - 根据状态获取订单
- `POST /api/orders` - 创建订单
- `PUT /api/orders/{id}/status` - 更新订单状态
- `PUT /api/orders/{id}/cancel` - 取消订单

### 商品管理 API

- `GET /api/products` - 获取所有商品
- `GET /api/products/{id}` - 获取商品详情
- `GET /api/products/search?keyword=xxx` - 搜索商品
- `POST /api/products` - 创建商品
- `PUT /api/products/{id}` - 更新商品
- `DELETE /api/products/{id}` - 删除商品

### 客户管理 API

- `GET /api/customers` - 获取所有客户
- `GET /api/customers/{id}` - 获取客户详情
- `GET /api/customers/search?keyword=xxx` - 搜索客户
- `POST /api/customers` - 创建客户
- `PUT /api/customers/{id}` - 更新客户
- `DELETE /api/customers/{id}` - 删除客户

### 基础 API

- `GET /api/hello` - Hello World
- `GET /api/hello/name?name=xxx` - 带参数的问候
- `GET /api/info` - 应用信息

### 用户管理 API

- `GET /api/users` - 获取所有用户
- `GET /api/users/{id}` - 根据ID获取用户
- `POST /api/users` - 创建新用户
- `PUT /api/users/{id}` - 更新用户
- `DELETE /api/users/{id}` - 删除用户
- `GET /api/users/search?name=xxx` - 按姓名搜索用户

### 监控端点

- `GET /actuator/health` - 健康检查
- `GET /actuator/info` - 应用信息
- `GET /actuator/metrics` - 监控指标

## API 使用示例

### 创建订单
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
        "quantity": 2
      }
    ]
  }'
```

### 查看订单详情
```bash
curl http://localhost:8080/api/orders/1000
```

### 更新订单状态
```bash
curl -X PUT http://localhost:8080/api/orders/1000/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "PAID"
  }'
```

### 取消订单
```bash
curl -X PUT http://localhost:8080/api/orders/1000/cancel
```

### 查看所有商品
```bash
curl http://localhost:8080/api/products
```

### 搜索商品
```bash
curl "http://localhost:8080/api/products/search?keyword=电脑"
```

### 创建商品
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

### 查看所有客户
```bash
curl http://localhost:8080/api/customers
```

### 创建客户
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

### 获取用户（旧版 API）
```bash
curl http://localhost:8080/api/users
```

## Spring Boot 3 新特性

本项目展示了 Spring Boot 3.3.5 的一些特性：

1. **Java 17+ 支持** - 使用现代 Java 版本
2. **Jakarta EE 10** - 使用 jakarta.* 命名空间
3. **改进的 Actuator** - 增强的监控和管理功能
4. **性能优化** - 更快的启动时间和更低的内存占用

## 测试数据

系统启动时会自动初始化一些测试数据：

### 预置客户
- 张三 (zhangsan@example.com)
- 李四 (lisi@example.com)
- 王五 (wangwu@example.com)

### 预置商品
- 笔记本电脑 (¥5999.00) - 库存: 50
- 无线鼠标 (¥99.00) - 库存: 200
- 机械键盘 (¥299.00) - 库存: 150
- USB数据线 (¥29.90) - 库存: 500
- 手机支架 (¥59.00) - 库存: 300

## 健康检查

```bash
curl http://localhost:8080/actuator/health
```

预期响应：
```json
{
  "status": "UP"
}
```

## 详细 API 文档

查看 [API_DOCUMENTATION.md](./API_DOCUMENTATION.md) 获取完整的 API 文档和更多示例。

## 许可证

MIT License

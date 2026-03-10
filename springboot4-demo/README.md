# Spring Boot 4 Demo Project

这是一个基于 Spring Boot 4 的演示项目，展示了现代 Spring Boot 应用的核心功能。

## 技术栈

- **Spring Boot 4.0.0**
- **Java 21**
- **Maven**
- **Lombok**
- **Spring Boot Actuator**

## 项目结构

```
springboot4-demo/
├── src/
│   ├── main/
│   │   ├── java/com/example/demo/
│   │   │   ├── DemoApplication.java          # 主应用类
│   │   │   ├── controller/
│   │   │   │   ├── HelloController.java      # Hello API
│   │   │   │   └── UserController.java       # User CRUD API
│   │   │   ├── service/
│   │   │   │   └── UserService.java          # 用户服务
│   │   │   └── model/
│   │   │       └── User.java                # 用户模型
│   │   └── resources/
│   │       └── application.yml              # 应用配置
└── pom.xml                                   # Maven配置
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

## API 端点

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

### 获取所有用户
```bash
curl http://localhost:8080/api/users
```

### 创建新用户
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "赵六",
    "email": "zhaoliu@example.com",
    "description": "新用户"
  }'
```

### 获取单个用户
```bash
curl http://localhost:8080/api/users/1
```

### 更新用户
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "张三（更新）",
    "email": "zhangsan_updated@example.com",
    "description": "更新后的用户信息"
  }'
```

### 删除用户
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

### 搜索用户
```bash
curl "http://localhost:8080/api/users/search?name=张"
```

## Spring Boot 4 新特性

本项目展示了 Spring Boot 4 的一些特性：

1. **Java 21 支持** - 使用最新的 Java LTS 版本
2. **Jakarta EE 10** - 使用 jakarta.* 命名空间
3. **改进的 Actuator** - 增强的监控和管理功能
4. **性能优化** - 更快的启动时间和更低的内存占用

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

## 许可证

MIT License

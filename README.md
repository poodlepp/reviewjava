# reviewjava

一个基于 **Java 21 + Spring Boot 4.0.6** 的“**单体但模块化**”示例项目，使用 **Spring Modulith** 组织模块边界，提供最小可运行的用户/订单 REST API。

## 技术栈

- Java 21
- Maven
- Spring Boot 4.0.6
- Spring Modulith
- Spring Web
- Bean Validation
- Spring Data JPA
- PostgreSQL Driver
- Flyway
- Spring Boot Actuator
- Spring Boot Docker Compose Support
- Spring Configuration Processor
- Lombok
- springdoc-openapi
- Testcontainers (PostgreSQL)

## 模块划分

- `common`：通用异常、错误响应等
- `user`：用户模块（controller / application / domain / infrastructure）
- `order`：订单模块（controller / application / domain / infrastructure）

`order` 模块仅通过 `user::api` 访问用户模块公开接口，模块边界通过 Spring Modulith 声明并可在测试中验证。

## 启动方式

### 方式一：使用 Spring Boot Docker Compose Support（推荐本地开发）

1. 确保本机安装 Docker / Docker Compose。
2. 启动应用：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

`dev` 配置会启用 `compose.yaml`，自动管理 PostgreSQL。

### 方式二：手动启动 PostgreSQL

```bash
docker compose up -d
mvn spring-boot:run
```

默认数据库配置：

- host: `localhost`
- port: `5432`
- database: `reviewjava`
- username: `reviewjava`
- password: `reviewjava`

也可通过环境变量覆盖：

- `DB_HOST`
- `DB_PORT`
- `DB_NAME`
- `DB_USERNAME`
- `DB_PASSWORD`

## 构建与测试

```bash
mvn test
```

## API 地址

- Swagger UI：`http://localhost:8080/swagger-ui.html`
- OpenAPI JSON：`http://localhost:8080/v3/api-docs`
- Actuator：`http://localhost:8080/actuator`
- Modulith Actuator（启用后）：`http://localhost:8080/actuator/modulith`

## 示例接口

### 创建用户

```bash
curl -X POST http://localhost:8080/api/users \
  -H 'Content-Type: application/json' \
  -d '{
    "name": "Alice",
    "email": "alice@example.com"
  }'
```

### 查询用户

```bash
curl http://localhost:8080/api/users/{userId}
```

### 创建订单

```bash
curl -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{
    "userId": "{userId}",
    "description": "Spring Modulith Book",
    "quantity": 1
  }'
```

### 查询订单

```bash
curl http://localhost:8080/api/orders/{orderId}
```

## 数据库迁移

Flyway 脚本位于：

- `src/main/resources/db/migration/V1__init_schema.sql`

## 测试说明

- `ReviewjavaApiIntegrationTest`：基于 Testcontainers 的集成测试，覆盖用户与订单主流程。
- `ReviewjavaModularityTest`：验证 Spring Modulith 模块边界。
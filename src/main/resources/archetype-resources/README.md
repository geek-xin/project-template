# ${artifactId}

基于 Project Template Archetype 生成的企业级 Spring Boot 后端服务。

## 技术栈

| 组件 | 版本 |
| --- | --- |
| Java | 21 |
| Spring Boot | 3.5.x |
| MyBatis-Plus | 3.5.11 |
| MySQL | 9.x |
| Redis (Redisson) | 3.45.x |
| Apache Kafka | Spring Kafka |
| Flyway | 11.3.x |
| SpringDoc OpenAPI | 2.8.x |
| JUnit 5 + Mockito | Spring Boot Test |

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.9+
- MySQL 8.0+
- Redis 7.x（可选）
- Kafka 3.x（可选）

### 本地开发

```bash
# 1. 创建数据库
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS ${artifactId} DEFAULT CHARSET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# 2. 配置环境变量（可选）
export DB_PASSWORD=your_password

# 3. 启动应用
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

# 4. 访问 Swagger UI
open http://localhost:8080/swagger-ui.html
```

## 常用命令

```bash
./mvnw clean install                    # 构建
./mvnw test                             # 测试
./mvnw test -Dtest=UserServiceTest       # 指定测试类
./mvnw verify                           # 覆盖率报告
```

## 项目结构

```
${artifactId}/
├── src/main/java/${package}/
│   ├── ${artifactId}Application.java   # 启动类
│   ├── config/                         # 配置类
│   ├── common/                         # 公共基础设施
│   └── web/                            # 业务代码
└── src/main/resources/
    ├── application.yml / -dev.yml / -prod.yml
    └── db/migration/                   # Flyway 迁移
```

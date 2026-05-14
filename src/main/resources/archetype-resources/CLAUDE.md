# CLAUDE.md

本文件为 Claude Code 代理提供上下文，指导在 ${artifactId} 项目中进行开发。

## 项目概览

| 属性 | 值 |
| --- | --- |
| 项目名称 | ${artifactId} |
| 版本号 | ${version} |
| 编程语言 | Java 21 |
| 构建工具 | Maven |
| 主框架 | Spring Boot 3.x |
| ORM | MyBatis-Plus 3.5.x |
| 缓存 | Redis（Redisson） |
| 消息队列 | Apache Kafka |
| API 文档 | SpringDoc OpenAPI |

## 常用命令

```bash
./mvnw clean install                                  # 构建
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev # 本地启动
./mvnw test                                           # 全量测试
./mvnw test -Dtest=UserServiceTest                     # 指定测试类
./mvnw verify                                         # 覆盖率报告
```

## 代码架构

```
src/main/java/${package}/
├── ${artifactId}Application.java         # Spring Boot 启动类
├── config/                               # MyBatis-Plus、Redis、Kafka、Swagger 配置
├── common/                               # 公共基础设施
│   ├── result/Result.java               # 统一响应体
│   ├── result/PageResult.java           # 分页响应体
│   ├── exception/BusinessException.java # 业务异常
│   ├── exception/GlobalExceptionHandler.java
│   ├── enums/ErrorCodeEnum.java         # 错误码
│   └── constants/CommonConstants.java   # 全局常量
└── web/                                  # 业务代码
    ├── controller/                       # REST 控制器
    ├── service/impl/                     # 服务层
    ├── mapper/                           # MyBatis-Plus Mapper
    └── model/{entity,dto,vo,vm,enums}/  # 数据对象
```

## 代码风格

- **Lombok**：@Data、@Builder、@Slf4j、@RequiredArgsConstructor
- **日志**：@Slf4j + log.info/warn/error，禁止 System.out.println
- **异常**：抛出 BusinessException，由 GlobalExceptionHandler 捕获
- **常量**：禁止魔法值，集中放 CommonConstants
- **Javadoc**：所有类/接口/方法/字段必须有 Javadoc（类含 @author geek @version）
- **命名**：类名 UpperCamelCase，方法/变量 lowerCamelCase，常量 UPPER_SNAKE_CASE

## API 规范

```
GET    /api/v1/{resource}         # 列表
GET    /api/v1/{resource}/{id}    # 单条
POST   /api/v1/{resource}         # 创建
PUT    /api/v1/{resource}/{id}    # 更新
DELETE /api/v1/{resource}/{id}    # 删除
```

所有接口统一返回 `Result<T>` 格式。

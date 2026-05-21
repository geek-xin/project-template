# CLAUDE.md

本文件为 Claude Code 代理提供完整上下文，指导其维护**自定义 Maven Archetype 骨架**。该 archetype 用于从零生成企业级 Spring Boot Maven 工程，团队成员可通过 `mvn archetype:generate` 基于此骨架快速创建新项目。

与 Claude Code 交互时，强制使用中文表达。

---

## ⚠️ 重要提示：请先阅读 [CONTRIBUTING.md](./CONTRIBUTING.md)

**在对本 archetype 项目进行任何更改之前**，必须阅读 CONTRIBUTING.md，以了解：

- 文档要求（所有更改必须同步更新相关文档）
- 提交信息格式（gitmoji 风格）
- 测试要求
- 代码/模板变更规范

---

## 🎯 代理的核心任务

当用户发起以下指令时，代理须严格按本文档规范执行：

| 用户指令 | 代理行为 |
| --- | --- |
| `初始化 archetype` / `init archetype` | 创建完整的 Maven Archetype 项目结构，含所有模板文件 |
| `添加模块 {模块名}` | 在 archetype-resources 中新增一个完整 CRUD 模块的模板文件 |
| `更新依赖 {依赖名}` | 修改 archetype 中生成的 pom.xml 模板，更新依赖版本 |
| `发布 archetype` | 执行 `mvn clean install` + 验证 archetype 可正常生成项目 |
| `从项目生成 archetype` | 将现有 Spring Boot 项目转换为 archetype 骨架模板 |

---

## 📌 项目概览

本项目是一个 **Maven Archetype**，用于生成企业级 Spring Boot 后端工程。它是一个骨架模板项目，自身不包含业务代码，而是定义了目标项目的结构、配置和基础设施代码。

| 属性 | 值 |
| --- | --- |
| 项目类型 | Maven Archetype |
| Archetype GroupId | `com.${company}`（一般为公司域名的倒序） |
| Archetype ArtifactId | `${project}-archetype` |
| Archetype Version | 1.0.0 |
| 目标项目语言 | Java 21 (JDK 21) |
| 目标构建工具 | Maven |
| 目标主框架 | Spring Boot 3.x |
| 目标 ORM | MyBatis-Plus 3.5.x |
| 目标缓存 | Redis（Redisson） |
| 目标消息队列 | Apache Kafka |
| 代码简化 | Lombok |
| 目标 API 文档 | SpringDoc OpenAPI（Swagger UI） |
| 目标数据库迁移 | Flyway |
| 目标测试框架 | JUnit 5 + Mockito |

### Archetype 变量说明

Archetype 模板文件中使用变量占位符，在生成项目时由用户输入替换：

| 变量名 | 说明 | 默认值 |
| --- | --- | --- |
| `${groupId}` | 目标项目 GroupId | 用户在 `archetype:generate` 时输入 |
| `${artifactId}` | 目标项目 ArtifactId | 用户在 `archetype:generate` 时输入 |
| `${version}` | 目标项目版本 | 用户在 `archetype:generate` 时输入 |
| `${package}` | 目标项目基础包名 | 同 `${groupId}` |
| `__packageInPathFormat__` | 包名路径格式（`.` → `/`） | 自动推导 |

> 注意：Archetype 模板中所有 `${xxx}` 变量都会在生成时被替换。所有 Java 源文件放在 `archetype-resources/src/main/java/__packageInPathFormat__/` 下。

---

## 🗂️ Archetype 项目目录结构

代理维护本 archetype 项目时，须严格按以下结构创建和更新所有目录文件：

```
{archetypeArtifactId}/
├── src/main/resources/
│   ├── archetype-resources/                    # ★ 核心：生成目标项目的模板文件
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── java/__packageInPathFormat__/
│   │   │   │   │   ├── Application.java                       # 启动类模板
│   │   │   │   │   ├── config/
│   │   │   │   │   │   ├── MybatisPlusConfig.java            # 分页插件、乐观锁
│   │   │   │   │   │   ├── RedisConfig.java                  # Redis 序列化配置
│   │   │   │   │   │   ├── KafkaConfig.java                  # Kafka 配置
│   │   │   │   │   │   └── SwaggerConfig.java                # OpenAPI 配置
│   │   │   │   │   ├── common/
│   │   │   │   │   │   ├── result/
│   │   │   │   │   │   │   ├── Result.java                   # 统一响应体
│   │   │   │   │   │   │   └── PageResult.java               # 分页响应体
│   │   │   │   │   │   ├── exception/
│   │   │   │   │   │   │   ├── BusinessException.java        # 业务异常
│   │   │   │   │   │   │   └── GlobalExceptionHandler.java   # 全局异常处理器
│   │   │   │   │   │   ├── enums/
│   │   │   │   │   │   │   └── ErrorCodeEnum.java            # 错误码枚举
│   │   │   │   │   │   └── constants/
│   │   │   │   │   │       └── CommonConstants.java          # 全局常量
│   │   │   │   │   └── web/
│   │   │   │   │       ├── controller/                       # Controller 模板
│   │   │   │   │       ├── service/                          # Service 模板
│   │   │   │   │       │   └── impl/                         # ServiceImpl 模板
│   │   │   │   │       ├── mapper/                           # Mapper 模板
│   │   │   │   │       └── model/
│   │   │   │   │           ├── entity/                       # Entity 模板
│   │   │   │   │           ├── dto/                          # DTO 模板
│   │   │   │   │           ├── vo/                           # VO 模板
│   │   │   │   │           ├── vm/                           # VM 模板
│   │   │   │   │           └── enums/                        # 模块枚举
│   │   │   │   └── resources/
│   │   │   │       ├── application.yml                       # 主配置模板
│   │   │   │       ├── application-dev.yml                   # 开发环境配置
│   │   │   │       ├── application-prod.yml                  # 生产环境配置
│   │   │   │       ├── db/migration/
│   │   │   │       │   └── V1__init_schema.sql               # 初始化建表 SQL
│   │   │   │       └── mapper/                               # MyBatis XML 模板
│   │   │   └── test/
│   │   │       └── java/__packageInPathFormat__/
│   │   │           └── web/
│   │   │               └── service/                          # 单元测试模板
│   │   ├── pom.xml                                           # ★ 目标项目 pom.xml 模板
│   │   ├── .gitignore                                        # 目标项目 .gitignore
│   │   ├── README.md                                         # 目标项目 README
│   │   └── CLAUDE.md                                         # 目标项目 CLAUDE.md
│   └── META-INF/
│       └── maven/
│           └── archetype-metadata.xml                         # ★ Archetype 描述文件
├── pom.xml                                                    # ★ Archetype 项目自身 POM
├── CLAUDE.md                                                  # 本文件
└── CONTRIBUTING.md
```

### archetype-metadata.xml 规范

创建 `archetype-metadata.xml` 时，必须包含以下配置：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<archetype-descriptor
    xmlns="http://maven.apache.org/plugins/maven-archetype-plugin/archetype-descriptor/1.1.0"
    xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://maven.apache.org/plugins/maven-archetype-plugin/archetype-descriptor/1.1.0
    http://maven.apache.org/xsd/archetype-descriptor-1.1.0.xsd"
    name="${artifactId}">

    <!-- 所有 Java 源文件 -->
    <fileSets>
        <!-- 主代码 -->
        <fileSet filtered="true" packaged="true" encoding="UTF-8">
            <directory>src/main/java</directory>
            <includes>
                <include>**/*.java</include>
            </includes>
        </fileSet>

        <!-- 资源文件（非 Java） -->
        <fileSet filtered="true" packaged="false" encoding="UTF-8">
            <directory>src/main/resources</directory>
            <includes>
                <include>**/*.yml</include>
                <include>**/*.yaml</include>
                <include>**/*.sql</include>
                <include>**/*.xml</include>
            </includes>
        </fileSet>

        <!-- 测试代码 -->
        <fileSet filtered="true" packaged="true" encoding="UTF-8">
            <directory>src/test/java</directory>
            <includes>
                <include>**/*.java</include>
            </includes>
        </fileSet>

        <!-- 根目录文件 -->
        <fileSet filtered="true" packaged="false" encoding="UTF-8">
            <directory></directory>
            <includes>
                <include>.gitignore</include>
                <include>README.md</include>
                <include>CLAUDE.md</include>
            </includes>
        </fileSet>
    </fileSets>
</archetype-descriptor>
```

### Archetype 模板语法

模板文件中引用 **Archetype 变量**，生成项目时 maven-archetype-plugin 会自动替换：

| 语法 | 说明 | 示例 |
| --- | --- | --- |
| `${groupId}` | 引用变量 | `<groupId>${groupId}</groupId>` |
| `${artifactId}` | 引用变量 | `<artifactId>${artifactId}</artifactId>` |
| `#set( $symbol_pound = '#' )` | Velocity 转义 | 用于 pom.xml 中的 `#` 注释 |
| `$symbol_escape` | 反斜杠转义 | 用于正则或特殊字符 |
| `__packageInPathFormat__` | 自动转换的包路径 | `src/main/java/__packageInPathFormat__/` |

> **关键约束**：模板文件中所有 Java 代码必须直接使用目标项目的包名 `${package}`，而不是 archetype 的包名。

---

## ⚙️ archetype 项目 pom.xml

代理应生成以下 archetype 自身 POM：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.{company}</groupId>
    <artifactId>{project}-archetype</artifactId>
    <version>1.0.0</version>
    <packaging>maven-archetype</packaging>

    <name>{project} Archetype</name>
    <description>Custom Maven Archetype for {project} Spring Boot services</description>

    <build>
        <extensions>
            <extension>
                <groupId>org.apache.maven.archetype</groupId>
                <artifactId>archetype-packaging</artifactId>
                <version>3.3.0</version>
            </extension>
        </extensions>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-archetype-plugin</artifactId>
                <version>3.3.0</version>
            </plugin>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-resources-plugin</artifactId>
                <version>3.3.1</version>
                <configuration>
                    <escapeString>\</escapeString>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

---

## 🔄 模版文件编写规范

### 目标项目 pom.xml 模板要点

`archetype-resources/pom.xml` 中所有变量占位符，在生成时由用户输入替换：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" ...>
    <modelVersion>4.0.0</modelVersion>

    <groupId>${groupId}</groupId>
    <artifactId>${artifactId}</artifactId>
    <version>${version}</version>
    <packaging>jar</packaging>

    <!-- 以下依赖版本和配置保持固定，与 archetype 定义的版本一致 -->
    ...
</project>
```

### Java 类模板要点

所有 Java 类模板位于 `archetype-resources/src/main/java/__packageInPathFormat__/` 下，**文件第一行必须是包声明**，使用变量 `${package}`：

```java
package ${package}.config;

import ...;

/**
 * MyBatis-Plus 配置。
 *
 * @author geek
 * @version 1.0.0
 */
@Configuration
public class MybatisPlusConfig {
    // 内容与普通 Java 类一致，Archetype 变量仅用于包名和类名引用
}
```

### CRUD 模块模板文件清单

当用户输入 `添加模块 {EntityName}` 时，代理须在 `archetype-resources` 中生成以下 **9 个模版文件**：

| 模板文件 | 在 archetype-resources 中的路径 | 说明 |
| --- | --- | --- |
| `${entity}Entity.java` | `src/main/java/__packageInPathFormat__/web/model/entity/` | 实体模板 |
| `${entity}Vm.java` | `src/main/java/__packageInPathFormat__/web/model/vm/` | 入参模板 |
| `${entity}Dto.java` | `src/main/java/__packageInPathFormat__/web/model/dto/` | DTO 模板 |
| `${entity}Vo.java` | `src/main/java/__packageInPathFormat__/web/model/vo/` | VO 模板 |
| `${entity}Mapper.java` | `src/main/java/__packageInPathFormat__/web/mapper/` | Mapper 接口模板 |
| `${entity}Mapper.xml` | `src/main/resources/mapper/` | XML 映射模板 |
| `${entity}Service.java` | `src/main/java/__packageInPathFormat__/web/service/` | Service 接口模板 |
| `${entity}ServiceImpl.java` | `src/main/java/__packageInPathFormat__/web/service/impl/` | ServiceImpl 模板 |
| `${entity}Controller.java` | `src/main/java/__packageInPathFormat__/web/controller/` | Controller 模板 |

> 注意：文件名中 `${entity}` 为实体名占位符（如 `Order`），创建模板文件时直接使用此命名。生成目标项目后，用户按需重命名实体。

每个模板文件中的包名统一使用 `${package}`，例如 `package ${package}.web.model.entity;`。

#### ${entity}Entity.java 模板示例

```java
package ${package}.web.model.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * ${entity} 数据库实体。
 *
 * @author geek
 * @version 1.0.0
 */
@Data
@TableName("${tableName}")
public class ${entity}Entity {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    // --- 业务字段 ---
    // TODO 在此处添加业务字段

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    @TableLogic
    private Integer isDeleted;
}
```

---

## 🏗️ 基础设施代码契约（模板）

`archetype-resources` 下的 `common/` 各模板类须遵守以下签名约定。这些类在目标项目中生成后，CRUD 代码直接依赖它们。

### Result\<T\> 模板

- 字段：`boolean success`、`int code`、`String message`、`T data`、`Object meta`、`Object error`、`long timestamp`
- 静态工厂：`Result.success(T data)`、`Result.fail(ErrorCodeEnum)`、`Result.fail(int code, String message)`
- 包名：`${package}.common.result`

### PageResult\<T\> 模板

- 字段：`List<T> records`、`long total`、`int page`、`int size`、`int totalPages`
- 静态工厂：`PageResult.of(IPage<T> page)`
- 包名：`${package}.common.result`

### BusinessException 模板

- 构造器：`BusinessException(ErrorCodeEnum)`、`BusinessException(ErrorCodeEnum, String detail)`
- 字段：`int code`、`String message`
- 包名：`${package}.common.exception`

### ErrorCodeEnum 模板

- 常量：`SUCCESS(200)`、`PARAM_ERROR(40001)`、`NOT_FOUND(40401)`、`UNAUTHORIZED(40101)`、`FORBIDDEN(40301)`、`INTERNAL_ERROR(50001)`
- 包名：`${package}.common.enums`

### 配置类模板包名

所有 config 模板统一使用包名 `${package}.config`：

| 模板文件 | 类名 | 包名 |
| --- | --- | --- |
| MybatisPlusConfig.java | `MybatisPlusConfig` | `${package}.config` |
| RedisConfig.java | `RedisConfig` | `${package}.config` |
| KafkaConfig.java | `KafkaConfig` | `${package}.config` |
| SwaggerConfig.java | `SwaggerConfig` | `${package}.config` |

---

## 🔁 CRUD 模块模板生成规范

当用户输入 `添加模块 {EntityName}` 时，代理必须按顺序在 `archetype-resources` 下生成上述 **9 个模版文件**，缺一不可。

### 5 个标准 CRUD 接口模板

| 方法 | HTTP | 路径 | 说明 |
| --- | --- | --- | --- |
| `create` | POST | `/api/v1/${resource}` | 新增 |
| `update` | PUT | `/api/v1/${resource}/{id}` | 全量更新 |
| `deleteById` | DELETE | `/api/v1/${resource}/{id}` | 逻辑删除 |
| `getById` | GET | `/api/v1/${resource}/{id}` | 单条查询 |
| `page` | GET | `/api/v1/${resource}` | 分页列表 |

> 注意：在模板文件中编写 CRUD 接口时，路径中的 `/${resource}` 应作为模板字符串保留 `${resource}`。用户在生成项目后按需替换。

### Entity 模板必含基础字段

| 字段 | 类型 | 注解 | 说明 |
| --- | --- | --- | --- |
| `id` | `Long` | `@TableId(type = IdType.ASSIGN_ID)` | 雪花算法主键 |
| `createdAt` | `LocalDateTime` | — | 创建时间 |
| `updatedAt` | `LocalDateTime` | — | 更新时间 |
| `isDeleted` | `Integer` | `@TableLogic` | 逻辑删除 |

### Vm 校验注解要求

- 字符串字段：`@NotBlank` + `@Length`
- 数字字段：`@NotNull` + `@Min` / `@Max`
- 嵌套对象：`@Valid`
- 日期字段：`@NotNull` + `@JsonFormat`

---

## 🔄 Archetype 开发工作流程

### 维护 archetype 步骤

1. 修改 `archetype-resources/` 下的模板文件
2. 如有新文件加入，同步更新 `archetype-metadata.xml` 的 `includes` 配置
3. 执行 `mvn clean install` 将 archetype 安装到本地仓库
4. 验证生成：`mvn archetype:generate -DarchetypeCatalog=local`
5. 选择刚刚安装的 archetype，填入 GroupId / ArtifactId / Version / Package
6. 验证生成的项目可正常编译（`mvn compile`）

### 从现有项目转换 archetype

如果需要将已存在的 Spring Boot 项目转换为 archetype 模板：

1. 在目标项目中执行：`mvn archetype:create-from-project`
2. 生成的 archetype 位于 `target/generated-sources/archetype/`
3. 将此目录复制为独立的 archetype 项目
4. 清理其中的 `target/`、`.git/` 等无关目录
5. 调整 `archetype-metadata.xml` 的 fileSets
6. 审查模板文件中的包名是否已正确变量化

### 提交前

```bash
# 1. 安装到本地仓库，确保无编译错误
mvn clean install

# 2. 快速验证：生成一个测试项目
mvn archetype:generate \
  -DarchetypeGroupId=com.{company} \
  -DarchetypeArtifactId={project}-archetype \
  -DarchetypeVersion=1.0.0 \
  -DarchetypeCatalog=local \
  -DgroupId=com.example \
  -DartifactId=test-project \
  -Dversion=1.0.0 \
  -DinteractiveMode=false

# 3. 验证生成的项目可编译
cd test-project && mvn compile

# 4. 清理测试项目
cd .. && rm -rf test-project

# 5. 使用 gitmoji 风格提交
git commit -m "✨ feat: 新增订单模块 archetype 模板"
```

### gitmoji 速查

| Emoji | 含义 | 示例 |
| --- | --- | --- |
| ✨ | 新增模板/功能 | `✨ feat: 新增订单模块模板` |
| 🐛 | 修复模板 Bug | `🐛 fix: 修复模板中包名变量未替换` |
| ♻️ | 重构模板 | `♻️ refactor: 重构通用层模板结构` |
| 📝 | 文档 | `📝 docs: 更新 archetype 使用说明` |
| ✅ | 验证 | `✅ test: 补充 archetype 生成验证` |
| 🔧 | 配置 | `🔧 chore: 更新 archetype-metadata.xml` |

---

## ⚙️ 常用命令

```bash
# Archetype 开发
mvn clean install                                                    # 安装到本地仓库
mvn archetype:generate -DarchetypeCatalog=local                      # 交互式生成验证
mvn archetype:generate \
  -DarchetypeGroupId=com.{company} \
  -DarchetypeArtifactId={project}-archetype \
  -DarchetypeVersion=1.0.0 \
  -DarchetypeCatalog=local \
  -DgroupId=com.example \
  -DartifactId=demo-project \
  -Dversion=1.0.0 \
  -DinteractiveMode=false                                            # 非交互式生成验证

# 从现有项目生成 archetype（在目标项目中执行）
mvn archetype:create-from-project                                    # 自动生成 archetype

# 部署 archetype
mvn deploy                                                           # 部署到远程仓库
```

---

## 💻 模板代码风格

### 基本规范

- **语言**：Java 21，可使用 Records、Pattern Matching、Sealed Class 等新特性
- **类名**：所有类名必须使用 **UpperCamelCase**
- **注解优先**：使用 Lombok 消除样板代码（`@Data`、`@Builder`、`@Slf4j`、`@RequiredArgsConstructor`）
- **日志**：统一使用 `@Slf4j`，禁止使用 `System.out.println`
- **异常处理**：统一抛出 `BusinessException`，由 `GlobalExceptionHandler` 捕获
- **常量**：禁止魔法值，集中放 `CommonConstants`

### 命名规范

| 类型 | 规范 | 示例 |
| --- | --- | --- |
| 所有类名 | UpperCamelCase | `UserEntity` `UserDto` `UserVo` |
| 方法名 / 变量名 | lowerCamelCase | `getUserById` `pageSize` |
| 常量 | UPPER_SNAKE_CASE | `MAX_RETRY_COUNT` `DEFAULT_PAGE_SIZE` |
| 数据库表名/字段 | lower_snake_case | `user_order` `created_at` |
| 接口路径 | kebab-case | `/api/v1/user-orders` |

### Javadoc 注释规范

所有类、接口、字段、方法必须编写 Javadoc：

| 元素 | 必填标签 | 格式要求 |
| --- | --- | --- |
| 类 / 接口 / 枚举 | `@author geek` `@version` | 首行描述职责 |
| 普通方法 / 抽象方法 | `@param` `@return` `@throws` | 每个入参单独一行 `@param` |
| 字段 / 枚举常量 | 无标签 | 单行 `/** 说明。*/` |

---

## 🌐 目标项目 API 规范（模板约定）

```
GET    /api/v1/{resource}        # 列表查询
GET    /api/v1/{resource}/{id}   # 单条查询
POST   /api/v1/{resource}        # 创建
PUT    /api/v1/{resource}/{id}   # 全量更新
PATCH  /api/v1/{resource}/{id}   # 局部更新
DELETE /api/v1/{resource}/{id}   # 删除
```

### 统一响应格式（模板约定）

```json
{
  "success": true,
  "code": 200,
  "message": "操作成功",
  "data": {},
  "meta": null,
  "error": null,
  "timestamp": 0
}
```

---

## 🗄️ 目标项目数据库规范

- 所有表结构变更通过 Flyway 迁移脚本管理
- 多表写操作使用 `@Transactional(rollbackFor = Exception.class)`
- 表名、字段名统一使用 `lower_snake_case`
- 每张表必须包含基础字段：`id`、`created_at`、`updated_at`、`is_deleted`

---

## 📨 Kafka / 💾 Redis 使用规范

**Kafka：**
- Topic 命名：`[项目名称].[模块].[事件]`，如 `shop.user.created`
- 消费者须实现幂等性，防止重复消费
- 消费失败须进入死信队列（DLQ）

**Redis：**
- Key 命名：`[项目名称]:[模块]:[业务标识]`，如 `shop:user:token:123`
- 必须设置合理的 TTL
- 缓存穿透、击穿、雪崩须有防护措施
- 分布式锁使用 Redisson

---

## 📚 文档要求

| 变更类型 | 需更新的文档 |
| --- | --- |
| 新增/修改模板 | 本 CLAUDE.md 中对应的目录结构说明 |
| archetype-metadata.xml 变更 | 更新 metadata 规范文档 |
| 依赖版本升级 | archetype-resources 中 pom.xml 模板版本同步更新 |
| 架构/模块调整 | ARCHITECTURE.md（如有） |

---

## ✅ 维护完成检查清单

代理完成 archetype 维护后，须逐项自检：

- [ ] 所有模板文件放在 `archetype-resources/` 下正确位置
- [ ] `archetype-metadata.xml` 的 `fileSets` 覆盖了所有新增模板文件
- [ ] 所有 Java 文件的第一行为 `package ${package}.xxx;`
- [ ] 所有模板文件使用 `${variable}` 而非硬编码的项目特定值
- [ ] 基础设施类（Result / PageResult / BusinessException / ErrorCodeEnum）签名符合契约
- [ ] CRUD 9 个模板文件全部生成
- [ ] Entity 模板含 4 个基础字段（`id`、`createdAt`、`updatedAt`、`isDeleted`）
- [ ] Vm 模板字段有完整校验注解
- [ ] 所有类、接口、字段、方法含 Javadoc
- [ ] 运行 `mvn clean install` 成功
- [ ] 运行 `mvn archetype:generate -DarchetypeCatalog=local` 验证生成的项目可编译

---

## 📖 相关文档索引

| 文档 | 说明 |
| --- | --- |
| `README.md` | Archetype 使用说明、安装方式、快速开始 |
| `CONTRIBUTING.md` | 贡献流程、模板规范、提交规范 |
| `ARCHITECTURE.md` | Archetype 架构、各模板职责 |
| `CHANGELOG.md` | 版本历史、模板变更说明 |

# Project Template Archetype

自定义 Maven Archetype，用于从零生成企业级 Spring Boot Maven 工程。团队成员可通过 `mvn archetype:generate` 基于此骨架快速创建新项目。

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

## 安装

```bash
# 克隆 archetype 项目
git clone <repository-url>
cd project-template

# 安装到本地 Maven 仓库
mvn clean install
```

## 使用

```bash
# 交互式生成
mvn archetype:generate -DarchetypeCatalog=local

# 非交互式生成
mvn archetype:generate \
  -DarchetypeGroupId=com.geek \
  -DarchetypeArtifactId=project-template-archetype \
  -DarchetypeVersion=1.0.0 \
  -DarchetypeCatalog=local \
  -DgroupId=com.example \
  -DartifactId=demo-project \
  -Dversion=1.0.0 \
  -DinteractiveMode=false

# 验证生成的项目
cd demo-project && ./mvnw compile
```

## 项目结构

```
project-template/
├── pom.xml                                          # Archetype 自身 POM
├── CLAUDE.md                                        # AI 编程助手规范
├── CONTRIBUTING.md                                  # 贡献流程
└── src/main/resources/
    ├── archetype-resources/                         # ★ 目标项目模板文件
    │   ├── pom.xml                                  # 目标项目 POM 模板
    │   ├── src/main/java/__packageInPathFormat__/   # Java 模板
    │   ├── src/main/resources/                     # 资源模板
    │   └── src/test/                               # 测试模板
    └── META-INF/maven/
        └── archetype-metadata.xml                   # Archetype 描述文件
```

## 相关文档

- [CLAUDE.md](./CLAUDE.md) — AI 编程助手完整操作规范
- [CONTRIBUTING.md](./CONTRIBUTING.md) — 贡献流程与模板规范

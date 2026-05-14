# CONTRIBUTING.md

## 贡献流程

1. 从 `main` 分支拉取最新代码并创建功能分支
2. 修改 `archetype-resources/` 下的模板文件
3. 如有新文件加入，同步更新 `archetype-metadata.xml` 的 `includes` 配置
4. 执行 `mvn clean install` 将 archetype 安装到本地仓库
5. 验证生成：`mvn archetype:generate -DarchetypeCatalog=local`，确保生成的项目可编译
6. 按 gitmoji 规范编写提交信息并提交
7. 提交 Pull Request 并等待代码评审

## 提交信息格式（gitmoji 风格）

| Emoji | 类型 | 用途 |
| --- | --- | --- |
| ✨ | feat | 新增模板/功能 |
| 🐛 | fix | 修复模板 Bug |
| ♻️ | refactor | 重构模板结构 |
| 📝 | docs | 文档更新 |
| ✅ | test | 测试/验证 |
| 🔧 | chore | 配置变更（archetype-metadata.xml 等） |
| 🚀 | perf | 性能优化 |
| 🔒 | security | 安全修复 |

示例：

```
✨ feat: 新增订单模块 archetype 模板
```

## 代码/模板变更规范

### 模板文件

- 所有 Java 文件第一行必须是 `package ${package}.xxx;`
- 所有模板文件使用 `${variable}` 而非硬编码的项目特定值
- 新增文件须同步更新 `archetype-metadata.xml` 的 `fileSets`
- 基础设施类（Result / PageResult / BusinessException / ErrorCodeEnum）签名须与 CLAUDE.md 契约一致
- CRUD 模板 9 个文件缺一不可

### 依赖升级

- 修改 `archetype-resources/pom.xml` 模板中的依赖版本
- 同步更新本 CLAUDE.md 和 README.md 中的版本号

## 文档要求

所有更改必须同步更新相关文档：

| 变更类型 | 需更新的文档 |
| --- | --- |
| 新增/修改模板 | CLAUDE.md 中对应的目录结构说明 |
| archetype-metadata.xml 变更 | metadata 规范文档 |
| 依赖版本升级 | archetype-resources 中 pom.xml 模板版本同步更新 |
| 架构/模块调整 | ARCHITECTURE.md（如有） |

## 测试要求

- 提交前须通过 `mvn clean install`
- 验证生成的项目可编译：`mvn archetype:generate` + `mvn compile`

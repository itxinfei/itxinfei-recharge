# 贡献指南

欢迎参与心飞充值（itxinfei-recharge）的开发。本文件说明提交改动前需要知道的约定。

## 项目现状

本仓库是心飞系列的话费充值项目，目前处于**旧栈归档维护**状态：Spring Boot 2.1.3.RELEASE + JDK 8 + Spring Cloud Consul + OpenFeign + MyBatis-Plus 3.1.2 + MySQL + Redis，Maven 多模块。新增功能前请先确认是否仍在维护范围内；升级到统一基线（Spring Boot 4.0.10 / JDK 25）需单独立项。

## 环境准备

| 项 | 版本 |
| --- | --- |
| JDK | 8 |
| Maven | 3.6+（各模块独立 pom） |
| 中间件 | MySQL、Redis、Consul（地址见各模块 `application-dev.yml`） |

> 三个调度模块继承 `itxinfei-recharge-parent`，该父 POM 尚未入库，完整构建调度模块前需先补齐父 POM。

## 提交流程

1. Fork 仓库，基于 `master` 创建特性分支，命名如 `feat/xxx`、`fix/xxx`。**主分支统一为 `master`，不要使用 `main`。**
2. 提交信息使用 Conventional Commits：`type(scope): 中文简述`，`type` 取 `feat` / `fix` / `refactor` / `docs` / `test` / `chore`。
3. 一个 PR 只做一件事，不混入全仓格式化、依赖升级或无关重命名。
4. 提交前在相关模块通过本地编译：

```bash
mvn -q -DskipTests clean package
```

只跑与本次改动相关的模块即可，但结果必须全绿；验证失败时修复后新建一笔提交，不要改写已推送的提交。

## 代码约束要点

- 包根统一为 `com.itxinfei.recharge`，新增类放入对应模块的既有包结构，不要恢复旧代号包名。
- Controller 不写业务逻辑，Service 不拼 HTTP 响应；入参用 DTO、出参用 VO，不裸返回实体。
- 充值下单、验证码、定时调度等关键链路的改动需说明对资金与幂等的影响。
- 不提交 `.env`、密钥、口令、证书、`target/`、日志与本地缓存；`.gitignore` 已忽略 Maven 产物。

## 行为与安全

参与讨论与评审请遵守 `CODE_OF_CONDUCT.md`。发现安全漏洞**不要公开提 Issue**，按 `SECURITY.md` 的渠道私下报告。

## 许可证

提交到本仓库的代码默认按 [Apache License 2.0](LICENSE) 授权；提交即表示你同意以该协议贡献。

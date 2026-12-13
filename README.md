# 心飞充值（itxinfei-recharge）

> 官网：<https://itxinfei-recharge.pages.dev/> ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-recharge> · <https://github.com/itxinfei/itxinfei-recharge>

心飞系列中的话费充值项目，覆盖充值服务端、话费充值对接、定时调度与前台页面。代号 `recharge`，主分支 `master`。

## 技术栈

| 分类 | 选型 |
| --- | --- |
| 运行时 | JDK 8 |
| 框架 | Spring Boot 2.1.3.RELEASE |
| 服务发现 | Spring Cloud Consul（`spring-cloud-starter-consul-discovery`） |
| 服务调用 | OpenFeign |
| 持久层 | MyBatis-Plus 3.1.2 + MySQL |
| 缓存 | Redis |
| 构建 | Maven（各模块独立 pom） |

以上版本取自仓库内 `pom.xml`，升级时以 `D:\MyCode\部署手册-中间件与数据.md` §2 为唯一真源。

## 模块

| 模块 | 说明 |
| --- | --- |
| `itxinfei-recharge-server` | 充值服务端，验证码与充值下单主流程，端口 56085，上下文 `/itxinfei-recharge` |
| `itxinfei-recharge-schedule-service` | 定时调度服务 |
| `itxinfei-recharge-schedule-job` | 调度任务执行端 |
| `itxinfei-recharge-schedule-feign` | 调度相关 Feign 客户端 |
| `itxinfei-recharge-web` | 前台页面 |
| `itxinfei-recharge-common` | 公共模块：缓存服务、常量、统一响应与异常类 |

## 快速开始

```bash
# 1. 服务端
cd itxinfei-recharge-server
mvn clean package -DskipTests
java -jar target/itxinfei-recharge-server-1.0-SNAPSHOT.jar

# 2. 启动依赖：MySQL、Redis、Consul（地址见各模块 application-dev.yml）
```

容器化：

```bash
cd itxinfei-recharge-server/src/main/docker
docker compose up -d --build
```

## 项目状态

- 本仓库属于旧代号统一改造范围，包根已归一为 `com.itxinfei.recharge`。
- 技术栈仍停留在 Spring Boot 2.1.3 + JDK 8，后续按统一基线分批升级。
- 调度三个模块统一继承 `itxinfei-recharge-parent`，该父 POM 尚未入库，构建前需先补齐。

## 许可

本仓库基于 [Apache License 2.0](LICENSE) 开源。

## 联系

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei)
- 微信公众号：心飞为你飞（`itxinfei88888888`）· 扫码关注

<img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">
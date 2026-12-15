# 心飞充值（itxinfei-recharge）

<p>
  <a href="https://gitee.com/itxinfei/itxinfei-recharge/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-recharge/badge/star.svg?theme=gvp" alt="star" /></a>
  <a href="https://gitee.com/itxinfei/itxinfei-recharge/members"><img src="https://gitee.com/itxinfei/itxinfei-recharge/badge/fork.svg?theme=gvp" alt="fork" /></a>
</p>

> 官网：<https://itxinfei-recharge.pages.dev/> ｜ 演示：<https://itxinfei-recharge.pages.dev/demo/>（访问码 itxinfei） ｜ 仓库：<https://gitee.com/itxinfei/itxinfei-recharge> · <https://github.com/itxinfei/itxinfei-recharge>

定位：一套话费充值的后端脚手架，把充值下单、渠道对接、定时调度和前台页面串成一条链路，可作为学习或二次开发的起点。代号 `recharge`，主分支 `master`。

### 痛点与解法

| 你关心的 | 这套怎么解 |
|---|---|
| 充值下单和渠道对接耦合在一起 | 服务端与充值对接分模块，Feign 调用解耦 |
| 定时对账、补单靠人工 | 独立的调度服务 + 任务执行端，统一调度 |
| 服务之间注册发现各自配置 | Spring Cloud Consul 统一服务发现 |
| 前台页面与后端混在一个工程 | `itxinfei-recharge-web` 独立前台页面 |

## 技术栈

| 分类 | 选型 |
| --- | --- |
| 运行时 | JDK 25 |
| 框架 | Spring Boot 4.0.10 |
| 服务发现 | Spring Cloud 2025.1.5 + Consul（`spring-cloud-starter-consul-discovery`） |
| 服务调用 | OpenFeign |
| 持久层 | MyBatis-Plus 3.5.18.1 + MySQL |
| 缓存 | Redis |
| 构建 | Maven（各模块独立 pom） |

以上版本取自仓库内 `pom.xml`，升级时以 `D:\MyCode\部署手册-中间件与数据.md` §2 为唯一真源。

## 关键数字

以下来自技术栈表与模块清单，是工程结构与版本统计，不是性能压测数据：

- **6 个模块**（根 pom 聚合 5 个 Maven 模块 + 1 个前端页面工程）：充值服务端、定时调度服务、调度任务、调度 Feign 客户端、公共模块、前台页面
- **Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / JDK 25 / MyBatis-Plus 3.5.18.1**，构建用 Maven
- 充值服务端端口 **56085**，上下文 `/itxinfei-recharge`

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
# 1. 在仓库根目录构建（根 pom 即聚合父 POM，全部模块一次编译）
mvn -DskipTests compile

# 2. 只打服务端 jar（-am 自动带上 common 等依赖模块）
mvn -pl itxinfei-recharge-server -am -DskipTests package
java -jar itxinfei-recharge-server/target/itxinfei-recharge-server-1.0-SNAPSHOT.jar

# 3. 启动依赖：MySQL、Redis、Consul（地址见各模块 application-dev.yml）
#    编译验证：JDK 25 + Maven 3.9.16 下 mvn -DskipTests compile 全 6 个 reactor 模块 BUILD SUCCESS（2026-12-15）
```

容器化：

```bash
cd itxinfei-recharge-server/src/main/docker
docker compose up -d --build
```

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="运营后台 · 充值订单" width="100%">
</div>

<p align="center"><sub>运营后台 · 充值订单</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-01.png" alt="渠道对账台 · 对账概览" width="100%">
</div>

<p align="center"><sub>渠道对账台 · 对账概览</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-02.png" alt="渠道对账台 · 差异明细" width="100%">
</div>

<p align="center"><sub>渠道对账台 · 差异明细</sub></p>

## 边界与项目状态

- 未做生产级压测与安全审计，属学习与二次开发用途，接真实支付渠道前请自行补齐。
- 本仓库属于旧代号统一改造范围，包根已归一为 `com.itxinfei.recharge`。
- 技术栈已升级到 **Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5**，与全仓基线一致；官网页与演示站按新版本描述。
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
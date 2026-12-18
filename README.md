<p align="center"><img src="docs/brand/banner.png" alt="心飞充值 · ITXINFEI RECHARGE" width="100%"/></p>

<h1 align="center">心飞充值</h1>

<p align="center">
  <b>话费充值后端脚手架：运营后台 / 用户端 / 商户端三端，充值下单、渠道对接、定时调度、商户对账拆成独立模块</b><br/>
  6 个工程模块（5 个 Maven 模块 + 1 个前台页面），Spring Boot 4.0.10 + Spring Cloud 2025.1.5，Consul 服务发现 + OpenFeign
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-recharge/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-recharge/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-recharge/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-recharge/demo/merchant/"><b>💼 商户端演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-recharge.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/merchant/"><b>💼 商户端演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-recharge" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-recharge" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-recharge/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-recharge/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-recharge/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-recharge/members"><img src="https://gitee.com/itxinfei/itxinfei-recharge/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="docs/badges/jdk.svg" alt="Java 25"/>
  <img src="docs/badges/spring-boot.svg" alt="Spring Boot 4.0.10"/>
  <img src="docs/badges/spring-cloud.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="docs/badges/license.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / 123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「快速开始」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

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
- 调度三个模块统一继承根 POM `itxinfei-recharge-parent`（已在仓库，即根 `pom.xml`），在仓库根目录执行 `mvn -DskipTests compile` 即可聚合构建全部 5 个 Maven 模块。

## 许可

本仓库基于 [Apache License 2.0](LICENSE) 开源。

## 联系

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei)
- 微信公众号：心飞为你飞（`itxinfei88888888`）· 扫码关注

<img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160">

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-recharge.md)　|　[下载 Word 版](docs/paid/商业交付方案-recharge.docx)
- 咨询与报价：itxinfei@gmail.com

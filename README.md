<p align="center"><img src="docs/brand/banner.png" alt="心飞充值 · ITXINFEI RECHARGE" width="100%"/></p>

<h1 align="center">心飞充值</h1>

<p align="center">
  <b>短信验证码服务 + 分布式任务调度框架的后端参考实现，配套充值业务三端静态演示</b><br/>
  5 个 Maven 模块（验证码服务 / 调度服务端 / 调度执行端 / Feign 客户端 / 公共模块），Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5，Consul 注册配置 + OpenFeign + ZooKeeper 选主
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei-recharge.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/merchant/"><b>💼 商户端演示</b></a>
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

<p align="center"><sub>演示站为静态 mock 数据，不对接真实后端；入口访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），演示账号 <code>admin / 123456</code> 已预填，各端登录页直接点「登录」即可。完整后端需按「启动」本地部署。GitHub Pages 为备用镜像。</sub></p>

---

> **⚠️ 先说清楚：克隆下来跑不起来是正常的**
>
> 本仓库只开放源码，不含建库脚本。数据库表结构与初始化数据随商业授权 / 私有化部署交付，克隆后启动连不上数据源属于预期现象，不是文件漏传。
>
> - **只想知道长什么样** → 点上面的演示地址，静态 mock 数据，不用装任何东西。
> - **要能真跑起来** → 拿预置虚拟机镜像（数据库、缓存、注册中心、消息队列全部配好，导入即用），或走私有化交付同时获取建库脚本。
> - **只想读代码、看架构** → 完全不受影响。
>
> 联系方式见文末。

## 60 秒看懂

充值/短信类系统里，验证码生成校验和定时任务调度最容易和业务代码缠在一起：验证码散落在各业务服务、定时任务靠单机 cron 重复执行、调度服务和执行端耦合。这套工程把这两块抽成独立模块，充值业务界面则用静态演示站呈现。

| 你关心的事 | 心飞充值怎么处理 |
| --- | --- |
| 验证码生成、存储、下发、校验耦合在业务里 | 独立 `itxinfei-recharge-server` 验证码服务，`/generate` 生成、Redis 存储、腾讯云短信下发，`/verify` 校验，分层为 generator / store / handler / sms |
| 定时对账、补单靠人工或单机 cron，多实例会重复执行 | `schedule-service` 统一任务推送 / 轮询 / 取消 / 刷新，`schedule-job` 作为执行端，Curator + ZooKeeper 选主，只有主节点每秒触发刷新 |
| 调度服务与执行端、调用方混在一个工程 | 拆成 `schedule-service`（任务管理）、`schedule-job`（执行 + 选主）、`schedule-feign`（Feign 客户端）三个模块，Consul 注册、OpenFeign 互调 |
| 想先看充值运营 / 用户 / 商户界面，又不想起后端 | `docs/demo/` 三端静态 mock（运营后台 / 用户端 / 商户端），访问码 `itxinfei`，纯前端模拟写操作 |
| 技术栈老旧、升级包袱重 | 根 POM 继承 Spring Boot 4.0.10 + JDK 25，Spring Cloud 2025.1.5，跟随心飞统一技术基线 |

---

## 三条主线

```text
验证码主线  业务方 → POST /generate（生成 key 与验证码，写入 Redis）→ 腾讯云短信下发 → 用户回填 → POST /verify 校验

调度主线    业务方 → schedule-service /task/push 落库 → schedule-job 经 Feign 轮询 /task/poll → ZooKeeper 选主保证单实例 refresh → /task/cancel、/task/refresh

演示主线    docs/demo 运营后台 / 用户端 / 商户端 → 访问码 itxinfei → 纯前端 mock，不连 56085 / 82 / 8081
```

以上是模块职责与调用关系的梳理。调度选主、Consul 配置中心、腾讯云短信等运行时行为未在完整中间件环境验证，见文末[边界](#边界)。

---

## 关键数字

| 指标 | 结果 | 口径 |
| --- | --- | --- |
| Maven 模块 | **5 个** | 根 `pom.xml` 聚合 common / schedule-feign / schedule-job / schedule-service / server（2026-12-19 实测） |
| 可启动应用 | **3 个** | server（56085）、schedule-service（本地配置 82）、schedule-job（8081），各有启动类 |
| Java 源文件 | **53 个** | 不含 `target/`，2026-12-19 实测 |
| HTTP 端点 | **7 个** | 2 个 Controller：server 验证码 2 个、schedule-service 任务 5 个 |
| Mapper 接口 | **2 个** | 均在 schedule-service（任务表、任务日志表） |
| 在线演示端 | **3 个** | 运营后台 / 用户端 / 商户端，均为静态 mock |
| 技术基线 | **Boot 4.0.10 / JDK 25** | Spring Cloud 2025.1.5 · MyBatis-Plus 3.5.18.1，根 `pom.xml` 实测 |
| 构建验证 | **compile / package 通过** | 2026-12-19 本机 `mvn -DskipTests compile` EXIT=0；`-pl itxinfei-recharge-server -am package` 产出 44.5MB 可执行 jar |

<sub>数字来自仓库源码结构、配置文件与本机构建统计，不是性能压测数据；演示站只证明界面，不证明后端。</sub>

---

## 为什么选它

| 差异点 | 做到什么 |
| --- | --- |
| **验证码服务独立可复用** | 生成器（数字 / UUID key）、Redis 存储、短信 Handler、腾讯云短信发送分层，业务方只调 `/generate`、`/verify` 两个接口 |
| **调度三模块拆分** | service 管任务落库与接口、job 管执行与选主、feign 管远程调用，职责分开，可单独替换执行端 |
| **多实例不重复调度** | schedule-job 用 Curator `LeaderSelector` 抢 ZooKeeper 主节点，主节点每秒经 Feign 调 `refresh`，从节点只做备份 |
| **注册与配置统一** | Spring Cloud Consul 同时承担服务发现与配置中心，schedule-service / job 通过 `bootstrap.yml` 接入，OpenFeign 互调 |
| **基线新、无历史包袱** | JDK 25 + Spring Boot 4.0.10 + Spring Cloud 2025.1.5，MyBatis-Plus 3.5.18.1、springdoc 3.2.1、fastjson2 2.0.66 |
| **附带可点的三端演示** | `docs/demo/` 静态站覆盖运营后台、用户端、商户端，不起后端就能看充值与对账的界面原型 |

<details>
<summary>展开：模块职责与启动类明细</summary>

### 五个 Maven 模块

| 模块 | 职责 | 启动类 / 端口 |
| --- | --- | --- |
| `itxinfei-recharge-server` | 短信验证码服务：`/generate`、`/verify`，Redis 存储 + 腾讯云短信 | `ItxinfeiRechargeBootstrap`，56085，上下文 `/itxinfei-recharge` |
| `itxinfei-recharge-schedule-service` | 调度服务端：任务推送 / 轮询 / 取消 / 刷新，2 个 Mapper 落库 | `ScheduleApplication`，本地 `server.port=82`（以 Consul 配置为准） |
| `itxinfei-recharge-schedule-job` | 调度执行端：`@Scheduled` 刷新 + ZooKeeper 选主，`register=false` 不注册 | `JobApplication`，8081 |
| `itxinfei-recharge-schedule-feign` | 调度相关 Feign 客户端（`TaskServiceClient`） | 无启动类，被 job 依赖 |
| `itxinfei-recharge-common` | 公共实体（`Task`、`ResponseMessage`、`Constants`）、异常、缓存接口 | 无启动类 |

### 非 Maven 聚合目录

- `itxinfei-recharge-web/`：**不是前端工程**，只有 `src/main/resources/static/img/` 下的登录背景、移动端、支付配图等静态图片，无 `package.json`、无构建配置，也未被根 POM 聚合。

</details>

---

## 界面

> ⚠️ 以下为仓库自带静态演示站 `docs/demo/` 的 **mock 截图**（2026-12-15 用 Chrome 实拍），数据全为前端假数据，**不对接真实后端、非 192.168.20.88 运行环境**；充值下单、渠道、对账的后端接口在本仓并未实现，真实运行截图待服务部署后替换。用户端 H5 暂无截图。

<table>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-01.png" alt="运营后台工作台" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 工作台</b> · 经营指标与充值订单入口（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-admin-02.png" alt="运营后台充值订单" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>运营后台 · 充值订单</b> · 订单列表与状态（mock）</sub>
</td>
</tr>
<tr>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-merchant-01.png" alt="渠道对账概览" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>商户端 · 渠道对账概览</b> · 对账汇总（mock）</sub>
</td>
<td align="center" width="50%">
  <img src="docs/screenshots/demo-merchant-02.png" alt="渠道对账差异明细" width="100%" style="border:1px solid #e5e7eb;border-radius:6px;"/>
  <br/><sub><b>商户端 · 差异明细</b> · 对账差异列表（mock）</sub>
</td>
</tr>
</table>

完整可点界面见[在线演示](https://itxinfei-recharge.pages.dev/demo/)。

---

## 架构

```text
接入层   运营后台 / 用户端 H5 / 商户端（docs/demo 静态 mock，不连后端）
服务层   itxinfei-recharge-server（56085，验证码 /generate·/verify，Redis + 腾讯云短信）
调度层   schedule-service（任务 push/poll/cancel/refresh，MySQL 任务表）· schedule-job（8081，ZK 选主 worker）· schedule-feign（Feign 客户端）
治理层   Spring Cloud Consul（注册发现 + 配置中心）· OpenFeign · Curator / ZooKeeper 选主
数据层   Redis（验证码存储）· MySQL（调度任务 / 日志，需自备，仓库未附 SQL）
```

<p align="center"><img src="docs/recharge-architecture.svg" alt="心飞充值分层架构" width="92%"/></p>

<details>
<summary>展开：配置现状与架构图口径</summary>

- `itxinfei-recharge-server` 的 `application.yml` 只配置了 Redis（`localhost:6379`）、Jackson、Swagger 与腾讯云短信占位项，**没有数据源配置**，验证码走 Redis 存储。
- `schedule-service` 的 `application-dev.yml` 实际生效项只有 `server.port: 82`，数据源 / Redis / Consul / ZooKeeper 配置在文件中均被注释；运行时通过 `bootstrap.yml` 从 Consul 配置中心（`127.0.0.1:8500`，`prefix=config`，`defaultContext=schedule-sharding-month`）拉取，首次启动需在 Consul 准备对应配置或改为本地配置。
- `schedule-job` 的 `bootstrap.yml` 中 `register: false`，作为不注册的执行端 worker，端口 8081。
- 仓库自带架构图 `docs/recharge-architecture.svg` 数据层写有「MySQL（订单 / 渠道 / 对账）」，这是**演示业务概念**；后端代码中仅 schedule-service 有任务表 / 日志表两个 Mapper，没有充值订单、渠道、对账表的实现。

</details>

---

## 技术栈

| 层 | 选型 |
| --- | --- |
| 后端 | JDK 25 · Spring Boot **4.0.10** · Spring Cloud 2025.1.5（根 POM import BOM） |
| 持久 | MyBatis-Plus 3.5.18.1（spring-boot4-starter）· Druid 1.2.28 · ShardingSphere-JDBC 5.5.3（版本由根 POM 管理；实际 Mapper 仅 schedule-service 2 个） |
| 数据 | Redis（Lettuce，server 验证码存储）· MySQL（schedule 任务 / 日志表，需自备） |
| 治理 | Spring Cloud Consul（注册发现 + 配置中心）· OpenFeign · Apache Curator 5.9.0（ZooKeeper LeaderSelector 选主） |
| 短信 | 腾讯云短信 `qcloudsms` 1.0.6（server，凭据为占位值） |
| 接口文档 | springdoc-openapi 3.2.1（server，OpenAPI 3） |
| 工具 | fastjson2 2.0.66 · Lombok 1.18.48 · Log4j2 · commons-lang3 · commons-pool2 |
| 构建与 CI | Maven 多模块（根 POM 聚合 5 模块）；`.github/workflows/` 仅有官网 Pages 部署 workflow，**无后端编译 CI**，编译需本地执行 |

<sub>版本取自根 `pom.xml` 与各模块 `pom.xml` 实测（2026-12-19）；Consul、Redis、ZooKeeper 等版本由 Spring Cloud / 各自 BOM 与运行环境决定。</sub>

---

## 启动

**前置中间件**：JDK 25、Maven 3.9+；`itxinfei-recharge-server` 至少需要 Redis；`schedule-service` 需要 MySQL 与 Consul（配置中心）；`schedule-job` 需要 ZooKeeper（选主）与 Consul。腾讯云短信凭据仅在真实下发验证码时需要，可先不配置（接口仍可生成 / 校验，只是不发短信）。

**第 1 步：构建。**

```bash
git clone https://gitee.com/itxinfei/itxinfei-recharge.git
cd itxinfei-recharge
mvn -DskipTests clean install
```

根 POM 聚合 5 个 Maven 模块；2026-12-19 本机 `mvn -DskipTests compile` 通过，`-pl itxinfei-recharge-server -am package` 产出 `itxinfei-recharge-server/target/itxinfei-recharge-server.jar`（约 44.5MB，可执行 fat jar）。

**第 2 步：按依赖顺序启动。**

```bash
# 验证码服务（仅需 Redis，端口 56085，上下文 /itxinfei-recharge）
mvn -pl itxinfei-recharge-server -am spring-boot:run
# 或打包后运行：
java -jar itxinfei-recharge-server/target/itxinfei-recharge-server.jar

# 调度服务端（需 MySQL + Consul 配置中心，本地配置端口 82）
mvn -pl itxinfei-recharge-schedule-service -am spring-boot:run

# 调度执行端（需 ZooKeeper + Consul，端口 8081，不注册到 Consul）
mvn -pl itxinfei-recharge-schedule-job -am spring-boot:run
```

> `schedule-service` 与 `schedule-job` 未配置 `spring-boot-maven-plugin`，不产出可直接 `java -jar` 的 fat jar，建议用 `spring-boot:run` 或在 IDE 中运行各自启动类（`ScheduleApplication`、`JobApplication`）。

**验证码接口示例**（server 启动后）：

```bash
# 生成验证码（name 为业务标识，effectiveTime 为有效期秒数，payload 为附加数据）
curl -X POST "http://localhost:56085/itxinfei-recharge/generate?name=login&effectiveTime=300" \
  -H "Content-Type: application/json" -d '{}'

# 校验验证码
curl -X POST "http://localhost:56085/itxinfei-recharge/verify?name=login&verificationKey=<key>&verificationCode=<code>"
```

**配置替换提醒：**

- `itxinfei-recharge-server/src/main/resources/application.yml` 中 Redis 地址、腾讯云 `appId / appKey / templateId / sign` 均为开发默认或占位值，部署必须替换为真实配置。
- `schedule-service` 的数据源、Redis、Consul、ZooKeeper 配置在 `application-dev.yml` 中多为注释，实际从 Consul 配置中心 `schedule-sharding-month` 拉取；首次启动需在 Consul 准备配置，或改为本地 `application-dev.yml`。
- 开发默认口令与 `localhost / 127.0.0.1` 地址不得直接用于生产，上线前必须更换。

**只想看界面、不起后端：** 直接访问[在线演示](https://itxinfei-recharge.pages.dev/demo/)，入口访问码 `itxinfei`（Cloudflare 与 GitHub Pages 一致）；登录页账号密码已预填、仅作示意，直接点「登录」即可（静态演示不校验密码），所有写操作只在前端模拟。

> 以上启动步骤依据 `pom.xml`、`application.yml`、`bootstrap.yml` 与启动类整理；调度与短信等集成点未在完整中间件环境跑通，首次启动请以各服务日志为准。

---

## 文档与资源

| 内容 | 位置 |
| --- | --- |
| 在线演示（运营后台 / 用户端 / 商户端） | [`docs/demo/`](docs/demo/)（部署产物见官网 `/demo/`） |
| 分层架构图 | [`docs/recharge-architecture.svg`](docs/recharge-architecture.svg) |
| 官网静态产物（Astro 构建） | [`docs/index.html`](docs/index.html)（源码在 Astro 母版工程，勿手改构建产物） |
| 商业交付方案 | [`docs/paid/商业交付方案-recharge.md`](docs/paid/商业交付方案-recharge.md)　|　[Word 版](docs/paid/商业交付方案-recharge.docx) |
| 贡献指南 | [`CONTRIBUTING.md`](CONTRIBUTING.md) |
| 开源协议 | [`LICENSE`](LICENSE)（Apache-2.0） |
| 公众号二维码 | [`docs/心飞为你飞.jpg`](docs/心飞为你飞.jpg) |

---

## 上游来源与归属

本项目并非从零原创，包含源自以下公开项目的代码或设计元素（上游名称依据本地提交记录、包结构与代码特征核对）：

- **充吧**：二次开发。该部分原始著作权归原作者所有，许可以其上游发布时附带的许可证为准（原始许可尚待核实，需人工确认后方可再许可）。

本仓 LICENSE 仅覆盖我方改写与新增的部分，不构成对上游代码的再许可。如需将上游部分用于闭源商用，请自行联系原作者取得授权；来源说明另见根目录 NOTICE。

## 边界

诚实说清楚，免得你踩坑：

- **后端是「验证码服务 + 调度框架」参考实现，不是完整充值业务系统**：本仓不含充值下单、支付渠道对接、商户对账的后端代码；`docs/demo/` 三端是静态 mock，界面里的充值订单、渠道、对账数据均为前端假数据，不连 56085 / 82 / 8081，不能验证充值、支付与对账逻辑。
- **未附建库 SQL**：全仓 0 个 `.sql` 文件；schedule-service 的任务表 / 日志表（`TaskInfo`、`TaskInfoLogs` 两个 Mapper）需自行按实体与 Mapper 建表，仓库未提供 DDL 与种子数据。
- **调度运行时未完整验证**：schedule-service 的数据源 / Redis / Consul / ZooKeeper 在 `application-dev.yml` 中多为注释，运行依赖 Consul 配置中心（`schedule-sharding-month`）与 ZooKeeper 选主；Curator 选主、Consul 配置、Feign 调用未在完整中间件环境跑通；本地配置端口 82 可能被 Consul 下发配置覆盖。
- **docker 化文件未适配当前基线**：`itxinfei-recharge-server/src/main/docker/Dockerfile` 仍为 `openjdk:8-jre-alpine`，与 JDK 25 编译产物不兼容，且 `ADD` 的 jar 名（带 `1.0-SNAPSHOT`）与当前 `finalName`（`itxinfei-recharge-server.jar`）不一致；该目录本轮未验证，不建议直接 `docker compose up` 用于部署。
- **`itxinfei-recharge-web/` 不是前端工程**：仅含 `static/img/` 静态图片资源，无 `package.json` 与构建配置，未被根 POM 聚合。
- **短信凭据为占位值**：server `application.yml` 中的腾讯云 `appId / appKey / templateId / sign` 需替换为真实凭据才能下发短信；验证码默认存 Redis。
- **无压测报告与安全审计**：关键数字是源码结构与本机编译统计，不是性能或生产数据；项目用于学习与二次开发参考，接真实短信 / 支付前请自行完成容量、安全与备份评估。
- **历史命名保留**：`FeignAppliction`（应为 Application）、`itxinfei-recharge` 等命名为历史遗留，保留原状以兼容既有模块与配置，不是笔误。
- **配置默认指向开发环境**：`localhost` / `127.0.0.1` 与开发默认口令不得直接用于生产。

---

## 开源版与商业交付

> 本仓商业交付方案（模块划分、价格、工期、验收口径与常见问题）：[在线查看方案](docs/paid/商业交付方案-recharge.md)　|　[下载 Word 版](docs/paid/商业交付方案-recharge.docx)

Apache-2.0 开源，源码自由使用，这部分不收费。上面边界那节是实话：当前后端是验证码 + 调度框架，充值 / 支付 / 对账业务、可运行前端、建库 SQL 与一键部署都还缺。

要把它做成一套充值业务真能用的系统，差的正是这些：

| 项目 | 开源版（本仓库） | 商业交付 |
| --- | --- | --- |
| 业务后端 | 验证码服务 + 调度框架 | 充值下单、支付渠道对接、商户对账、订单与资金流水按你的流程实现 |
| 前端 | 三端静态 mock 演示页 | 运营后台 + 用户端 H5 + 商户端，按你的品牌出可运行界面 |
| 数据库 | 无建库 SQL | 全量 DDL、初始化数据、索引与慢查询基线 |
| 部署 | docker 目录停留在 JDK8 旧基线 | 验证码 / 调度服务 + MySQL / Redis / Consul / ZooKeeper 编排成一键部署 |
| 集成点 | 以代码与配置为准 | Consul 配置、ZooKeeper 选主、腾讯云短信、Feign 调用逐项跑通并出验证记录 |
| 业务改造 | 自己改 | 充值套餐、渠道接入、对账规则、多商户按实际业务重做 |

常见合作方式：私有化部署、按业务流程定制、按年维护。

报价按模块算，不按仓库算。咨询写明「充值 商业咨询」，说清充值场景、渠道与上线时间，我按这个出方案与报价。

## 授权与联系

本项目基于 [Apache License 2.0](LICENSE) 开源，可免费使用、修改与分发，详见 [LICENSE](LICENSE)。

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞（回复 `itxinfei-recharge` 获取演示入口与资料）

<div align="center">
  <img src="docs/心飞为你飞.jpg" alt="心飞为你飞 公众号二维码" width="160"/>
</div>

- Gitee：[gitee.com/itxinfei/itxinfei-recharge](https://gitee.com/itxinfei/itxinfei-recharge)
- GitHub：[github.com/itxinfei/itxinfei-recharge](https://github.com/itxinfei/itxinfei-recharge)

---

## FAQ

**演示里有充值订单和渠道对账，为什么后端没有这些接口？**
`docs/demo/` 是纯前端静态原型，用来展示界面与交互；本仓可运行后端当前是短信验证码服务与分布式任务调度框架，充值下单、支付渠道、商户对账属于商业交付范围，未在开源版实现。

**三个可启动应用分别是什么？**
`itxinfei-recharge-server`（验证码服务，56085）、`itxinfei-recharge-schedule-service`（调度服务端，本地配置 82）、`itxinfei-recharge-schedule-job`（调度执行端，8081）。前两者有 `spring-boot-maven-plugin` 之外的启动方式差异，详见「启动」。

**调度多实例怎么避免重复执行？**
schedule-job 启动时用 Curator `LeaderSelector` 争抢 ZooKeeper 主节点，只有主节点的 `@Scheduled` 任务每秒经 Feign 调用 schedule-service 的 `refresh`，从节点只做备份，不重复触发。

**演示环境怎么进？**
入口 `https://itxinfei-recharge.pages.dev/demo/`（Cloudflare 与 GitHub Pages 同一访问码 `itxinfei`）；登录页账号密码已预填、仅作示意，直接点「登录」即可，全部数据是 mock，不连后端。GitHub Pages 为备用镜像。

---

## 参与贡献

Issue 与 PR 都欢迎，方向先在 Issue 里聊清楚再动手。主分支统一为 `master`（不使用 `main`）；提交信息遵循 Conventional Commits（`type(scope): 中文简述`）；PR 前在仓库根目录执行 `mvn -DskipTests clean package`。详见 [`CONTRIBUTING.md`](CONTRIBUTING.md)。

---

<p align="center"><sub>心飞充值 · JDK 25 · Spring Boot 4.0.10 · Spring Cloud 2025.1.5 · Apache-2.0</sub></p>
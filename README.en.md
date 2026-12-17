<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI RECHARGE · phone top-up platform" width="100%"/></p>

<h1 align="center">ITXINFEI Recharge</h1>

<p align="center">
  <b>A phone-bill recharge backend scaffold: admin console, user app and merchant portal as three clients, with order placement, carrier integration, scheduled reconciliation and merchant settlement split into modules</b><br/>
  6 engineering modules (5 Maven modules + 1 web front end) on Spring Boot 4.0.10 + Spring Cloud 2025.1.5, Consul discovery + OpenFeign
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-recharge/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-recharge/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-recharge/demo/app/"><b>📱 User App Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-recharge/demo/merchant/"><b>💼 Merchant Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-recharge.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/app/"><b>📱 User App Demo</b></a> ·
  <a href="https://itxinfei-recharge.pages.dev/demo/merchant/"><b>💼 Merchant Demo</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-recharge" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-recharge" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-recharge/releases">Releases</a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>Demo sites use static mock data and do not connect to a real backend. Entry access code is <code>itxinfei</code> (same on Cloudflare and GitHub Pages); the demo account <code>admin / 123456</code> is prefilled on every client login page — just click Sign in. Deploy the full backend locally following Quick start. GitHub Pages is the backup mirror.</sub></p>

---

## What is it

A phone-bill recharge backend scaffold that links recharge order placement, carrier channel integration, scheduled jobs and a front-end page into one chain. It is a learning / secondary-development starting point: the recharge server, the schedule service and the web front end are split into independent modules, with Feign calls decoupling the schedule side.

## Pain points → solutions

| Concern | How this project solves it |
| --- | --- |
| Recharge ordering is coupled with carrier integration | The server and the recharge-integration side are split into modules, decoupled by Feign calls |
| Scheduled reconciliation and order repair are done manually | An independent schedule service plus a task executor handle unified scheduling |
| Service discovery and configuration are scattered | Spring Cloud Consul provides unified service discovery |
| The front-end page is mixed into the backend project | `itxinfei-recharge-web` is an independent front-end page project |

## Module layout

The root Maven reactor aggregates **5 Maven modules**, plus the `itxinfei-recharge-web` front-end project (6 engineering modules in total):

| Module | Description |
| --- | --- |
| `itxinfei-recharge-server` | Recharge server: verification code and main recharge order flow; port `56085`, context path `/itxinfei-recharge` |
| `itxinfei-recharge-schedule-service` | Scheduled-job service |
| `itxinfei-recharge-schedule-job` | Scheduled-task executor |
| `itxinfei-recharge-schedule-feign` | Feign clients for the schedule modules |
| `itxinfei-recharge-web` | Web front-end page |
| `itxinfei-recharge-common` | Shared module: cache service, constants, unified response and exception classes |

## Tech stack

The root POM pins **Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5** (no Spring Cloud Alibaba BOM in this repository).

| Category | Choice |
| --- | --- |
| Runtime | JDK 25 |
| Framework | Spring Boot 4.0.10 |
| Service discovery | Spring Cloud 2025.1.5 + Consul (`spring-cloud-starter-consul-discovery`) |
| Remote calls | OpenFeign + Spring Cloud LoadBalancer |
| Persistence | MyBatis-Plus 3.5.18.1 + MySQL + Druid |
| Cache | Redis (spring-boot-starter-data-redis) |
| Monitoring | Spring Boot Actuator |
| API docs | springdoc-openapi 3.2.1 |
| SMS | Tencent Cloud SMS (`qcloudsms`) |
| Build | Maven (root aggregator POM, one reactor) |

> Versions are taken from the repository `pom.xml` files; the deployment manual `D:\MyCode\部署手册-中间件与数据.md` §2 is the single source of truth for middleware versions.

## Key numbers

Structure statistics measured from the repository (excluding `target/archive/node_modules`), not benchmark data:

- **6 engineering modules**: 5 Maven modules in the root reactor + 1 web front-end project
- **53 Java files**, **3 controllers**, **2 mappers**, **4 `@SpringBootApplication` entry classes**
- **3 static demo clients** under `docs/demo` (admin / user app / merchant)
- **0 SQL scripts** and **0 test files** in the repository; no frontend source tree beyond the static web project
- Recharge server port **56085**, context path `/itxinfei-recharge`
- Baseline: **JDK 25 / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / MyBatis-Plus 3.5.18.1**, Apache-2.0

## Quick start

```bash
# 1. Build from the repo root (the root POM is the aggregator; all modules compile in one reactor)
mvn -DskipTests compile

# 2. Package only the server jar (-am also builds common and other dependency modules)
mvn -pl itxinfei-recharge-server -am -DskipTests package
java -jar itxinfei-recharge-server/target/itxinfei-recharge-server-1.0-SNAPSHOT.jar

# 3. Required dependencies: MySQL, Redis, Consul (addresses in each module's application-dev.yml)
#    Verified 2026-12-15: JDK 25 + Maven 3.9.16, mvn -DskipTests compile BUILD SUCCESS across the reactor
```

Containerized:

```bash
cd itxinfei-recharge-server/src/main/docker
docker compose up -d --build
```

## Screenshots

> Real screenshots of the bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15, unretouched.

<div align="center">
<img src="docs/screenshots/demo-admin-01.png" alt="Admin console · Dashboard" width="100%">
</div>

<p align="center"><sub>Admin console · Dashboard</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-02.png" alt="Admin console · Recharge orders" width="100%">
</div>

<p align="center"><sub>Admin console · Recharge orders</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-01.png" alt="Merchant reconciliation · Overview" width="100%">
</div>

<p align="center"><sub>Merchant reconciliation · Overview</sub></p>

<div align="center">
<img src="docs/screenshots/demo-merchant-02.png" alt="Merchant reconciliation · Difference details" width="100%">
</div>

<p align="center"><sub>Merchant reconciliation · Difference details</sub></p>

## Limits

- No production load test or security audit; for learning and secondary development. Complete payment-channel validation before production use.
- Part of the legacy-codename unification; the package root is normalized to `com.itxinfei.recharge`.
- The stack is upgraded to **Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5**, aligned with the whole-repository baseline; the website and demo describe the new version.
- The three schedule modules inherit from the root POM `itxinfei-recharge-parent` (committed as the root `pom.xml`); run `mvn -DskipTests compile` at the repo root to build all 5 Maven modules.

## License

Apache-2.0, see [LICENSE](LICENSE).

## Contact

Technical questions, bug reports, cooperation and commercial licensing:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞 (`itxinfei88888888`) · scan to follow
  <img src="docs/心飞为你飞.jpg" alt="ITXINFEI WeChat official account QR code" width="160">
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)

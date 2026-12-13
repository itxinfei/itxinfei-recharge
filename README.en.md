# Xinfei Recharge (itxinfei-recharge)

> Website: <https://itxinfei-recharge.pages.dev/> | Repository: <https://github.com/itxinfei/itxinfei-recharge>

[中文](README.md) · English

A phone-bill recharge system from the Xinfei (心飞) series, covering the recharge server, carrier top-up integration, scheduled jobs and a web front end. The project codename is `recharge`; the default branch is `master`.

> **Status: legacy / archived stack.** This repository still runs on Spring Boot 2.1.3.RELEASE + JDK 8 and is kept for reference and the rename/cleanup work. It will be migrated to the current baseline (Spring Boot 4.0.10 / JDK 25) in a later batch. The parent POM `itxinfei-recharge-parent` is not yet committed, so the schedule modules need it before a full build (see Quick start).

## Online archive page

A static archive description page (no live backend) is published at:

- <https://itxinfei.github.io/hub/archive/itxinfei-recharge/>

## Tech stack

| Category | Choice |
| --- | --- |
| Runtime | JDK 8 |
| Framework | Spring Boot 2.1.3.RELEASE |
| Service discovery | Spring Cloud Consul (`spring-cloud-starter-consul-discovery`) |
| Remote calls | OpenFeign |
| Persistence | MyBatis-Plus 3.1.2 + MySQL |
| Cache | Redis |
| Build | Maven (each module has its own `pom.xml`) |

The versions above are taken from the `pom.xml` files in this repository.

## Modules

| Module | Description |
| --- | --- |
| `itxinfei-recharge-server` | Recharge server: verification code and main recharge order flow; port `56085`, context path `/itxinfei-recharge` |
| `itxinfei-recharge-common` | Shared constants, response wrapper, cache service, task and exception classes |
| `itxinfei-recharge-schedule-service` | Scheduled-job service |
| `itxinfei-recharge-schedule-job` | Scheduled-task executor |
| `itxinfei-recharge-schedule-feign` | Feign clients for the schedule modules |
| `itxinfei-recharge-web` | Web front end |

## Quick start

```bash
# 1. Server
cd itxinfei-recharge-server
mvn clean package -DskipTests
java -jar target/itxinfei-recharge-server-1.0-SNAPSHOT.jar

# 2. Required dependencies: MySQL, Redis, Consul (addresses in each module's application-dev.yml)
```

Containerized:

```bash
cd itxinfei-recharge-server/src/main/docker
docker compose up -d --build
```

> The three schedule modules inherit from `itxinfei-recharge-parent`. That parent POM is not in the repository yet; add it before building those modules.

## Project status

- Part of the legacy-codename unification; the package root is normalized to `com.itxinfei.recharge`.
- The stack remains on Spring Boot 2.1.3 + JDK 8 and will be upgraded to the unified baseline in a later batch.
- The three schedule modules inherit from `itxinfei-recharge-parent`, which is not yet committed; it must be supplied before building.

## License

Licensed under the Apache License 2.0 — see [LICENSE](LICENSE).

## Contact

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- GitHub: [github.com/itxinfei](https://github.com/itxinfei)
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei)
- WeChat official account: 心飞为你飞 (`itxinfei88888888`) · scan to follow

<img src="docs/心飞为你飞.jpg" alt="Xinfei WeChat official account QR code" width="160">

# Changelog

本文件记录 `itxinfei-recharge` 的显著变更，格式参考 [Keep a Changelog](https://keepachangelog.com/)，版本号遵循语义化版本。

## [Unreleased]

当前处于旧代号统一更名与编译修复阶段，尚未发布正式版本；以下为近期提交摘要（完整历史见 `git log`）。

### Changed

- 包根由 `cn.itcast` 迁移为 `com.itxinfei.recharge`，模块目录与引用统一为 `itxinfei-*` 命名（2026-12-10）。
- 清理旧机构品牌词与残留旧代号，统一为「心飞」品牌（2026-12-11）。
- 清理注释署名与残留旧代号（2026-12-11）。
- 补建 `itxinfei-recharge-common` 公共模块并修通全仓编译：`CacheService` / `CacheServiceImpl`、`Task`、`Constants`、`ResponseMessage` 与两个异常类；三个 schedule 模块补 lombok 1.18.30，service 补 spring-boot-starter-web（2026-12-11）。
- 补父 POM、启动类文件名归位，lombok 升级至 1.18.30 恢复可编译（2026-12-11）。
- 归档页补 canonical / OG 标签，仓库名与目录清单同步（2026-12-11）。

### Notes

- 三个调度模块继承的 `itxinfei-recharge-parent` 父 POM 尚未入库，完整构建前需先补齐。
- 技术栈仍为 Spring Boot 2.1.3 + JDK 8，升级到统一基线另行立项。

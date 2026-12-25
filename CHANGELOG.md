# Changelog

本文件记录 `itxinfei-recharge` 的显著变更，格式参考 [Keep a Changelog](https://keepachangelog.com/)，版本号遵循语义化版本。

## [0.1.1] - 2026-12-25

### 修复

- fix: Dockerfile 基础镜像由 openjdk:8-jre-alpine 换成 eclipse-temurin:25-jre，与 pom JDK25 对齐
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- docs: 官网与演示链接切换到 Cloudflare Pages
- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- chore: 去除整仓 -SNAPSHOT，版本转正式（规范禁止 SNAPSHOT）
- chore: 移除空转的 ShardingSphere 依赖与按月分片算法类
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore: .gitignore 补充 .env 本地配置忽略规则
- docs: 补 .github issue/PR 模板（+bug/feat/pr）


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

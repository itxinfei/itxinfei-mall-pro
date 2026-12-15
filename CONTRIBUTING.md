# 参与贡献

欢迎为 itxinfei-mall-pro 提 Issue 和 Pull Request。

## 提交 Issue

- 说明问题场景、复现步骤、期望行为与实际行为。
- 缺陷请附环境信息（JDK、Spring Boot 版本、中间件版本）。
- 功能建议请说明要解决的具体问题，不要只写「优化一下」。

## 提交 Pull Request

1. Fork 仓库，从 `master` 切出功能分支，如 `feat/order-timeout`。
2. 代码风格与现有模块保持一致，公共组件优先放 `common` 模块。
3. 提交信息用中文，格式 `type: 简述`（type 取 feat / fix / refactor / docs / chore）。
4. 涉及数据库变更的，附对应的 `sql/` 迁移脚本。
5. PR 描述写清改了哪些模块、为什么改、怎么验证。

## 本地验证

```bash
mvn clean install
```

按 README「部署与依赖」起好 Nacos / Redis / RocketMQ 后，验证改动的链路能跑通再提交 PR。

## 约定

- 不提交包含真实账号、密钥、内网地址的配置。
- 版本变更以部署手册基线为准，不在 PR 里自行升降中间件版本。

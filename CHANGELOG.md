# 更新日志

本文件记录本仓库的版本变更。

## v0.1.1（2026-12-25）

### 修复

- fix: gateway JwtUtils 适配 jjwt 0.13 API（verifyWith + parseSignedClaims），恢复编译
- fix: 依赖对齐hutool5.8.48/gson2.14.0/fileupload1.6.0/jjwt0.13.0
- fix(docs): 官网内容对齐真实仓库（21 模块）
- fix: 根 pom fastjson 兼容包对齐规范定版 2.0.66
- fix: admin-legacy qiniu 区间版本锁定为 7.19.0
- fix(analytics): 修复 GitHub Pages 云统计信标未加载

### 文档与维护

- chore: 补齐开源协作基建（CODEOWNERS / dependabot / 行为准则）
- docs(security): 新增安全策略，漏洞上报走邮箱而非 issue
- docs(readme): 开头点明克隆后跑不起来是正常的，避免重复提问
- chore: 删除聚合根错放的 4 个测试残留（引用已删类、所在目录从不构建）
- build: 加 .mvn/jvm.config 抑制 lombok 在 JDK25 的 Unsafe 弃用告警
- style: 修正 mall-pro 字体栈换行重复的 sans-serif
- style: 清理 all.css 中重复的 Noto Sans SC 字体声明
- style: 字体栈统一 Noto Sans SC 优先，清理商业字体声明
- style: 全站字体改用免费可商用的思源黑体（Noto Sans SC），清除商业字体声明
- refactor: commons-lang 迁移 lang3 + jjwt0.13 解析API适配
- chore: 同步 lockfile（依赖去 ^/~ 钉版后）
- chore: 前端依赖去 ^/~，钉精确版本
- chore: 补 .nvmrc，固定 Node 24.16.0
- chore: 清理废弃测试类，对齐 generator 模块 pom 与配置
- chore(security): SCA 依赖版本对齐（httpcore5 5.4.3 / httpclient5 5.6.3 / commons-compress 1.28.0 / poi 6.0.0 / minio 8.6.0 / guava 33.7.2-jre / commons-io 2.22.0 / commons-beanutils 1.11.0 / commons-collections 3.2.2 / httpclient 4.5.14）+ 明文凭据改环境变量注入
- chore: .gitignore 补充 .env 本地配置忽略规则
- docs: 补 .github issue/PR 模板（+bug/feat/pr）

### 其它

- security: RSA 密钥改为 GMALL_RSA_KEY_DIR 外部目录自动生成/挂载，RsaUtils 写文件前建父目录


## v0.1.0（2026-12-20）

首个开源快照，此前开发过程未打 tag。

### 近期提交
- docs: 按九段模板统一 README 结构并核对技术栈与合规边界 - refactor: legacy 模块源码目录由 io/renren 归位到 com/itxinfei/mallpro - fix(itxinfei-mall-pro): 第三方 @author 统一为 itxinfei - chore(itxinfei-mall-pro): 移除未被引用的 renren-fast/renren-generator 旧脚手架 - ci(analytics): 新增 Cloudflare Pages 自动部署 workflow（docs 变更触发，dedupe 省额度） - refactor(itxinfei-mall-pro): 去第三方血统并品牌化为 itxinfei（代码标识/署名/资产） - feat(analytics): 官网接入 Cloudflare Web Analytics 双轨埋点 - chore(mall-pro): 删除含语法错误与本机绝对路径的遗留测试类 - docs: 价目表补充声明——模板参考价，非最终报价（2026-12-18） - docs: 商业交付方案价格整体上浮 30%，年维护最低 1.5 万（2026-12-18）

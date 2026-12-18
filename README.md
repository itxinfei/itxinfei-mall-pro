<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI MALL PRO" width="100%"/></p>

<h1 align="center">心飞商城 · 微服务电商平台</h1>

<p align="center">
  <b>商品 · 订单 · 支付 · 仓储 · 营销 · 会员 · 数据报表全链路</b><br/>
  21 个 Maven 模块、934 个 Java 文件、110 个前端页面、3 个演示端；Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/"><b>🌐 官网首页</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/merchant/"><b>🏪 商家后台演示</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-mall-pro.pages.dev/"><b>🌐 官网首页</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/admin/"><b>🖥 运营后台演示</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/app/"><b>📱 用户端演示</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/merchant/"><b>🏪 商家后台演示</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-mall-pro" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro/releases">Releases</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-mall-pro/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro/members"><img src="https://gitee.com/itxinfei/itxinfei-mall-pro/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img alt="JDK" src="https://img.shields.io/badge/JDK-25-brightgreen">
  <img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-4.0.10-blueviolet">
  <img alt="Spring Cloud" src="https://img.shields.io/badge/Spring%20Cloud-2025.1.5-orange">
  <img alt="Spring Cloud Alibaba" src="https://img.shields.io/badge/Spring%20Cloud%20Alibaba-2025.1.0.0-red">
  <img alt="MyBatis-Plus" src="https://img.shields.io/badge/MyBatis%20Plus-3.5.18.1-green">
  <img alt="License" src="https://img.shields.io/badge/license-Apache--2.0-blue">
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>演示站为静态 mock 数据，不连接真实后端、支付与中间件；访问码 <code>itxinfei</code>（Cloudflare 与 GitHub Pages 一致），运营后台 / 用户端 / 商家后台均为 <code>admin / demo123456</code>，已预填，点登录即可进入。完整后端部署见「部署与依赖」。GitHub Pages 为备用镜像。</sub></p>

---

## 📌 项目简介  
**itxinfei Mall** 是一个面向中小型企业的开源电商平台，支持从商品上架、订单处理到支付结算的全流程管理。  
系统设计目标：  
- **高可用性**：基于微服务架构支持水平扩展  
- **业务灵活**：模块化设计适配多种电商模式（B2C/B2B/团购）  
- **性能优化**：Redis缓存、异步消息队列、分布式事务保障  

### 🎯 核心价值  
- **开箱即用**：提供完整电商功能模块，降低二次开发成本  
- **技术前沿**：采用Spring Cloud Alibaba、RocketMQ、Seata等主流技术栈  
- **数据驱动**：集成ECharts可视化报表，支持实时销售分析  

### 🎯 痛点与解法  

| 你关心的 | 这套怎么解 |
|---|---|
| 单体电商撑不住并发、难水平扩展 | 微服务架构 + Gateway + Sentinel，按服务水平扩展 |
| 商品、订单、支付各写一套，模式切换成本高 | 模块化设计适配 B2C / B2B / 团购多种电商模式 |
| 下单扣库存与支付状态不一致 | RocketMQ 异步消息 + Seata 分布式事务保障一致性 |
| 大促查询慢、数据库压力大 | Redis 缓存 + ClickHouse 分析，读写分离 |
| 看不到实时经营数据 | ECharts 可视化报表，Prometheus + Grafana 监控 |

---

## 🧩 用户端口

> 以下为课件规划的三类端口；当前仓库实际随附并可运行的前端为 `itxinfei-mall-pro-admin-vue-app`（Vue 3.5 + Element Plus + Vite，运营/商家后台同一工程的不同演示入口）。用户端 App（Weex）与商家入驻端（React）为课件规划，未在本仓提供对应工程。

| 端口类型       | 功能描述                                                                 | 技术实现                  |
|----------------|--------------------------------------------------------------------------|---------------------------|
| **后台管理端** | 商品管理、订单审核、库存监控、促销配置                                    | Vue 3 + Element Plus（已随仓） |
| **用户端 App**  | 商品浏览、下单支付、订单追踪、售后申请                                      | 课件规划：Weex + WebSocket（未随仓） |
| **商家入驻端** | 店铺管理、商品发布、财务结算                                                | 课件规划：React + Ant Design（未随仓） |

---

## 📐 项目架构  
### 系统架构全景

> 课件中的 `docs/mall-pro-architecture.svg` 架构图未随仓提供，以下按根 POM 实际模块与课件描述整理。

**核心设计原则**：
- **微服务化**：基于 Spring Cloud Alibaba 按业务域拆分（根 POM 现含 21 个 Maven 模块）
- **数据分层**：OLTP（MySQL）为主，课件规划 OLAP（ClickHouse）分析
- **多级缓存**：Redis 热点缓存 + 本地缓存（具体以各服务实现为准）

### 微服务架构详解

**实际模块（根 POM `<module>`，共 21 个）**：`itxinfei-mall-pro-admin`（运营后台聚合）、`-gateway`（网关）、`-auth`（鉴权）、`-product`/`-pms`（商品）、`-order`/`-oms`（订单）、`-pay`（支付）、`-ware`/`-wms`（仓储）、`-member`/`-ums`（会员/用户）、`-coupon`/`-sms`（营销/短信）、`-cart`（购物车）、`-search`/`-index`/`-item`（搜索/首页/商品项）、`-core`/`-common`/`-third-party`（核心/公共/第三方）。

**课件规划的 8 大业务域（与上述模块对应，名称为教学口径）**：
1. **itxinfei-mall-pro-auth**：统一鉴权中心（JWT + OAuth2）
2. **itxinfei-mall-pro-gateway**：API 网关（路由/限流/熔断）
3. **itxinfei-mall-pro-product**：商品服务（Elasticsearch 全文检索）
4. **itxinfei-mall-pro-order**：订单服务（Seata 分布式事务）
5. **itxinfei-mall-pro-payment**：支付服务（支付宝沙箱/微信支付 SDK）
6. **itxinfei-mall-pro-wms**：仓储服务（库存扣减/锁定）
7. **itxinfei-mall-pro-report**：数据报表（ECharts 可视化）
8. **itxinfei-mall-pro-config**：配置中心（Nacos 动态配置）

---

## 🧱 技术架构体系  

### 核心技术栈

> 版本以根 `pom.xml` 实测为准（Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0 / MyBatis-Plus 3.5.18.1）；下表中未在根 POM 锁定的中间件（RocketMQ/Kafka/ClickHouse/Seata/Prometheus 等）为课件规划或各模块可选集成，实际依赖以各模块 `pom.xml` 为准。

| 层级         | 技术选型                                                                 |
|--------------|--------------------------------------------------------------------------|
| **前端**     | Vue 3.5 + Element Plus + Vite（`itxinfei-mall-pro-admin-vue-app`，已随仓）；React/Weex 为课件规划 |
| **网关层**   | Spring Cloud Gateway + Sentinel（以实际模块依赖为准）                    |
| **服务层**   | Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + MyBatis-Plus 3.5.18.1 |
| **消息队列** | 课件规划 RocketMQ / Kafka（具体版本以模块依赖为准）                       |
| **数据层**   | MySQL 8.0 + Redis（课件规划 ClickHouse 分析库）                           |
| **中间件**   | Nacos（注册/配置）；Seata / XXL-JOB 等为课件规划                           |
| **监控**     | 课件规划 Prometheus + Grafana + SkyWalking                               |

## 关键数字

以下来自仓库源码、SQL 脚本与根 POM，是工程结构与版本统计，不是性能压测数据：

- **21 个 Maven 模块、934 个 Java 文件、110 个 Vue 页面**（`itxinfei-mall-pro-admin-vue-app`，Vue 3.5 + Element Plus 2.14 + Vite 8）
- **10 个 SQL 脚本**：`sql/itxinfei_*.sql` 六库（admin/oms/pms/sms/ums/wms）+ `itxinfei-mall-pro-admin-legacy/db/` 四方言脚本（mysql/oracle/postgresql/sqlserver，同一套权限表的多方言版本）
- **3 个演示端**：运营后台 / 用户端 / 商家后台（`admin / demo123456`，静态 mock）
- 技术基线 **JDK 25 / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0 / MyBatis-Plus 3.5.18.1**
- **4 条核心业务流程**：商品上架、下单、支付回调、售后退款（课件流程，真实链路需接入中间件与支付渠道后验证）

---

## 📊 整体业务流程  

**核心流程解析**：  
1. **商品上架**：商家上传商品 → Elasticsearch同步索引  
2. **下单流程**：库存预扣 → 订单生成 → 异步消息通知支付  
3. **支付回调**：支付宝/微信回调 → RocketMQ异步处理订单状态  
4. **售后流程**：用户申请退款 → 审核通过后触发Seata分布式事务回滚  

---

## 📁 模块功能详解  
### 核心业务模块  
#### 1. **商品服务（itxinfei-mall-pro-product）**  
- 支持SKU多规格管理（颜色/尺寸/库存）  
- Elasticsearch实现商品搜索（分词/聚合查询）  
- 文件上传整合MinIO（支持图片/视频存储）  

#### 2. **订单服务（itxinfei-mall-pro-order）**  
- Seata保障下单、扣库存、支付的事务一致性  
- 订单分表策略（按用户ID哈希分片）  
- 订单超时自动关闭（RabbitMQ延迟队列）  

#### 3. **支付服务（itxinfei-mall-pro-payment）**  
- 支付宝沙箱/微信支付SDK集成  
- 支付记录持久化（MySQL + Redis双写）  
- 支付对账系统（定时任务校验差异订单）  

#### 4. **仓储服务（itxinfei-mall-pro-wms）**  
- 库存扣减策略（乐观锁防超卖）  
- 库存预警机制（阈值提醒）  
- 仓库分仓管理（支持多地库存同步）  

---

## 💾 数据库设计

> 下表的「数据量级」与分表方案是课件容量目标，非本仓实测数据；仓库实际随附脚本为 `sql/itxinfei_*.sql`（itxinfei_admin/oms/pms/sms/ums/wms 六库）与 `itxinfei-mall-pro-admin-legacy/db/` 四方言脚本，建库时以这些脚本为准。

| 数据库名（课件规划） | 目标量级     | 核心表设计                                                                 |
|-------------------|--------------|----------------------------------------------------------------------------|
| `itxinfei_product`   | 500 万+（目标） | 商品表（字段含 SPU/SKU 结构、分类、属性）                                     |
| `itxinfei_order`     | 1 亿+（目标）   | 订单主表 + 子表（课件规划按月份拆分 / ShardingSphere，未在根 POM 锁定）        |
| `itxinfei_payment`   | 实时写入     | 支付记录表（支付宝/微信交易号索引）                                         |
| `clickhouse_log`  | 10 亿+（目标）  | 用户行为日志（埋点数据实时分析，ClickHouse 为课件规划）                        |

---

## 🧰 部署与依赖

### 快速部署指南

> 以下为课件式启动顺序；仓库实际 SQL 脚本在 `sql/itxinfei_*.sql` 与 `itxinfei-mall-pro-admin-legacy/db/`，各服务 jar 名以对应模块 `target/` 下产物为准（如 `itxinfei-mall-pro-gateway/target/itxinfei-mall-pro-gateway-*.jar`）。中间件（Nacos/MySQL/Redis/RocketMQ 等）需按各模块配置自行准备。

```bash
# 1. 准备并启动依赖中间件（按本机环境，示例）
#    Nacos / MySQL 8 / Redis / RocketMQ 等

# 2. 初始化数据库（按实际脚本逐个导入，库名与数据源配置一致）
mysql -u root -p < sql/itxinfei_admin.sql
mysql -u root -p < sql/itxinfei_pms.sql
mysql -u root -p < sql/itxinfei_oms.sql
# ...其余 itxinfei_sms / itxinfei_ums / itxinfei_wms，以及 itxinfei-mall-pro-admin-legacy/db/mysql.sql（如使用 itxinfei 权限库）

# 3. 构建并启动微服务
mvn clean package -DskipTests
java -jar itxinfei-mall-pro-gateway/target/itxinfei-mall-pro-gateway-*.jar
```

前端管理端：

```bash
cd itxinfei-mall-pro-admin-vue-app
npm install
npm run dev
```

### 自定义 Maven 依赖

> 课件示例坐标 `com.itxinfei:itxinfei-es-sdk`、`com.itxinfei:itxinfei-payment-utils` 并非本仓真实构件，仅用于说明如何引入自研 SDK；实际模块坐标以各 `pom.xml` 的 `groupId/artifactId` 为准。

```xml
<!-- 示例：引入自研商品搜索 SDK（坐标需替换为真实构件） -->
<dependency>
  <groupId>com.example</groupId>
  <artifactId>your-es-sdk</artifactId>
  <version>1.0.0</version>
</dependency>
```

---

## 📦 关联仓库协同  
1. **itxinfei Mall-通用权限**  
   - 提供RBAC权限模型实现  
   - 支持商家角色权限隔离  

2. **itxinfei Mall-数据分析平台**  
   - 基于Flink实时计算用户行为  
   - ClickHouse支撑大屏可视化  


---

## 界面截图

> 以下为仓库自带在线演示站（`docs/demo/`，静态演示数据，不对接真实后端）的真实运行截图，2026-12-15 用 Chrome 实拍，未做修饰。

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="运营后台 · 工作台" width="100%">
</div>

<p align="center"><sub>运营后台 · 工作台</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="运营后台 · 1024 窄屏适配" width="100%">
</div>

<p align="center"><sub>运营后台 · 1024 窄屏适配</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="运营后台 · 登录页" width="100%">
</div>

<p align="center"><sub>运营后台 · 登录页</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="演示入口页" width="100%">
</div>

<p align="center"><sub>演示入口页</sub></p>

## 📝 注意事项

1. **部署依赖**：
   - 需安装 JDK 25、Maven 3.9+、Node.js 24.16.0（前端）；Docker 可选
   - 中间件依赖以各模块配置为准：Nacos、MySQL 8、Redis，以及课件规划的 RocketMQ 等

2. **数据初始化**：
   ```bash
   # 按实际脚本逐个导入（不存在 sql/init_base.sql，以下为真实脚本目录）
   mysql -u root -p < sql/itxinfei_admin.sql
   # 其余 itxinfei_pms / itxinfei_oms / itxinfei_sms / itxinfei_ums / itxinfei_wms
   ```

3. **日志排查**：
   - 日志输出以各服务 `logback`/`application.yml` 配置为准（课件示例路径 `logs/itxinfei-mall-pro/*.log` 非固定）
   - 若启用 Actuator，可通过 `/actuator/prometheus` 暴露指标（需引入对应依赖）

---

## 边界

- 这是电商平台学习 / 二次开发工程，随附 `docs/demo/` 三端静态演示（mock 数据，不对接真实后端）；未做生产级压测与安全审计。
- 部署依赖 JDK 25、Maven 3.9+、Node 24.16.0 及 Nacos / MySQL / Redis 等中间件，数据需按 `sql/` 脚本初始化。
- 课件中的 Weex/React 端、ClickHouse 分表、ShardingSphere、Seata 分布式事务、支付回调等为规划或可选集成，接入真实支付渠道与中间件前请自行完整验证。

## License

本项目基于 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0) 开源，详见根目录 [LICENSE](LICENSE)。

## 联系

课程整理与练习代码，仅作参考；有疑问可以直接找我：

- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ：747011882 · QQ 群：[661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- 微信公众号：心飞为你飞 · 扫码关注
  <img src="wechat-qr.jpg" alt="心飞为你飞 公众号二维码" width="160">
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)

## 商业交付方案

本仓源码以 Apache-2.0 协议开源，可自由修改与商用，不收授权费。若需要在此基础上部署上线、按你的业务改造，或由我方承担交付，请先看方案：

- [在线查看方案](docs/paid/商业交付方案-mall-pro.md)　|　[下载 Word 版](docs/paid/商业交付方案-mall-pro.docx)
- 咨询与报价：itxinfei@gmail.com

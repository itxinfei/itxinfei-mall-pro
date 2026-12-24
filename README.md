<p align="center"><img src="docs/brand/banner.png" alt="心飞商城 · ITXINFEI MALL PRO" width="100%"/></p>

<h1 align="center">心飞商城 · itxinfei-mall-pro</h1>

<p align="center">
  <b>微服务电商平台：商品 · 订单 · 支付 · 仓储 · 营销 · 会员全链路</b><br/>
  Spring Boot 4.0.10 · JDK 25 · Spring Cloud 2025.1.5 · Spring Cloud Alibaba 2025.1.0.0 · Vue 3 + Element Plus · Apache-2.0
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/app/"><b>📱 商城 App</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/merchant/"><b>🏪 商家端</b></a>
</p>

<p align="center">
  <b>Cloudflare Pages</b>　
  <a href="https://itxinfei-mall-pro.pages.dev/"><b>🌐 官网</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/admin/"><b>🖥️ 运营后台</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/app/"><b>📱 商城 App</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/merchant/"><b>🏪 商家端</b></a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro" target="_blank">Gitee</a> ·
  <a href="https://github.com/itxinfei/itxinfei-mall-pro" target="_blank">GitHub</a> ·
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro/releases">版本发布</a>
</p>

<p align="center">
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro/stargazers"><img src="https://gitee.com/itxinfei/itxinfei-mall-pro/badge/star.svg?theme=gvp" alt="star"></a>
  <a href="https://gitee.com/itxinfei/itxinfei-mall-pro/members"><img src="https://gitee.com/itxinfei/itxinfei-mall-pro/badge/fork.svg?theme=gvp" alt="fork"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Spring%20Boot-4.0.10-6DB33F.svg?logo=springboot&logoColor=white" alt="Spring Boot 4.0.10"/>
  <img src="https://img.shields.io/badge/JDK-25-orange.svg?logo=openjdk&logoColor=white" alt="JDK 25"/>
  <img src="https://img.shields.io/badge/Spring%20Cloud-2025.1.5-6DB33F.svg" alt="Spring Cloud 2025.1.5"/>
  <img src="https://img.shields.io/badge/Vue-3.5.46-42B883.svg?logo=vuedotjs&logoColor=white" alt="Vue 3.5.46"/>
  <img src="https://img.shields.io/badge/license-Apache--2.0-blue.svg" alt="License Apache-2.0"/>
</p>

<p align="center"><b>简体中文</b> · <a href="README.en.md">English</a></p>

<p align="center"><sub>在线演示为静态页面 mock，仅展示界面与交互，不连接真实微服务、不产生真实订单与支付；完整功能请按「快速启动」本地运行。演示入口访问码 <code>itxinfei</code>，运营后台 / 商城 App / 商家端演示账号为 <code>admin / demo123456</code>（静态 mock 内置，以各端登录页提示为准）。GitHub Pages 为备用镜像。</sub></p>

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

心飞商城（itxinfei-mall-pro）是一个**微服务架构的电商全链路教学与交付骨架**，覆盖商品、搜索、购物车、订单、支付、营销、会员、仓储与商家后台等核心域。后端按领域拆分为 21 个 Maven 模块、20 余个可启动服务，前端为 Vue 3 + Element Plus 运营后台，并配套运营后台、商城 App、商家端三端静态演示。

| 维度 | 说明 |
| --- | --- |
| 定位 | 微服务电商平台骨架（商品 / 交易 / 履约 / 营销 / 会员 / 后台），适合学习、二次开发与定制交付 |
| 后端 | Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0，Nacos 注册配置、OpenFeign、Seata、RabbitMQ、Redis、Elasticsearch |
| 前端 | `itxinfei-mall-pro-admin-vue-app`（包名 `itxinfei-mall-pro-admin`）Vue 3.5.46 + Element Plus 2.14.9 + Pinia + ECharts 6 + Vite |
| 演示 | 运营后台 admin、商城 App app、商家端 merchant 三端静态演示 |
| 开源 | Apache-2.0，可自由使用、修改与商用 |

> 本仓为**教学 / 演示型电商微服务骨架**：支付为教学接入或模拟，SQL 仅含表结构、不含种子数据，部分配置仍指向教学环境地址；生产使用前必须完成支付合规、数据初始化、配置替换与安全加固，详见「边界与限制」。

## 三条主线

1. **交易主链路**：商品与库存（product / pms / item）→ 搜索（search + Elasticsearch）→ 购物车（cart）→ 订单（order / oms）→ 支付（pay，Alipay SDK 教学接入），由网关 gateway 统一入口、auth 统一认证。
2. **履约与营销主线**：仓储与物流（ware / wms）、优惠券与短信营销（coupon / sms）、会员与用户（member / ums）、首页聚合（index）与第三方对接（third-party），通过 RabbitMQ 异步解耦、Seata 处理分布式事务。
3. **平台支撑主线**：Nacos 注册与配置中心、OpenFeign 服务调用、Redis 缓存、SpringDoc 接口文档、JJWT 鉴权、统一运营后台（admin）与代码生成器（generator），并保留 admin-legacy / generator-legacy 两个旧版（io.renren）模块作历史参考。

## 关键数字

以下为 2026-12-19 对当前工作区的结构统计（非压测数据）：

- **后端结构**：根 POM 聚合 **21 个 Maven 模块**；约 **933 个 Java 文件**、**22 个启动类**（其中 20 个为 `com.itxinfei.mallpro.*` 主服务，2 个为 `io.renren` 旧版 legacy 启动类）、约 **132 个 Controller**。
- **服务端口（application.yml 实测，排除 legacy）**：auth **8089**、cart **8090**、coupon **7000**、index **8087**、item **8088**、member **8000**、oms **8084**、order **8091**、pay **8092**、product **10000**、search **8086**、third-party **30000**、ums **8082**、ware **11000**、generator **80**；admin（新）、gateway、pms、sms、wms 的本地 `application.yml` 未显式声明端口，由 Nacos 配置下发，以实际启动日志为准。legacy 模块 admin-legacy 为 **8080**、generator-legacy 为 **80**。
- **前端工程**：`itxinfei-mall-pro-admin-vue-app`（package 名 `itxinfei-mall-pro-admin`）Vue **3.5.46**、Element Plus **2.14.9**、Pinia **4.1.0**、vue-router **5.6.0**、ECharts **6.1.0**、axios **1.12.0**、Vite；脚本含 `dev` / `build` / `typecheck` / `lint` / `ui:check`。
- **数据库脚本**：`sql/` 下 **6 个建库脚本**（itxinfei_admin / oms / pms / sms / ums / wms），合计约 **82 张表的 CREATE TABLE**，**0 条 INSERT**（纯 DDL，不含种子数据）。
- **演示与素材**：`docs/demo/` 含 **admin / app / merchant** 三端静态演示，`docs/screenshots/` 附 **4 张**截图，`docs/paid/` 附商业交付方案，`docs/mall-pro-architecture.svg` 为架构图，`docs/brand/banner.png` 为项目 Banner。
- **编译验证**：2026-12-19 在本机 JDK 25 环境执行 `mvn -DskipTests compile` **EXIT=0**（21 个模块全量编译通过）。
- **许可**：Apache-2.0（见 [LICENSE](LICENSE)）。

## 为什么选它

- **电商域覆盖完整**：从商品、搜索、购物车、订单、支付到仓储、营销、会员、商家后台，模块划分贴近真实电商微服务拆分，适合作为二次开发与教学样板。
- **微服务技术栈现代**：Spring Boot 4.0.10 + JDK 25 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0，配套 Nacos、OpenFeign、Seata、RabbitMQ、Redis、Elasticsearch 等主流中间件。
- **三端演示便于对外展示**：运营后台、商城 App、商家端均有静态演示站，访问码 + 演示账号即可快速体验产品形态。
- **前端为 Vue 3 新栈**：运营后台采用 Vue 3.5 + Element Plus + Pinia + ECharts 6 + Vite，支持 `vue-tsc` 类型检查与 ESLint、UI 样式基线检查。
- **工程化与可交付**：随仓提供 CI 工作流、CF Pages 部署、架构图、安装部署教程与商业交付方案，便于团队协作与定制交付。
- **可商用开源**：Apache-2.0 协议允许自由使用、修改与商用；商业定制、部署实施与整体交付见「开源版与商业交付」。

## 界面预览

仓库自带 4 张演示截图（`docs/screenshots/`）：

| 登录页 | 运营后台 |
| --- | --- |
| ![登录](docs/screenshots/demo-login.png) | ![运营后台](docs/screenshots/demo-admin.png) |

| 后台窄屏 | 门户首页 |
| --- | --- |
| ![后台窄屏](docs/screenshots/demo-admin-narrow-01.png) | ![门户首页](docs/screenshots/demo-portal.png) |

在线静态演示（访问码 `itxinfei`，`admin / demo123456`）：

- [运营后台（GitHub Pages）](https://itxinfei.github.io/itxinfei-mall-pro/demo/admin/) · [Cloudflare 镜像](https://itxinfei-mall-pro.pages.dev/demo/admin/)
- [商城 App（GitHub Pages）](https://itxinfei.github.io/itxinfei-mall-pro/demo/app/) · [Cloudflare 镜像](https://itxinfei-mall-pro.pages.dev/demo/app/)
- [商家端（GitHub Pages）](https://itxinfei.github.io/itxinfei-mall-pro/demo/merchant/) · [Cloudflare 镜像](https://itxinfei-mall-pro.pages.dev/demo/merchant/)

> 在线演示为静态 mock，不连接真实微服务、不产生订单与支付；完整界面与数据请本地启动后查看。

## 系统架构

后端按领域拆分为 21 个 Maven 模块，前端为独立 Vue 3 工程，演示站为纯静态页面。

```text
itxinfei-mall-pro/
├── pom.xml                         根 POM（Boot 4.0.10 / JDK 25 / SC 2025.1.5 / SCA 2025.1.0.0）
├── itxinfei-mall-pro-common/       公共模块
├── itxinfei-mall-pro-core/         核心公共能力
├── itxinfei-mall-pro-gateway/      API 网关（GatewayApplication）
├── itxinfei-mall-pro-auth/         认证服务（8089）
├── itxinfei-mall-pro-admin/        运营后台后端（MallAdminApplication，应用名 gulimall-admin）
├── itxinfei-mall-pro-product/      商品服务（10000）
├── itxinfei-mall-pro-pms/          商品中心 pms-service
├── itxinfei-mall-pro-item/         商品详情 item-service（8088）
├── itxinfei-mall-pro-search/       搜索服务（8086，Elasticsearch）
├── itxinfei-mall-pro-cart/         购物车 cart-service（8090）
├── itxinfei-mall-pro-order/        订单 order-service（8091）
├── itxinfei-mall-pro-pay/          支付 pay-service（8092，Alipay 教学接入）
├── itxinfei-mall-pro-coupon/       优惠券营销（7000）
├── itxinfei-mall-pro-sms/          短信营销 sms-service
├── itxinfei-mall-pro-member/       会员服务（8000）
├── itxinfei-mall-pro-ums/         用户中心 ums-service（8082）
├── itxinfei-mall-pro-ware/         仓储服务（11000）
├── itxinfei-mall-pro-wms/         仓储管理 wms-service
├── itxinfei-mall-pro-index/        首页聚合（8087）
├── itxinfei-mall-pro-third-party/  第三方对接（30000）
├── itxinfei-mall-pro-generator/   代码生成器（80）
├── itxinfei-mall-pro-admin-legacy/ 旧版运营后台（io.renren，8080，历史保留）
├── itxinfei-mall-pro-generator-legacy/ 旧版代码生成器（io.renren，80，历史保留）
├── itxinfei-mall-pro-admin-vue-app/  Vue 3 运营后台（包名 itxinfei-mall-pro-admin）
├── sql/                            6 个建库脚本（纯 DDL，约 82 表，无种子数据）
├── docs/                           演示站、截图、商业方案、架构图与品牌素材
└── .github/workflows/              ci.yml（后端编译）+ deploy-cf-pages.yml（演示部署）
```

> RSA 密钥对不入库：auth 首次启动时在 `GMALL_RSA_KEY_DIR`（默认 `${user.home}/.itxinfei/mall-pro/rsa`）自动生成 `rsa.pub` / `rsa.pri`，cart、order、gateway 复用同目录公钥。容器部署把该目录挂成卷，避免每次重启重新生成导致已签发 token 失效。

- **请求链路**：前端 / 客户端请求经 `gateway` 统一入口，由 `auth` 完成认证，再通过 OpenFeign 调用商品、订单、支付、仓储等领域服务；Nacos 负责服务注册与配置下发。
- **数据与中间件**：MySQL 存储业务数据（多库对应 admin / oms / pms / sms / ums / wms），Redis 承担缓存，Elasticsearch 支撑商品搜索，RabbitMQ 用于异步消息（如订单、库存、短信），Seata 用于分布式事务一致性。
- **配置中心提示**：部分服务 `bootstrap.yml` 中 Nacos 地址为教学示例公网地址 `47.94.207.39:8848`（如 admin 服务 namespace `9fe243bd-a618-45c2-b809-aeae53a932cf`），本地 / 内网部署必须替换为自有 Nacos（例如运行环境 `192.168.20.88:8848`），并核对 namespace、group 与各服务 dataId 配置。
- **架构图**：[docs/mall-pro-architecture.svg](docs/mall-pro-architecture.svg) 可作为模块与调用关系的可视化参考。
- **演示部署**：`docs/demo/` 为纯静态站，由 `.github/workflows/deploy-cf-pages.yml` 部署到 GitHub Pages / Cloudflare Pages。

## 技术栈

| 类别 | 选型（以根 POM 与各模块 pom.xml 实际声明为准） |
| --- | --- |
| 后端框架 | Spring Boot **4.0.10**、JDK **25**、Spring Cloud **2025.1.5**、Spring Cloud Alibaba **2025.1.0.0** |
| 注册 / 配置 | Nacos（注册中心 + 配置中心） |
| 服务调用 | OpenFeign、Spring Cloud LoadBalancer |
| 分布式事务 | Seata |
| 消息队列 | RabbitMQ（amqp 客户端） |
| 持久层 | MyBatis-Plus（版本由根 POM 依赖管理统一）、MySQL 驱动 |
| 缓存 / 搜索 | Redis、Elasticsearch |
| 鉴权 / 文档 | JJWT、SpringDoc OpenAPI |
| 支付（教学） | Alipay SDK（`alipay` 依赖，教学接入，非生产合规支付通道） |
| 其他 | Docker（部分模块含 Dockerfile）、Lombok 等 |
| 前端框架 | Vue **3.5.46**、Vite、vue-router **5.6.0**、Pinia **4.1.0** |
| UI 与图表 | Element Plus **2.14.9**、@element-plus/icons-vue、ECharts **6.1.0** |
| HTTP / 校验 | axios **1.12.0**、vue-tsc（类型检查）、ESLint |
| 运行时 | 建议 Node **24.16.0**（全仓统一基线；本前端工程未随附 `.nvmrc`，以 package.json 与 lockfile 为准） |
| 演示与部署 | 静态 mock 演示站、GitHub Pages + Cloudflare Pages、GitHub Actions CI |

## 快速启动

### 1. 准备中间件与数据库

按各服务配置准备 MySQL、Redis、Nacos、RabbitMQ、Elasticsearch、Seata 等中间件（按需启动，不必一次拉起全部服务）。初始化数据库：

```bash
# 依次导入 sql/ 下 6 个脚本（纯 DDL，不含种子数据）
# sql/itxinfei_admin.sql  itxinfei_oms.sql  itxinfei_pms.sql
# sql/itxinfei_sms.sql    itxinfei_ums.sql   itxinfei_wms.sql
```

> 脚本仅创建表结构（约 82 张表），**不含账号、商品、库存等种子数据**，首次启动后需自行准备基础数据，或从业务后台录入。

### 2. 编译后端（JDK 25、Maven 3.9+）

```bash
mvn -f pom.xml -DskipTests compile
```

2026-12-19 本机 JDK 25 环境全量编译 **EXIT=0**。随后按「基础设施 → 注册配置 → 网关 / 认证 → 业务服务」的顺序启动各模块的 `*Application` 启动类；服务端口参考「关键数字」中的实测表，未显式声明端口的服务以 Nacos 配置与启动日志为准。

### 3. 启动运营后台前端

```bash
cd itxinfei-mall-pro-admin-vue-app
npm install
npm run dev        # Vite 开发服务器
npm run typecheck  # vue-tsc 类型检查
npm run build      # 生产构建
```

前端开发服务器的代理目标与端口以 `vite.config.*` 为准；生产构建产物部署到静态服务器或 Nginx，并由网关统一转发后端接口。

### 4. 访问在线演示（无需本地环境）

打开 [GitHub Pages 演示站](https://itxinfei.github.io/itxinfei-mall-pro/) 或 [Cloudflare 镜像](https://itxinfei-mall-pro.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / demo123456` 查看运营后台、商城 App 与商家端的静态演示；在线页面不连接真实微服务。

### 5. 部署与编排参考

- 仓库根目录提供 [安装部署教程.md](安装部署教程.md) 与 [项目需要的软件.md](项目需要的软件.md)，可作为环境准备参考。
- 仓内仅 `itxinfei-mall-pro-admin-legacy` 等少量模块附带 Dockerfile / docker-compose，**完整微服务编排请以实际部署手册与运行环境为准**；本仓不内置生产级全量 Compose。

## 文档与资源

- [项目官网（GitHub Pages）](https://itxinfei.github.io/itxinfei-mall-pro/) · [Cloudflare 镜像](https://itxinfei-mall-pro.pages.dev/)
- [docs/demo/](docs/demo/)：admin / app / merchant 三端静态演示站源码。
- [docs/screenshots/](docs/screenshots/)：4 张界面截图；[docs/paid/](docs/paid/)：商业交付方案。
- [docs/mall-pro-architecture.svg](docs/mall-pro-architecture.svg)：系统架构图。
- [安装部署教程.md](安装部署教程.md) · [项目需要的软件.md](项目需要的软件.md) · [DESIGN.md](DESIGN.md)。
- [README.en.md](README.en.md)：English README；[CONTRIBUTING.md](CONTRIBUTING.md)：贡献规范；[AGENTS.md](AGENTS.md) / [CLAUDE.md](CLAUDE.md)：协作约定。
- 仓库：[Gitee](https://gitee.com/itxinfei/itxinfei-mall-pro) · [GitHub](https://github.com/itxinfei/itxinfei-mall-pro) · [Releases](https://gitee.com/itxinfei/itxinfei-mall-pro/releases)。

## 边界与限制

- **教学 / 演示型电商骨架**：本仓用于学习、二次开发与定制交付，不承诺开箱即用于生产交易；支付模块为 Alipay SDK 教学接入或模拟，**不接真实资金、不构成生产支付系统**。生产支付应使用合规支付通道与统一接入点（WxJava / alipay-sdk-java-all），并完成商户资质、回调验签、幂等、对账与退款等能力。
- **数据库无种子数据**：`sql/` 下 6 个脚本仅含约 82 张表的 DDL、0 条 INSERT，首次启动需自行初始化管理员、商品、分类、库存等基础数据。
- **配置中心地址需替换**：部分 `bootstrap.yml` 指向公网教学 Nacos `47.94.207.39:8848` 与示例 namespace，本地 / 内网部署必须替换为自有 Nacos，并核对配置 dataId、group 与命名空间；请勿在公网教学环境存放真实密钥。
- **CI 配置存在升级残留（如实说明）**：`.github/workflows/ci.yml` 仍使用 `setup-java` **JDK 8**，其注释称「仍是 Boot 2.1.6.RELEASE / JDK 8、前端为 Vue2 老栈」，这与当前根 POM 的 Boot 4.0.10 / JDK 25、前端 package.json 的 Vue 3.5.46 实测不一致；该 CI 需在部署 / 升级窗口同步更新。本文所述「编译通过」指 2026-12-19 本机 JDK 25 下 `mvn -DskipTests compile` **EXIT=0**，**不代表 GitHub Actions 上的 CI 已绿灯**。
- **legacy 模块为历史保留**：`itxinfei-mall-pro-admin-legacy` 与 `itxinfei-mall-pro-generator-legacy`（`io.renren` 包名、Boot 2 时代实现）仅作历史参考，不在当前主服务链路中，不建议在新功能中基于其开发。
- **RSA 密钥对不入库**：仓库不再包含 `rsa.pri` / `rsa.pub`；auth 首次启动时在 `GMALL_RSA_KEY_DIR`（默认 `${user.home}/.itxinfei/mall-pro/rsa`）自动生成，cart、order、gateway 复用同目录公钥。生产环境应通过环境变量把该目录指向自有密钥并挂卷持久化。
- **演示站为静态 mock**：`docs/demo/` 三端仅展示界面与交互，不连接真实微服务、不产生订单与支付；完整功能以本地启动的前后端为准。
- **微服务资源开销大**：服务与中间件数量多，本地全量启动对内存与 CPU 要求较高，建议按业务链路按需启动，或使用容器编排与独立运行环境。
- **无 SLA 承诺**：项目按 Apache-2.0 协议「原样」提供，不附带可用性、性能或兼容性保证；正式商用与交付请通过商业支持渠道确认。

## 开源版与商业交付

- 本仓源码以 **Apache-2.0** 协议开源（见 [LICENSE](LICENSE)），可自由使用、修改与商用。
- 若需要在开源版基础上提供**电商系统定制、支付与物流对接、部署实施、数据初始化、微服务治理或整体交付**，可参考商业交付方案：
  - [在线查看方案](docs/paid/商业交付方案-mall-pro.md)　·　[下载 Word 版](docs/paid/商业交付方案-mall-pro.docx)
  - 咨询与报价：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)

## 授权与联系

- 开源协议：[Apache-2.0](LICENSE)。
- 作者：心飞为你飞（itxinfei）。
- 邮箱：[itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- Gitee：[gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub：[github.com/itxinfei](https://github.com/itxinfei)
- 微信公众号「心飞为你飞」，扫码关注：

<p align="center">
  <img src="wechat-qr.jpg" alt="心飞为你飞 公众号二维码" width="160">
</p>

## 常见问题（FAQ）

**1. 微服务应该按什么顺序启动？**
先启动 MySQL、Redis、Nacos、RabbitMQ、Elasticsearch、Seata 等基础设施并导入 SQL，再启动 gateway、auth 与 admin，最后按需启动 product、order、pay、ware 等业务服务；具体端口见「关键数字」实测表，未显式声明端口的服务以 Nacos 配置和启动日志为准。

**2. 启动报 Nacos 连接失败或配置找不到？**
部分 `bootstrap.yml` 默认指向公网教学 Nacos `47.94.207.39:8848` 与示例 namespace，请改为自有 Nacos 地址（如 `192.168.20.88:8848`），并在 Nacos 中创建对应 namespace、group 与各服务 dataId 配置。

**3. 导入 SQL 后为什么没有管理员和商品？**
`sql/` 下 6 个脚本仅含约 82 张表的 DDL、没有 INSERT 种子数据；需自行插入管理员账号、角色权限、商品分类与商品库存等基础数据，或通过运营后台录入。

**4. 前端如何启动？Node 版本要求？**
进入 `itxinfei-mall-pro-admin-vue-app` 执行 `npm install` 后 `npm run dev`；全仓统一基线为 Node 24.16.0，本工程未随附 `.nvmrc`，如遇依赖兼容问题请以 package.json 与 lockfile 为准。

**5. 为什么 CI 配置里写 JDK 8 和 Vue2，与当前代码不一致？**
`.github/workflows/ci.yml` 是升级前残留：注释仍描述 Boot 2.1.6 / JDK 8 / Vue2，而当前根 POM 已是 Boot 4.0.10 / JDK 25、前端已是 Vue 3.5.46。本机 JDK 25 编译 EXIT=0，但 GitHub Actions 的 JDK 8 CI 需在升级窗口同步后才会恢复绿灯。

**6. 支付模块可以直接用于真实收款吗？**
不建议。当前支付为教学接入 / 模拟，缺少生产级商户资质、回调验签、幂等、对账与退款闭环；真实收款应接入合规支付通道并通过统一支付接入点实现，同时遵守相关金融与支付监管要求。

**7. admin-legacy / generator-legacy 是什么？**
它们是早期基于 `io.renren` 包名的旧版运营后台与代码生成器（Boot 2 时代），仅作历史参考，不在当前主微服务链路中；新功能请基于 `com.itxinfei.mallpro.*` 主服务与 Vue 3 前端开发。

**8. 在线演示怎么进？**
访问 [GitHub Pages](https://itxinfei.github.io/itxinfei-mall-pro/) 或 [Cloudflare 镜像](https://itxinfei-mall-pro.pages.dev/)，输入访问码 `itxinfei`，使用 `admin / demo123456` 查看三端静态演示；在线页面不连接真实后端。

**9. 如何编译验证后端？**
在仓库根目录执行 `mvn -DskipTests compile`，2026-12-19 本机 JDK 25 环境验证 EXIT=0；该结果仅代表本地编译通过，CI 状态以 GitHub Actions 实际运行为准。

## 参与贡献

欢迎提交 Issue 与 Pull Request。提交前请阅读：

- [CONTRIBUTING.md](CONTRIBUTING.md)：贡献流程与提交规范；
- [AGENTS.md](AGENTS.md)：仓库结构与协作约定；
- [CLAUDE.md](CLAUDE.md)：AI 协作与构建约定；
- [README.en.md](README.en.md)：English README。

所有仓库主分支统一为 `master`；提交邮箱使用 `itxinfei@gmail.com`。提交前请确保后端 `mvn -DskipTests compile` 通过、前端 `npm run typecheck` 与 `npm run build` 成功，并避免提交 `target/`、`node_modules/`、`dist/` 等构建产物。
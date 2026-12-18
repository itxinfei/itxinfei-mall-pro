<p align="center"><img src="docs/brand/banner.png" alt="ITXINFEI MALL PRO" width="100%"/></p>

<h1 align="center">ITXINFEI MALL PRO · Microservice E-Commerce Platform</h1>

<p align="center">
  <b>Products · Orders · Payments · Warehousing · Marketing · Members · Reports</b><br/>
  21 Maven modules, 934 Java files, 110 frontend pages, 3 demo portals; Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + Spring Cloud Alibaba 2025.1.0.0 + JDK 25
</p>

<p align="center">
  <b>GitHub Pages</b>　
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/app/"><b>📱 User App Demo</b></a> ·
  <a href="https://itxinfei.github.io/itxinfei-mall-pro/demo/merchant/"><b>🏪 Merchant Demo</b></a>
</p>

<p align="center">
  <b>Cloudflare</b>　
  <a href="https://itxinfei-mall-pro.pages.dev/"><b>🌐 Home</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/admin/"><b>🖥 Admin Demo</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/app/"><b>📱 User App Demo</b></a> ·
  <a href="https://itxinfei-mall-pro.pages.dev/demo/merchant/"><b>🏪 Merchant Demo</b></a>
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

<p align="center"><a href="README.md">简体中文</a> · <b>English</b></p>

<p align="center"><sub>The demos are static mock data and do not connect to a real backend, payment or middleware. Entry code <code>itxinfei</code> (identical on Cloudflare and GitHub Pages); the admin / user-app / merchant portals all use <code>admin / demo123456</code>, prefilled — just click login. Full backend deployment follows "Deployment". GitHub Pages is the backup mirror.</sub></p>

---

ITXINFEI MALL PRO is a microservice e-commerce platform for small and mid-sized businesses, covering the full chain from product listing, order processing and payment settlement to warehousing, marketing, membership and reporting. The repository is a teaching / secondary-development project derived from the classic Mall course, with the backend upgraded to the current baseline.

## 60-second overview: pain points → solution

| Pain point | Solution |
| --- | --- |
| A monolith cannot handle concurrency or scale horizontally | Microservice architecture with Gateway + Sentinel, scale by service |
| Product / order / payment logic is rewritten per business model | Modular design for B2C / B2B / group-buy scenarios |
| Inventory deduction and payment status can diverge | Async messaging + distributed transactions for consistency (planned / optional) |
| Large promotions slow down queries and stress the DB | Redis cache + read/write split; ClickHouse for analytics (planned) |
| No real-time view of business performance | ECharts dashboards; Prometheus + Grafana monitoring (planned) |

## User portals

> The following are the course-planned portals. The only runnable frontend shipped in this repo is `itxinfei-mall-pro-admin-vue-app` (Vue 3.5 + Element Plus + Vite), serving the admin and merchant demos. The Weex user app and React merchant portal are course plans and are not included.

| Portal | Features | Technology |
| --- | --- | --- |
| **Admin console** | Products, order review, inventory, promotions | Vue 3 + Element Plus (shipped) |
| **User app** | Browsing, ordering, payment, tracking, after-sales | Course plan: Weex + WebSocket (not shipped) |
| **Merchant portal** | Shop management, listing, settlement | Course plan: React + Ant Design (not shipped) |

## Architecture

The root POM defines **21 Maven modules**: `itxinfei-mall-pro-admin`, `-gateway`, `-auth`, `-product`/`-pms`, `-order`/`-oms`, `-pay`, `-ware`/`-wms`, `-member`/`-ums`, `-coupon`/`-sms`, `-cart`, `-search`/`-index`/`-item`, `-core`/`-common`/`-third-party`. The course describes eight business domains (auth, gateway, product, order, payment, wms, report, config) that map onto these modules under teaching names.

Core principles: microservice split by business domain (Spring Cloud Alibaba); OLTP (MySQL) with planned OLAP (ClickHouse); multi-level caching (Redis + local cache, subject to each service implementation).

## Tech stack

Versions follow the root `pom.xml`: Spring Boot 4.0.10 / JDK 25 / Spring Cloud 2025.1.5 / Spring Cloud Alibaba 2025.1.0.0 / MyBatis-Plus 3.5.18.1. Middleware not locked in the root POM (RocketMQ, Kafka, ClickHouse, Seata, Prometheus, etc.) is course-planned or optional per-module integration; actual dependencies are in each module's `pom.xml`.

| Layer | Stack |
| --- | --- |
| **Frontend** | Vue 3.5 + Element Plus + Vite (`itxinfei-mall-pro-admin-vue-app`, shipped); React/Weex are course plans |
| **Gateway** | Spring Cloud Gateway + Sentinel (per module dependencies) |
| **Services** | Spring Boot 4.0.10 + Spring Cloud 2025.1.5 + SCA 2025.1.0.0 + MyBatis-Plus 3.5.18.1 |
| **Messaging** | Course-planned RocketMQ / Kafka (versions per module) |
| **Data** | MySQL 8.0 + Redis (ClickHouse analytics planned) |
| **Middleware** | Nacos (registry/config); Seata / XXL-JOB planned |
| **Monitoring** | Course-planned Prometheus + Grafana + SkyWalking |

## Key numbers

From repository source, SQL scripts and the root POM — structure/version statistics, not load-test data:

- **21 Maven modules, 934 Java files, 110 Vue pages** (`itxinfei-mall-pro-admin-vue-app`, Vue 3.5 + Element Plus 2.14 + Vite 8)
- **10 SQL scripts**: `sql/itxinfei_*.sql` six databases (admin/oms/pms/sms/ums/wms) + `itxinfei-mall-pro-admin-legacy/db/` four-dialect scripts (mysql/oracle/postgresql/sqlserver, the same permission schema in four dialects)
- **3 demo portals**: admin / user app / merchant (`admin / demo123456`, static mock)
- Baseline **JDK 25 / Spring Boot 4.0.10 / Spring Cloud 2025.1.5 / SCA 2025.1.0.0 / MyBatis-Plus 3.5.18.1**
- **4 core flows**: product listing, ordering, payment callback, after-sales refund (course flows; real chains require middleware and payment channels)

## Quick start

**1. Prepare middleware** (Nacos / MySQL 8 / Redis / RocketMQ as needed by module config).

**2. Initialise the database** by importing the real scripts one by one (there is no `sql/init_product.sql`):

```bash
mysql -u root -p < sql/itxinfei_admin.sql
mysql -u root -p < sql/itxinfei_pms.sql
mysql -u root -p < sql/itxinfei_oms.sql
# plus itxinfei_sms / itxinfei_ums / itxinfei_wms, and itxinfei-mall-pro-admin-legacy/db/mysql.sql if using the itxinfei permission schema
```

**3. Build and start the backend** (jar names follow each module's `target/` artifact):

```bash
mvn clean package -DskipTests
java -jar itxinfei-mall-pro-gateway/target/itxinfei-mall-pro-gateway-*.jar
```

**4. Start the admin frontend**:

```bash
cd itxinfei-mall-pro-admin-vue-app
npm install
npm run dev
```

## Interface screenshots

> Real screenshots of the bundled online demo (`docs/demo/`, static mock data, no real backend), captured with Chrome on 2026-12-15 without retouching.

<div align="center">
<img src="docs/screenshots/demo-admin.png" alt="Admin console · Workbench" width="100%">
</div>

<p align="center"><sub>Admin console · Workbench</sub></p>

<div align="center">
<img src="docs/screenshots/demo-admin-narrow-01.png" alt="Admin console · 1024 narrow-screen adaptation" width="100%">
</div>

<p align="center"><sub>Admin console · 1024 narrow-screen adaptation</sub></p>

<div align="center">
<img src="docs/screenshots/demo-login.png" alt="Admin console · Login" width="100%">
</div>

<p align="center"><sub>Admin console · Login</sub></p>

<div align="center">
<img src="docs/screenshots/demo-portal.png" alt="Demo entry portal" width="100%">
</div>

<p align="center"><sub>Demo entry portal</sub></p>

## Boundaries and limitations

- This is a learning / secondary-development project. It ships `docs/demo/` three static mock portals (no real backend); no production load test or security audit was performed.
- Deployment requires JDK 25, Maven 3.9+, Node 24.16.0 and Nacos / MySQL / Redis etc.; initialise data from `sql/`.
- The Weex/React portals, ClickHouse sharding, ShardingSphere, Seata distributed transactions and payment callbacks are planned or optional integrations; verify them fully before connecting real payment channels and middleware.

## License

Released under the Apache License 2.0; see [LICENSE](LICENSE).

## Contact

One of the ITXINFEI series projects, continuously maintained and iterated:

- Email: [itxinfei@gmail.com](mailto:itxinfei@gmail.com)
- QQ: 747011882 · QQ group: [661543188](https://qm.qq.com/cgi-bin/qm/qr?k=gNgch-wCkfUu-QbI7DZSudrax2BN7vY0)
- WeChat official account: 心飞为你飞
- Gitee: [gitee.com/itxinfei](https://gitee.com/itxinfei) · GitHub: [github.com/itxinfei](https://github.com/itxinfei)

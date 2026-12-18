# itxinfei-mall-pro-admin-legacy

itxinfei 电商项目的旧版快速开发平台（legacy 保留代码，不在根 POM 构建清单内）。

## 说明

前后端分离的 Java 快速开发平台，提供系统权限、日志、定时任务、云存储、Swagger 等基础能力，支持 MySQL、Oracle、SQL Server、PostgreSQL 四方言建库脚本（`db/`）。

## 结构

- `db/`：四方言 SQL 脚本（mysql/oracle/postgresql/sqlserver）
- `src/main/java/com/itxinfei/mallpro/`：后端源码
- `Dockerfile` / `docker-compose.yml`：本地容器化运行

## 运行

```bash
# 本地构建运行（独立工程，不依赖根 POM 模块）
mvn clean package -DskipTests
java -jar target/itxinfei-mall-pro-admin-legacy-3.0.0.jar
```

建库先执行 `db/mysql.sql`（按实际使用的数据库方言选择对应脚本）。

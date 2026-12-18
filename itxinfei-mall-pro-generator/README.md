# itxinfei-mall-pro-generator

itxinfei 电商项目的代码生成器，按数据库表结构在线生成 entity、xml、dao、service、html、js、sql 代码，减少重复开发工作量。

## 本地使用

```bash
# 1. 下载源码后修改 application.yml 中的 MySQL 账号、密码与数据库名
# 2. 构建并启动
mvn clean package -DskipTests
java -jar target/itxinfei-mall-pro-generator-1.0.0.jar
```

启动后访问内置页面，选择数据库表即可生成代码；生成包名等参数见 `src/main/resources/generator.properties`。

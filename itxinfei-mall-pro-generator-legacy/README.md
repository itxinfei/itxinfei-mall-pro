# itxinfei-mall-pro-generator-legacy

itxinfei 电商项目的旧版代码生成器（legacy 保留代码，不在根 POM 构建清单内）。

## 说明

在线代码生成器，按数据库表结构生成 entity、xml、dao、service、html、js、sql 代码，减少重复开发工作量。

## 运行

```bash
# 修改 application.yml 中的 MySQL 账号、密码与数据库名
mvn clean package -DskipTests
java -jar target/itxinfei-mall-pro-generator-legacy-3.0.0.jar
```

启动后访问内置页面选择表生成代码；生成包名等参数见 `src/main/resources/generator.properties`。

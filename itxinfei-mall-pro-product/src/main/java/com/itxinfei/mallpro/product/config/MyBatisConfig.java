package com.itxinfei.mallpro.product.config;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement // 开启事务
@MapperScan("com.itxinfei.mallpro.product.dao")
public class MyBatisConfig {

    /** 分页插件（MP 3.5+ 统一走 MybatisPlusInterceptor） */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        PaginationInnerInterceptor page = new PaginationInnerInterceptor();
        page.setOverflow(true);   // 页码超过最大页时回到首页
        page.setMaxLimit(1000L);  // 单页上限
        interceptor.addInnerInterceptor(page);
        return interceptor;
    }
}

package com.itxinfei.mallpro.ware.config;

import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@MapperScan("com.itxinfei.mallpro.ware.dao")
public class WareMyBatisConfig {

    /** 分页（+乐观锁）插件，MP 3.5+ 统一走 MybatisPlusInterceptor */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        PaginationInnerInterceptor page = new PaginationInnerInterceptor();
        page.setOverflow(true);
        page.setMaxLimit(1000L);
        interceptor.addInnerInterceptor(page);
        return interceptor;
    }
}

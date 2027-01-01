package com.itxinfei.mallpro.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/30 11:00
 */
@SpringBootApplication
@EnableFeignClients
@ComponentScan(basePackages={"com.itxinfei.mallpro.core","com.itxinfei.mallpro.order"})
public class OrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderApplication.class,args);
	}
}

package com.itxinfei.mallpro.item;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/26 13:11
 */
@SpringBootApplication
@EnableFeignClients
@ComponentScan(basePackages={"com.itxinfei.mallpro.core","com.itxinfei.mallpro.item"})
public class ItemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ItemApplication.class,args);
	}
}

package com.itxinfei.mallpro.wms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author itxinfei（心飞为你飞）
 * @since 2020/1/11 15:53
 */
@SpringBootApplication
@EnableFeignClients
public class WmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(WmsApplication.class,args);
	}
}

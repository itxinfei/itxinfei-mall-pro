package com.itxinfei.mallpro.pms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author jiangli
 * @since 2020/1/10 3:46
 */
@SpringBootApplication
@EnableFeignClients
public class PmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(PmsApplication.class,args);
	}
}

package com.itxinfei.mallpro;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.itxinfei.mallpro.dao")
public class MallproApplication {

	public static void main(String[] args) {
		SpringApplication.run(MallproApplication.class, args);
	}
}

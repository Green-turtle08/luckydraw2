package com.greentortoise.luckydraw2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan ("com.greentortoise.luckydraw2.Repository")
public class Luckydraw2Application {

	public static void main(String[] args) {
		SpringApplication.run(Luckydraw2Application.class, args);
	}

}

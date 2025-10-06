package com.sea.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SpringBootMsQuizServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootMsQuizServiceApplication.class, args);
	}

}

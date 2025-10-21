package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ProductsMicroservice {

	private static final Logger logger = LoggerFactory.getLogger(ProductsMicroservice.class);

//	@Value("${server.port}")
//	private int serverPort;
//
//	@Value("${spring.security.oauth2.resourceserver.jwt.secret}")
//	String key;

	public static void main(String[] args) {
		SpringApplication.run(ProductsMicroservice.class, args);
	}

//	@PostConstruct
//	public void init() {
//		System.out.println("Orders KEY: " + key + " " + serverPort);
//	}
}


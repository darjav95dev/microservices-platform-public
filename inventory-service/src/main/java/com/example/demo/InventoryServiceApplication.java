package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class InventoryServiceApplication {

//	@Value("${orders.service.url}")
//	private String ordersServiceUrl;

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}


	@Value("${spring.kafka.bootstrap-servers}")
	private String bootstrapServers;

	@PostConstruct
	public void logBootstrapServers() {
		System.out.println("SPRING_KAFKA_BOOTSTRAP_SERVERS: " + bootstrapServers);
	}

//	@PostConstruct
//	public void init() {
//		System.out.println("Orders Service URL: " + ordersServiceUrl);
//	}

}


package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class OrdersMicroserviceApplication {
	public static void main(String[] args) {
		SpringApplication.run(OrdersMicroserviceApplication.class, args);
	}


	@Value("${spring.kafka.bootstrap-servers}")
	private String bootstrapServers;

	@PostConstruct
	public void logBootstrapServers() {
	System.out.println("SPRING_KAFKA_BOOTSTRAP_SERVERS: " + bootstrapServers);
	}

}

package com.learn.kafka.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class ComLearnKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ComLearnKafkaApplication.class, args);
	}

}

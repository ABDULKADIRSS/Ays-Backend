package com.ays.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;



@EntityScan("com.ays")
@EnableJpaRepositories("com.ays.repository")
@ComponentScan("com.ays")
@SpringBootApplication

public class AysApplication {

	public static void main(String[] args) {
		SpringApplication.run(AysApplication.class, args);
	}

}

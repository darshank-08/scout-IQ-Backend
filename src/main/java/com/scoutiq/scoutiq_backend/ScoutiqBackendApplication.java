package com.scoutiq.scoutiq_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ScoutiqBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScoutiqBackendApplication.class, args);
	}
}
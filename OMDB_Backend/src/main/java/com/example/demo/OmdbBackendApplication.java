package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OmdbBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(OmdbBackendApplication.class, args);
		System.out.println("Backend done to run ");
	}

}

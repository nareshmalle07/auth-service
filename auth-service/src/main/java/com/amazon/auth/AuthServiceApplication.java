package com.amazon.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthServiceApplication {

	public static void main(String[] args) {

		System.out.println("Auth Service Application started");
		SpringApplication.run(AuthServiceApplication.class, args);
		System.out.println("Auth Service Application Ended");
	}

}

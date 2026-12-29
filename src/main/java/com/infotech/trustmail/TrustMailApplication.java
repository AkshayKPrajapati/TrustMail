package com.infotech.trustmail;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TrustMailApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrustMailApplication.class, args);
		System.out.println("TrustMail:8080");
	}

}

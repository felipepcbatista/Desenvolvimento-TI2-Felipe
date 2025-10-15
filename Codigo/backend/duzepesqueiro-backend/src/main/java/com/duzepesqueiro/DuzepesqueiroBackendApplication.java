package com.duzepesqueiro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.duzepesqueiro")
public class DuzepesqueiroBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(DuzepesqueiroBackendApplication.class, args);
	}
}

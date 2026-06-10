package com.facient.cx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.facient.cx")
public class CxApplication {

	public static void main(String[] args) {
		SpringApplication.run(CxApplication.class, args);
	}

}

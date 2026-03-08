package com.example.WheatherApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"controller", "service","Response"})
public class WheatherAppApplication {
	public static void main(String[] args) {
		SpringApplication.run(WheatherAppApplication.class, args);
	}
}

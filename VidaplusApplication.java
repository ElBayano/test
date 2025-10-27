package com.snsolutions.vidaplus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class VidaplusApplication {

	public static void main(String[] args) {
		SpringApplication.run(VidaplusApplication.class, args);
	}

}

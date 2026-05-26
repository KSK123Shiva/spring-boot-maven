package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SpringbootMavenProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootMavenProjectApplication.class, args);
	}

	@RestController
	class HelloContoller {

		@GetMapping("/")
		public String hello() {

			return "Hello Spring boot!";

		}
	}

}

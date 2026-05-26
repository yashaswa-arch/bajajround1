package com.yash.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner run() {
		return args -> {

			RestTemplate restTemplate = new RestTemplate();

			String response = restTemplate.getForObject(
					"https://jsonplaceholder.typicode.com/posts/1",
					String.class
			);

			System.out.println(response);
		};
	}
}
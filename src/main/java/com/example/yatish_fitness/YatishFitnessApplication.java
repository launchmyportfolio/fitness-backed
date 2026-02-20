package com.example.yatish_fitness;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;


@CrossOrigin(origins = "http://localhost:3001")
@SpringBootApplication
public class YatishFitnessApplication {

	public static void main(String[] args) {
		SpringApplication.run(YatishFitnessApplication.class, args);
	}

}

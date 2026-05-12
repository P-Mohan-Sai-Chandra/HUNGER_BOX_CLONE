package com.hungerbox.hunger_box_clone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class HungerBoxCloneApplication {

	public static void main(String[] args) {
		SpringApplication.run(HungerBoxCloneApplication.class, args);
	}

}

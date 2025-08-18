package dev.samuel.kaniwani;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class KaniwaniApplication {

	public static void main(String[] args) {
		SpringApplication.run(KaniwaniApplication.class, args);
	}

}

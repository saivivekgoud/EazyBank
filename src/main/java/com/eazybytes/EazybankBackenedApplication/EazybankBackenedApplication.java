package com.eazybytes.EazybankBackenedApplication;

import  org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//when we specify repository and entity outside the eazybytes package ,but in this case not necessary
//@EnableJpaRepositories("com.eazybytes.repository")
//@EntityScan("com.eazybytes.model")
public class EazybankBackenedApplication {

	public static void main(String[] args) {
		SpringApplication.run(EazybankBackenedApplication.class, args);
	}

}

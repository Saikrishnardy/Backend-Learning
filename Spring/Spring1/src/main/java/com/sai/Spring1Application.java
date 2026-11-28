package com.sai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Spring1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(Spring1Application.class, args);
		Alien alien=context.getBean(Alien.class);
		alien.run();
	}

}

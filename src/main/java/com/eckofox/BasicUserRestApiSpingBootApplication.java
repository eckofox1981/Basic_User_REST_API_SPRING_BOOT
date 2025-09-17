package com.eckofox;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BasicUserRestApiSpingBootApplication {

	public static void main(String[] args) {

        SpringApplication.run(BasicUserRestApiSpingBootApplication.class, args);
        System.out.println("Server running.");
	}

}

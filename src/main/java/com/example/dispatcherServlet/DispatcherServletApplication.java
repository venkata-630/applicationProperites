package com.example.dispatcherServlet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import java.lang.module.Configuration;

import static org.springframework.boot.SpringApplication.run;

@SpringBootApplication

public class DispatcherServletApplication {

	public static void main(String[] args) {
		SpringApplication.run(DispatcherServletApplication.class, args);
	}
}
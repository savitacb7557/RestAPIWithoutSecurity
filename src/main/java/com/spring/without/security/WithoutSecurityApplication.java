package com.spring.without.security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

//this example is same as SpringBasciExampleWithRestAPI
/* by adding (exclude = {DataSourceAutoConfiguration.class}) to the SpringBootApplication annotation, it will tells to the Spring Boot to exclude DataSourceAutoConfiguration
so that it will not ask for database details if we not added in application.properties)*/

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class WithoutSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(WithoutSecurityApplication.class, args);
		System.out.println("welcome");//this will prints in console once the server is up
	}
}

package com.spring.without.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
	
	
	//in browser when we type http://localhost:portnum/endpoint
	//(here it is http://localhost:41407/welcome then it will prints Welcome to RESTAPI Spring application without spring security 
	
	
	@GetMapping("/welcome")
	public String sayWelcome() {
		return "Welcome to RESTAPI Spring application without spring security";
	}

}

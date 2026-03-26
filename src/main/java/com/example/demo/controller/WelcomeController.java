package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
	
	
	
	@GetMapping("/")
	public String getData()
	{
		System.out.println("SpringBootRestFulWebApplication.getMessage()1");
		return "Hello Hi ! This is spring boot";
	}


}

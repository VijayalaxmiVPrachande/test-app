package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
	
	
	@GetMapping("/welcome")
	public String welcome(){
		return "Welcome to my app";
	}

	@GetMapping("/version")
	public String getVersion(){
		return "Version 2.0";
	}

	
}

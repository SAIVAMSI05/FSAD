package com.klef.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController 
{
	@GetMapping("/")
	public String demo() 
	{
		return "Project Demo Page";
	}
	@GetMapping("/login")
	public String Login()
	{
		return "Login Page";
	}
	@GetMapping("test")
	public ResponseEntity<String> Test()
	{
		return ResponseEntity.status(200).body("Test Page");
	}
}

package com.example.demo.registorycontroller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.register.LoginRegister;
import com.example.demo.registoryservice.UserRegistryService;


@RestController
public class RegistoryController {
	
	@Autowired
	private UserRegistryService registryService;
	
	@GetMapping("/home")
	public String home() {
		
		return "home";

	}
	
	@GetMapping("/authneticathome")
	public String authneticathome() {
		return "authneticatHome";
	}

	@PostMapping("/signup")
	public String siginup(@RequestBody LoginRegister loginRegister) {
		return registryService.Registry(loginRegister);
	}
	
	
}

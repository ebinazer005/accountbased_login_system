package com.example.demo.admin;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.register.LoginRegister;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/admin")
public class AdminController {

	@Autowired
	private Adminservice adminservice;
	
	@PostMapping("adminsigin")
	public String adminSigin(@RequestBody LoginRegister loginRegister) {
		
		adminservice.AdminSigninService(loginRegister);
		
		return "admin singin success";
	}
	
}

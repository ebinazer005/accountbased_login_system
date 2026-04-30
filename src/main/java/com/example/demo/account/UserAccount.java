package com.example.demo.account;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.jwt.Jwtutill;
import com.example.demo.register.LoginRegister;
import com.example.demo.repo.Repo;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class UserAccount {
	
	@Autowired
	private Repo repo;
	
	@Autowired
	private Jwtutill jwtutill;

		@GetMapping("/myaccount")
		public LoginRegister accountDetails(HttpServletRequest request) {
			
			String header = request.getHeader("Authorization");
			
			if (header == null || !header.startsWith("Bearer ")) {
		        throw new RuntimeException("Missing or invalid Authorization header");
		    }
			String token=header.substring(7);
			String email = jwtutill.ExstractUserEmail(token);
			
			return repo.findByEmail(email);
			
		}
}

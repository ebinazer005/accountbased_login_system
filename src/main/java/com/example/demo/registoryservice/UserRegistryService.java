package com.example.demo.registoryservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder; 
import org.springframework.stereotype.Service;
import com.example.demo.register.LoginRegister;
import com.example.demo.repo.Repo;

import jakarta.transaction.Transactional;

@Service
public class UserRegistryService {
	
	@Autowired
	private Repo repo; 

	@Autowired
	private PasswordEncoder passwordEncoder;
		@Transactional
		public String Registry(LoginRegister loginRegister) {
			
			if(!loginRegister.getPassword().equals(loginRegister.getConfirmpassword())) {
				return "password not match";
			}
			else {
			
			loginRegister.setPassword(passwordEncoder.encode(loginRegister.getPassword()));
			loginRegister.setRole("USER");
			repo.save(loginRegister);
			return "save successfully";
			}
		}
}

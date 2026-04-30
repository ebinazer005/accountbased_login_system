package com.example.demo.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.register.LoginRegister;
import com.example.demo.repo.Repo;

@Service
public class Adminservice {

    private final PasswordEncoder passwordEncoder;

    Adminservice(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
	
	@Autowired
	private Repo repo;

	public String AdminSigninService(LoginRegister loginRegister) {
		
		if(!loginRegister.getPassword().equals(loginRegister.getConfirmpassword())) {
			return "password not match";
		}
		
		loginRegister.setPassword(passwordEncoder.encode(loginRegister.getPassword()));
		loginRegister.setRole("ADMIN");
		
		repo.save(loginRegister);
		
		return "Admin sigin success";
	}
}

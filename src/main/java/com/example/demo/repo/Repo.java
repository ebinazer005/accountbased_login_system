package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.demo.register.LoginRegister;

public interface Repo extends JpaRepository<LoginRegister, Long> {
	
	LoginRegister findByEmail(String email);
	LoginRegister findByName(String name);
	

}

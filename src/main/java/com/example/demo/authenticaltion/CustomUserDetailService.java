package com.example.demo.authenticaltion;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.register.LoginRegister;
import com.example.demo.repo.Repo;

@Component
public class CustomUserDetailService implements UserDetailsService {
	
	@Autowired
	private Repo repo;
	
	@Override
	public UserDetails loadUserByUsername(String email)throws UsernameNotFoundException{
		
		LoginRegister register = repo.findByEmail(email);
		
		if(register == null) {
			throw new  UsernameNotFoundException("user name not found "+ email);
		}
		return new User(register.getEmail() , register.getPassword(),
				Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + register.getRole().toUpperCase())));
		
	}

}

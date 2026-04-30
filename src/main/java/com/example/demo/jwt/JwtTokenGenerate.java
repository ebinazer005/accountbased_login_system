package com.example.demo.jwt;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.register.LoginRegister;

@RestController
public class JwtTokenGenerate {

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired 
	private Jwtutill jwtutill;
	
	@PostMapping("/jwtlogin")
	public ResponseEntity<Map<String, String>> login(@RequestBody LoginRegister loginRegister) {
		try {
			
			Authentication authentication = authenticationManager.authenticate(
					
			new UsernamePasswordAuthenticationToken(loginRegister.getEmail(), loginRegister.getPassword()));
			UserDetails userDetails = (UserDetails) authentication.getPrincipal();
			String token = jwtutill.generateToken(userDetails);

			return ResponseEntity.ok(Map.of("token", token));
			
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)	
					.body(Map.of("Error", "Invalid username or password"));
		}
		
	}
	
	
}

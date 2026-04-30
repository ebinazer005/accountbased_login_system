package com.example.demo.authenticaltion;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.jwt.JwtFilter;

@Configuration
@EnableWebSecurity
public class UserConfiguration {
	
	private final JwtFilter jwtFilter;

	public UserConfiguration(JwtFilter jwtFilter) {
	this.jwtFilter = jwtFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		http.authorizeHttpRequests(auth -> auth 
		.requestMatchers("/signup","/jwtlogin","/login").permitAll()
		.requestMatchers("/authneticathome").authenticated()
		.requestMatchers("/admin/**").hasRole("ADMIN")
		.requestMatchers("/USER/**").hasRole("USER")
		.anyRequest().permitAll()	
		)
//		.formLogin(form -> form .permitAll().defaultSuccessUrl("/home"))
		.csrf(csrf -> csrf.disable())
		.sessionManagement(sess ->
			sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		

		
		
		return http.build();
	}
	
//	@Bean 
//	public UserDetailsService userDetailsService() {
//		return new CustomUserDetailService();
//	}
//	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	    return config.getAuthenticationManager();
	}
}

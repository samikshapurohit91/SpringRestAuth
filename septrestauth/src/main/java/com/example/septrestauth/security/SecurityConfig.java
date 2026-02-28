package com.example.septrestauth.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		//we need to define the endpoints which should be restricted or permitted to all
		//csrf- cross site request forgery   -lambda expression (functional interface(Only one abstract method; anonymous function), to concise the code, 
		
		http.csrf(csrf-> csrf.disable()) 	
			.authorizeHttpRequests(
					
					request -> request.requestMatchers("/","/register").permitAll()  //anyone can access this requests
						.anyRequest().authenticated()
					
					).httpBasic(Customizer.withDefaults());
		
		return http.build();
					
		
	}
	
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}

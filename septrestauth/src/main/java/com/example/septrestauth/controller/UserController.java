package com.example.septrestauth.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.septrestauth.entity.User;
import com.example.septrestauth.repo.UserRepository;
import com.example.septrestauth.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserService userService;   //field based DI
	
	@Autowired
	UserRepository userRepository;
	
	@GetMapping("/")
	public String test() {
		return "Hello from Spring Rest Auth";
	}
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
		return userService.register(user);
		
		
	}
	
	@GetMapping("/getUsers")
	public List<User> getAllUsers(){
		return userService.getAllUser();
		
		
	}

}

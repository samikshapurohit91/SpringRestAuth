package com.example.septrestauth.service;

import java.util.List;

import com.example.septrestauth.entity.User;

public interface UserService {

	String register(User user);

	List<User> getAllUser();


	//List<User> getAllUsers();

}

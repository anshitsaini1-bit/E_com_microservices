package com.action.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.action.entity.User;
import com.action.serviceImpl.UserServiceImpl;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserServiceImpl impl;
	
	private static final Logger logger =
            LoggerFactory.getLogger(UserController.class);
	
	@PostMapping("/save")
public User userSave(@RequestBody User user) {
		 logger.info("API called: Create User with email: {}");
	return impl.userSave(user);
	
}
	
	@GetMapping("/get")
	Page<User> users(@RequestParam int page,@RequestParam int size){
		   logger.info("API called: Fetch users list with page={} and size={}");
		return impl.users(page, size);
	}
	
	@DeleteMapping("/delete/{id}")
	public void userDelete(@PathVariable  int id) {
		logger.warn("API called: Delete user with id={}", id);
		impl.userDelete(id);
	}
	
	@GetMapping("/getinfo/{id}")
	public User getAllInfoByUserId(@PathVariable  int id) {
		  logger.info("API called: Fetch complete user info for id={}", id);
		return impl.getAllInfoByUserId(id);
	}
	
	@PatchMapping("/update/{id}")
	public User userUpdate( @PathVariable int id,@RequestBody User user) {
		  logger.info("API called: Update user with id={}", id);
		return impl.userUpdate(id, user);
		
	}
	
	@GetMapping("/get/{id}")
	public User findById( @PathVariable int id) {
		  logger.info("API called: Fetch user by id={}", id);
		return impl.findById(id);
	}
	
}

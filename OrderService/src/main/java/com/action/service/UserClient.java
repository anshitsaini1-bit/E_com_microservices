package com.action.service;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.action.entity.User;

@FeignClient(name="UserService")
public interface UserClient {
	
	@GetMapping("/user/get/{id}")
	public User findById(@PathVariable int id);

}

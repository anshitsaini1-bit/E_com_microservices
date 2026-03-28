package com.action.service;

import org.springframework.data.domain.Page;

import com.action.entity.User;

public interface UserService {

	public User userSave(User user);
	
	Page<User> users(int page, int size);
	
	public void userDelete(int id);
	
	public User userUpdate(int id, User user);
	
	public User findById(int id);
	
	// this is when i put user id then i getallinformation regarding this id
	//how many orders for this id and what product are they
	public User getAllInfoByUserId(int id);
	

}

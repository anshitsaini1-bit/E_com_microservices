package com.action.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.action.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{

	User findByEmail(String email);

    User findByNumber(String number); // optional (for normal login)
	
}

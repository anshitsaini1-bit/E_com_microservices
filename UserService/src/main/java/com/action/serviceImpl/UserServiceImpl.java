package com.action.serviceImpl;

import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.action.entity.Order;
import com.action.entity.Product;

import com.action.entity.User;
import com.action.exception.UserNotFoundException;
import com.action.repository.UserRepo;
import com.action.service.OrderClient;
import com.action.service.ProductClient;
import com.action.service.UserService;


@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepo userRepo;
	
	@Autowired
	OrderClient oc;
	
	@Autowired
	ProductClient pc;
	
	private static final Logger logger =
            LoggerFactory.getLogger(UserServiceImpl.class);
	

	public UserServiceImpl(UserRepo userRepo, OrderClient oc, ProductClient pc) {
		super();
		this.userRepo = userRepo;
		this.oc = oc;
		this.pc = pc;
		
	}

	
	@Override
	public User userSave(User user) {

		logger.info("User registration started : {}");
	   
	    logger.info("User registered successfully with ID: {}");
	 
	  return userRepo.save(user);
	}

	@Override
	public Page<User> users(int page, int size) {
		
		logger.info("Fetching users list with page: {} and size: {}", page, size);
		
	  PageRequest pageable = PageRequest.of(page, size);
	
	 logger.info("Total users fetched: {}");
	 
	 return userRepo.findAll(pageable);
	}


	@Override
	public User userUpdate(int id, User user) {
		
		logger.info("Updating user with ID: {}", id);
		
User existingUser = userRepo.findById(id).orElseThrow(()
		-> new  UserNotFoundException("User not found with id " + id));


            if (user.getEmail() != null) {
           existingUser.setEmail(user.getEmail());
               }

              if (user.getNumber() != null) {
               existingUser.setNumber(user.getNumber());
               }
		
		 logger.info("User updated successfully with ID: {}", id);
		 
		return userRepo.save(existingUser);
	}

	@Override
	public void userDelete(int id) {
		
		logger.warn("Deleting user with ID: {}", id);
		 userRepo.deleteById(id);	
		 logger.info("User deleted successfully with ID: {}", id);
	}

	@Override
	public User findById(int id) {
		
		 logger.info("Fetching user by ID: {}", id);
		
         return userRepo.findById(id).orElseThrow(()
		->new UserNotFoundException("User not found with id " + id));
	}

	@Override
	public User getAllInfoByUserId(int id) {
		
		logger.info("Fetching complete user information for userId: {}", id);
		
		User user = userRepo.findById(id).orElseThrow(()-> new  UserNotFoundException("User not found with id " + id));
		List<Order> existingorders = oc.findByUserId(id);
		List<Order> exo = existingorders.stream().map((existingorder)->{
			Product p = pc.findByProductId(existingorder.getProductId());
			existingorder.setProductname(p.getName());
			return existingorder;
		}).toList();
		
		user.setOrders(exo);
		logger.info("User complete information fetched successfully for userId: {}", id);

			 return user;
	}
	
}

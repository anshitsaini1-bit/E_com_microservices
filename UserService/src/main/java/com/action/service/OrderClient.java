package com.action.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.action.entity.Order;

@FeignClient(name="OrderService")
public interface OrderClient {

	

	@GetMapping("/order/find/user/{userId}")
	   public List<Order> findByUserId(@PathVariable int userId);
	        
	}
	



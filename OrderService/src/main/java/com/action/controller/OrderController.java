package com.action.controller;

import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.action.DTO.OrderResponse;
import com.action.entity.Order;
import com.action.serviceImpl.OrderSerImpl;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	OrderSerImpl impl;
	
	private static final Logger logger =
            LoggerFactory.getLogger(OrderController.class);
	
	@PostMapping("/save")
	public Order saveOrder(
	@RequestBody Order order,
	@RequestHeader("userId") Integer userId){

	if(order.getUserId() != userId){
	throw new RuntimeException("You cannot create order for another user");
	}

	return impl.saveOrder(order);
	}
	
	
    
@DeleteMapping("/delete/{id}")
   public void deleteOrder(@PathVariable int id) {
	logger.warn("API called: Delete order with id={}", id);
	   impl.deleteOrder(id);
   }
	
@GetMapping("/find/user/{userId}")
   public List<Order> findByUserId(@PathVariable int userId){
	 logger.info("API called: Fetch UserId by id={}", userId);
          return impl.findByUserId(userId);
}

 @GetMapping("/find/product/{productId}")
  List<Order> findByProductId(@PathVariable int productId){
	 logger.info("API called: Fetch product by id={}", productId);
	 System.out.println(productId);
	return impl.findByProductId(productId);
  }
 
@GetMapping("/find/{id}")
      public OrderResponse findByOrderId(@PathVariable int id) {
	 logger.info("API called: Fetch order by id={}", id);
	return impl.findByOrderId(id);
}

// @GetMapping("/find/{id}")
// public Order findByOrderId(@PathVariable int id) {
//	
//	 return impl.findByOrderId(id);
//	 
// }

}
package com.action.service;

import com.action.DTO.OrderResponse;

import com.action.entity.Order;

public interface OrderService {


    public Order saveOrder(Order order);
    
   public void deleteOrder(int id);
    
   public OrderResponse findByOrderId(int id);
   
  // public Order findByOrderId(int id);
     
	
}

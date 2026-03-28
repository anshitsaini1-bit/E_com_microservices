package com.action.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.action.DTO.OrderResponse;
import com.action.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Integer>{

	    List<Order> findByUserId(int userId);

	    List<Order> findByProductId(int productId);
}

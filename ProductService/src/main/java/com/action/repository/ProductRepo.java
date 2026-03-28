package com.action.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.action.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{
	
	

}

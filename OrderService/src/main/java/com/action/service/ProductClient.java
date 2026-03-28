package com.action.service;

import org.springframework.cloud.openfeign.FeignClient;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.action.entity.Product;

@FeignClient(name="ProductService")
public interface ProductClient {

	
	@GetMapping("/product/find/{id}")
    public Product findByProductId(@PathVariable int id);
		
		
}

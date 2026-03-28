package com.action.controller;

import org.slf4j.Logger;


import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.action.entity.Product;
import com.action.serviceImpl.ProductSerImpl;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductSerImpl impl;

	private static final Logger logger =
            LoggerFactory.getLogger(ProductController.class);
	
	
	@PostMapping("/save")
public Product saveProduct(@RequestBody Product product) {
		 logger.info("API called: Create Product: {}");
	return impl.saveProduct(product);
}
	  
	@PatchMapping("/update/{id}")
	public Product updateProduct(@PathVariable int id,@RequestBody Product product) {
	    	  logger.info("API called: Product update with id={}", id);
		return impl.updateProduct(id, product);
	}
	  
	@GetMapping("/get")
	Page<Product>  products(@RequestParam int page, @RequestParam int size){
		logger.info("API called: Fetch  list with page={} and size={}");
		return impl.products(page, size);
	}
	   
	@GetMapping("/find/{id}")
	public Product findByProductId(@PathVariable int id){
		 logger.info("API called: Fetch product by id={}", id);
		return impl.findByProductId(id);
		
	}
}

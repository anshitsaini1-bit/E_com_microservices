package com.action.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.action.entity.Product;

public interface ProductService {

	
	public Product saveProduct(Product product);
	
	public Product updateProduct(int id, Product product);
	
	 Page<Product>  products(int page, int size);
	
	public List<Product> allproducts();
	
	public Product findByProductId(int id);
	
}

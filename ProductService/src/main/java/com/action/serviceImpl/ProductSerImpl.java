package com.action.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.action.entity.Product;
import com.action.exception.ProductNotFoundException;
import com.action.pdf.ProductPdfGenerator;
import com.action.repository.ProductRepo;
import com.action.service.ProductService;

@Service
public class ProductSerImpl implements ProductService{

	@Autowired
	ProductRepo repo;
	
	private static final Logger logger =
            LoggerFactory.getLogger(ProductSerImpl.class);
	
	@Override
	public Product saveProduct(Product product) {
		
		logger.info("Product registration successfully : {}");
		
		return repo.save(product);
	}

	@Override
	public Product updateProduct(int id, Product product) {
		logger.info("Updating product with ID: {}", id);
		
	Product existingproduct = repo.findById(id).orElseThrow(()-> 
	new ProductNotFoundException("Product not Found"));
		
	if(product.getStock()!=null) {
		existingproduct.setStock(product.getStock());
	}
	
	 logger.info("Product updated successfully with ID: {}", id);
	return repo.save(existingproduct);
	}

	@Override
	public Page<Product> products(int page, int size) {
		logger.info("Fetching product list with page: {} and size: {}", page, size);
		PageRequest pageable= PageRequest.of(page, size);
		 logger.info("Total products fetched: {}");
		return repo.findAll(pageable); }

	@Override
	@Scheduled(cron="0 55 16 * * ?" )
	public List<Product> allproducts() {
		
		 logger.info("Scheduled job started: Fetching all products");

	        try {

	            List<Product> products = repo.findAll();

	            logger.info("Total products fetched: {}", products.size());

	            logger.info("Generating PDF report for products");

	            ProductPdfGenerator.generateProductReport(products);

	            logger.info("PDF report generated successfully");

	            return products;

	        } catch (Exception e) {

	            logger.error("Error occurred while fetching products or generating PDF", e);
	            throw e;
	        }
	}
	public  Product findByProductId(int id){
		logger.info("Fetching product with ID: {}", id);
		return repo.findById(id).orElseThrow(()
				-> new ProductNotFoundException("Product not Found"));
	}
}

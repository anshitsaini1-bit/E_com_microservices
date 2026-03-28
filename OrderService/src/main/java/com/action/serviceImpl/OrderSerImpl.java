package com.action.serviceImpl;

import java.util.List;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.action.DTO.OrderResponse;
import com.action.entity.Order;
import com.action.entity.Product;
import com.action.entity.User;

import com.action.repository.OrderRepo;
import com.action.service.OrderService;
import com.action.service.ProductClient;
import com.action.service.UserClient;

@Service
public class OrderSerImpl implements OrderService{
	
	@Autowired
	OrderRepo repo;
	
	@Autowired
	ProductClient pc;
	
	@Autowired
	UserClient uc;
	
	private static final Logger logger =
            LoggerFactory.getLogger(OrderSerImpl.class);
	


	public OrderSerImpl(OrderRepo repo, ProductClient pc, UserClient uc) {
		super();
		this.repo = repo;
		this.pc = pc;
		this.uc = uc;
	}

	@Override
	public Order saveOrder(Order order) {
		
		   logger.info("Starting order creation for productId: {}", order.getProductId());
		   
	       int pi = order.getProductId();
	       
		 Product existingproduct = pc.findByProductId(pi);
		 logger.debug("Product fetched from ProductService: {}", existingproduct.getName());

		double price=existingproduct.getPrice();
		 double amount=order.getQuantity()*price;
		 order.setTotalAmount(amount);
		   logger.info("Calculated total amount: {}", amount);
		   logger.info("Order saved successfully with orderId: {}", order.getId());

		return repo.save(order);
	}

	@Override
	public void deleteOrder(int id) {
		 logger.warn("Deleting order with id: {}", id);

	repo.deleteById(id);
	logger.info("Order deleted successfully with id: {}", id);
		
	}

	 public List<Order> findByUserId(int userId){
		 
		 logger.info("Fetching orders for userId: {}", userId);
		 
		  List<Order> orders = repo.findByUserId(userId);
		  
 logger.info("Total orders found for userId {} : {}", userId, orders.size());
		 
		  return orders;
		  
	  }

	   public  List<Order> findByProductId(int productId){
	    	return repo.findByProductId(productId);
	    }

	   @Override
	   public OrderResponse findByOrderId(int id) {
		
	     logger.info("Fetching order details for orderId: {}", id);
	    
		   Order exorder = repo.findById(id).get();
		   
		   OrderResponse outt = new OrderResponse();

	     outt.setId(exorder.getId());
		 outt.setOrderDate(exorder.getOrderDate());
		 outt.setProductId(exorder.getProductId());
	     outt.setQuantity(exorder.getQuantity());		
	     outt.setStatus(exorder.getStatus());
	     outt.setTotalAmount(exorder.getTotalAmount());
	   
	   
		  int epi = outt.getProductId();
		  
          int eui = exorder.getUserId();
        
	    logger.debug("Calling ProductService for productId: {}", epi);
	      Product existingproduct = pc.findByProductId(epi);
	      logger.debug("Calling UserService for userId: {}", eui);
	    User existinguser = uc.findById(eui);

	     outt.setProduct(existingproduct);
	     outt.setUser(existinguser);
	     logger.info("Order details fetched successfully for orderId: {}");
		  return outt;
		      
		   
	   }
	

}
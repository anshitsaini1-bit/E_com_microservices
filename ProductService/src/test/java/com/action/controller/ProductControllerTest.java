package com.action.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.action.entity.Product;

import com.action.serviceImpl.ProductSerImpl;
import com.fasterxml.jackson.databind.ObjectMapper;


@WebMvcTest(ProductController.class)
class ProductControllerTest {

	@Autowired
	private MockMvc mockmvc;
	
	@MockitoBean
	ProductSerImpl productSerImpl;
	
	 ObjectMapper mapper = new ObjectMapper();
	
	@Test
	void testSaveProduct() throws Exception {
	Product product=new Product();
	product.setId(1);
		product.setName("phone");
		when(productSerImpl.saveProduct(product)).thenReturn(product);
		
		mockmvc.perform(post("/product/save")
				.contentType("application/json")
				.content(mapper.writeValueAsString(product)))
		        .andExpect(status().isOk());
		
		
	}

	@Test
	void testUpdateProduct() throws Exception {
		Product product=new Product();
		product.setId(1);
			product.setName("phone");
			when(productSerImpl.updateProduct(1, product)).thenReturn(product);
			mockmvc.perform(put("/product/update/1")
					.contentType("application/json")
					.content(mapper.writeValueAsString(product)))
			        .andExpect(status().isOk());
			
	}

	@Test
	void testProducts() throws Exception{

		Product product=new Product();
		product.setId(1);
		product.setName("ram");

        when(productSerImpl.products(0,2))
                .thenReturn(new PageImpl<>(List.of(product)));

        mockmvc.perform(get("/product/get?page=0&size=2"))
                .andExpect(status().isOk());
		
	}

	@Test
	void testFindByProductId() throws Exception{
		Product product=new Product();
		product.setId(1);
		product.setName("Ram");
		
		when(productSerImpl.findByProductId(1)).thenReturn(product);
		
		mockmvc.perform(get("/product/find/1"))
        .andExpect(status().isOk());

	}

}

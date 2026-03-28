package com.action.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import com.action.entity.Product;

@ExtendWith(MockitoExtension.class)
class ProductClientTest {

    @Mock
    ProductClient productClient;

    @Test
    void testFindByProductId() {

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(50000.0);

        when(productClient.findByProductId(1)).thenReturn(product);

        Product result = productClient.findByProductId(1);

        assertEquals("Laptop", result.getName());
        assertEquals(50000.0, result.getPrice());
    }
}
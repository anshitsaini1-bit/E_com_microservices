package com.action.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import com.action.entity.Product;
import com.action.repository.ProductRepo;

@ExtendWith(MockitoExtension.class)
class ProductSerImplTest {

    @Mock
    ProductRepo productRepo;

    @InjectMocks
    ProductSerImpl productSerImpl;

    @Test
    void testSaveProduct() {

        Product product = new Product();
        product.setName("Laptop");
        product.setStock(10);

        when(productRepo.save(product)).thenReturn(product);

        Product savedProduct = productSerImpl.saveProduct(product);

        assertEquals("Laptop", savedProduct.getName());
        verify(productRepo, times(1)).save(product);
    }


    @Test
    void testUpdateProduct() {

        Product existing = new Product();
        existing.setId(1);
        existing.setPrice((double) 20000);
        existing.setStock(5);

        Product updatedData = new Product();
        updatedData.setPrice((double) 25000);
        updatedData.setStock(8);

        when(productRepo.findById(1)).thenReturn(Optional.of(existing));
        when(productRepo.save(existing)).thenReturn(existing);

        Product result = productSerImpl.updateProduct(1, updatedData);

        assertEquals(25000, result.getPrice());
        assertEquals(8, result.getStock());

        verify(productRepo).findById(1);
        verify(productRepo).save(existing);
    }


    @Test
    void testProducts() {

        Product p1 = new Product();
        p1.setName("Phone");

        List<Product> list = Arrays.asList(p1);

        Page<Product> page = new PageImpl<>(list);

        when(productRepo.findAll(any(org.springframework.data.domain.Pageable.class)))
                .thenReturn(page);

        Page<Product> result = productSerImpl.products(0, 5);

        assertEquals(1, result.getContent().size());

        verify(productRepo).findAll(any(org.springframework.data.domain.Pageable.class));
    }

    @Test
    void testAllproducts() {

        Product p1 = new Product();
        p1.setName("Tablet");

        List<Product> list = Arrays.asList(p1);

        when(productRepo.findAll()).thenReturn(list);

        List<Product> result = productSerImpl.allproducts();

        assertEquals(1, result.size());
        verify(productRepo).findAll();
    }


    @Test
    void testFindByProductId() {

        Product product = new Product();
        product.setId(1);
        product.setName("Camera");

        when(productRepo.findById(1)).thenReturn(Optional.of(product));

        Product result = productSerImpl.findByProductId(1);

        assertEquals("Camera", result.getName());
        verify(productRepo).findById(1);
    }
}
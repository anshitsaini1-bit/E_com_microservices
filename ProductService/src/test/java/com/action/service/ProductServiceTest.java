package com.action.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.action.entity.Product;
import com.action.repository.ProductRepo;

@DataJpaTest
class ProductServiceTest {

    @Autowired
    ProductRepo productrepo;

    @Test
    void testSaveProduct() {

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice((double) 50000);
        product.setStock(10);

        Product savedProduct = productrepo.save(product);

        assertThat(savedProduct.getId()).isNotNull();
        assertThat(savedProduct.getName()).isEqualTo("Laptop");
    }


    @Test
    void testUpdateProduct() {

        Product product = new Product();
        product.setName("Phone");
        product.setPrice((double) 20000);
        product.setStock(5);

        Product saved = productrepo.save(product);

        saved.setPrice((double) 25000);
        Product updated = productrepo.save(saved);

        assertThat(updated.getPrice()).isEqualTo(25000);
    }


    @Test
    void testProducts() {

        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setPrice((double) 50000);
        p1.setStock(10);

        Product p2 = new Product();
        p2.setName("Phone");
        p2.setPrice((double) 20000);
        p2.setStock(5);

        productrepo.save(p1);
        productrepo.save(p2);

        List<Product> list = productrepo.findAll();

        assertThat(list.size()).isGreaterThan(0);
    }


    @Test
    void testAllproducts() {

        Product p1 = new Product();
        p1.setName("Tablet");
        p1.setPrice((double) 15000);
        p1.setStock(7);

        productrepo.save(p1);

        List<Product> products = productrepo.findAll();

        assertThat(products).isNotEmpty();
    }


    @Test
    void testFindByProductId() {

        Product product = new Product();
        product.setName("Camera");
        product.setPrice((double) 30000);
        product.setStock(3);

        Product saved = productrepo.save(product);

        Optional<Product> found = productrepo.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Camera");
    }
}
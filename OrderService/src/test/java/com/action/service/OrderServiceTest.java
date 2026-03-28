package com.action.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.action.DTO.OrderResponse;
import com.action.entity.Order;
import com.action.entity.Product;
import com.action.entity.User;
import com.action.repository.OrderRepo;
import com.action.serviceImpl.OrderSerImpl;

@DataJpaTest
@Import(OrderSerImpl.class)
class OrderServiceTest {

    @Autowired
    OrderSerImpl service;

    @Autowired
    OrderRepo repo;

    @MockitoBean
    ProductClient pc;

    @MockitoBean
    UserClient uc;

    @Test
    void testSaveOrder() {

        Order order = new Order();
        order.setProductId(1);
        order.setQuantity(2);

        Product product = new Product();
        product.setPrice(100.0);

        when(pc.findByProductId(1)).thenReturn(product);

        Order saved = service.saveOrder(order);

        assertEquals(200.0, saved.getTotalAmount());
    }

    @Test
    void testDeleteOrder() {

        Order order = new Order();
        order.setProductId(2);
        order.setUserId(1);
        order.setQuantity(1);
        order.setTotalAmount(50.0);

        Order saved = repo.save(order);

        service.deleteOrder(saved.getId());

        Optional<Order> result = repo.findById(saved.getId());

        assertEquals(false, result.isPresent());
    }

//    @Test
//    void testFindByOrderId() {
//
//        Order order = new Order();
//        order.setProductId(10);
//        order.setUserId(20);
//        order.setQuantity(1);
//        order.setTotalAmount(500.0);
//
//        Order saved = repo.save(order);
//
//        Product product = new Product();
//        product.setName("Laptop");
//        product.setPrice(500.0);
//
//        User user = new User();
//        user.setName("Rahul");
//
//        when(pc.findByProductId(10)).thenReturn(product);
//        when(uc.findById(20)).thenReturn(user);
//
//        OrderResponse response = service.findByOrderId(saved.getId());
//
//        assertEquals("Laptop", response.getProduct().getName());
//        assertEquals("Rahul", response.getUser().getName());
//    }
}
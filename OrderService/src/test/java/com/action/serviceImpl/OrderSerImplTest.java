package com.action.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.action.DTO.OrderResponse;
import com.action.entity.Order;
import com.action.entity.Product;
import com.action.entity.User;
import com.action.repository.OrderRepo;
import com.action.service.ProductClient;
import com.action.service.UserClient;

@ExtendWith(MockitoExtension.class)
class OrderSerImplTest {

    @Mock
    OrderRepo repo;

    @Mock
    ProductClient pc;

    @Mock
    UserClient uc;

    @InjectMocks
    OrderSerImpl service;

    Order order;

    @BeforeEach
    void setUp() {
        order = new Order();
        order.setId(1);
        order.setProductId(10);
        order.setUserId(20);
        order.setQuantity(2);
        order.setTotalAmount(0);
    }

    @Test
    void testSaveOrder() {

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(500.0);

        when(pc.findByProductId(10)).thenReturn(product);
        when(repo.save(order)).thenReturn(order);

        Order result = service.saveOrder(order);

        assertEquals(1000.0, result.getTotalAmount());
        verify(repo).save(order);
    }

    @Test
    void testDeleteOrder() {

        service.deleteOrder(1);

        verify(repo, times(1)).deleteById(1);
    }

    @Test
    void testFindByUserId() {

        List<Order> orders = Arrays.asList(order);

        when(repo.findByUserId(20)).thenReturn(orders);

        List<Order> result = service.findByUserId(20);

        assertEquals(1, result.size());
        verify(repo).findByUserId(20);
    }

    @Test
    void testFindByProductId() {

        List<Order> orders = Arrays.asList(order);

        when(repo.findByProductId(10)).thenReturn(orders);

        List<Order> result = service.findByProductId(10);

        assertEquals(1, result.size());
        verify(repo).findByProductId(10);
    }

  //  @Test
//    void testFindByOrderId() {
//
//        Product product = new Product();
//        product.setName("Laptop");
//        product.setPrice(500.0);
//
//        User user = new User();
//        user.setName("Rahul");
//
//        when(repo.findById(1)).thenReturn(Optional.of(order));
//        when(pc.findByProductId(10)).thenReturn(product);
//        when(uc.findById(20)).thenReturn(user);
//
//        OrderResponse response = service.findByOrderId(1);
//
//        assertEquals("Laptop", response.getProduct().getName());
//        assertEquals("Rahul", response.getUser().getName());
//    }
}
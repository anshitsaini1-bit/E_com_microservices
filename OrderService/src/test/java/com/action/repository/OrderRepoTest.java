package com.action.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.action.entity.Order;

@DataJpaTest
class OrderRepoTest {

    @Autowired
    OrderRepo orderRepo;

    @Test
    void testFindByUserId() {

        Order order1 = new Order();
        order1.setUserId(1);
        order1.setProductId(10);
        order1.setQuantity(2);

        Order order2 = new Order();
        order2.setUserId(1);
        order2.setProductId(20);
        order2.setQuantity(3);

        orderRepo.save(order1);
        orderRepo.save(order2);

        List<Order> orders = orderRepo.findByUserId(1);

        assertThat(orders).isNotEmpty();
        assertThat(orders.size()).isEqualTo(2);
    }

    @Test
    void testFindByProductId() {

        Order order1 = new Order();
        order1.setUserId(2);
        order1.setProductId(100);
        order1.setQuantity(1);

        Order order2 = new Order();
        order2.setUserId(3);
        order2.setProductId(100);
        order2.setQuantity(5);

        orderRepo.save(order1);
        orderRepo.save(order2);

        List<Order> orders = orderRepo.findByProductId(100);

        assertThat(orders).isNotEmpty();
        assertThat(orders.size()).isEqualTo(2);
    }
}
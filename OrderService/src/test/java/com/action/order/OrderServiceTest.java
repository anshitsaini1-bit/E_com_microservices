package com.action.order;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.action.entity.Order;
import com.action.repository.OrderRepo;

@DataJpaTest
class OrderRepoTest {

    @Autowired
    OrderRepo repo;

    @Test
    void testSaveOrder() {

        Order order = new Order();
        order.setUserId(1);
        order.setProductId(10);
        order.setQuantity(2);
        order.setTotalAmount(500.0);

        Order savedOrder = repo.save(order);

        assertThat(savedOrder.getId()).isNotNull();
        assertThat(savedOrder.getUserId()).isEqualTo(1);
    }

    @Test
    void testDeleteOrder() {

        Order order = new Order();
        order.setUserId(2);
        order.setProductId(20);
        order.setQuantity(1);
        order.setTotalAmount(200.0);

        Order saved = repo.save(order);

        repo.deleteById(saved.getId());

        Optional<Order> result = repo.findById(saved.getId());

        assertThat(result).isEmpty();
    }

    @Test
    void testFindByOrderId() {

        Order order = new Order();
        order.setUserId(3);
        order.setProductId(30);
        order.setQuantity(4);
        order.setTotalAmount(1000.0);

        Order saved = repo.save(order);

        Optional<Order> result = repo.findById(saved.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getProductId()).isEqualTo(30);
    }
}

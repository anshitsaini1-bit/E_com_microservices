package com.action.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.action.DTO.OrderResponse;
import com.action.entity.Order;
import com.action.serviceImpl.OrderSerImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    OrderSerImpl impl;

    @InjectMocks
    OrderController controller;

    MockMvc mockMvc;

    ObjectMapper mapper = new ObjectMapper();

    // SAVE ORDER
    @Test
    void testSaveOrder() throws Exception {

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Order order = new Order();
        order.setProductId(1);
        order.setQuantity(2);

        when(impl.saveOrder(any(Order.class))).thenReturn(order);

        mockMvc.perform(post("/order/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(order)))
                .andExpect(status().isOk());
    }

    // DELETE ORDER
    @Test
    void testDeleteOrder() throws Exception {

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(delete("/order/delete/1"))
                .andExpect(status().isOk());
    }

    // FIND BY USER ID
    @Test
    void testFindByUserId() throws Exception {

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Order order = new Order();
        order.setUserId(1);

        when(impl.findByUserId(1)).thenReturn(List.of(order));

        mockMvc.perform(get("/order/find/user/1"))
                .andExpect(status().isOk());
    }

    // FIND BY PRODUCT ID
    @Test
    void testFindByProductId() throws Exception {

        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Order order = new Order();
        order.setProductId(5);

        when(impl.findByProductId(5)).thenReturn(List.of(order));

        mockMvc.perform(get("/order/find/product/5"))
                .andExpect(status().isOk());
    }

    // FIND ORDER BY ID
//    @Test
//    void testFindByOrderId() throws Exception {
//
//        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
//
//        OrderResponse response = new OrderResponse();
//        response.setId(1);
//
//        when(impl.findByOrderId(1)).thenReturn(response);
//
//        mockMvc.perform(get("/order/find/1"))
//                .andExpect(status().isOk());
//    }
}
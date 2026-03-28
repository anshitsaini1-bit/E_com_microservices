package com.action.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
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

import com.action.entity.User;
import com.action.serviceImpl.UserServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UserServiceImpl impl;

    ObjectMapper mapper = new ObjectMapper();

    @Test
    void testUserSave() throws Exception {

        User user = new User();
        user.setId(1);
        user.setName("Ram");

        when(impl.userSave(user)).thenReturn(user);

        mockMvc.perform(post("/user/save")
                .contentType("application/json")
                .content(mapper.writeValueAsString(user)))
                .andExpect(status().isOk());
    }

    @Test
    void testUsers() throws Exception {

        User user = new User();
        user.setId(1);
        user.setName("Ram");

        when(impl.users(0,2))
                .thenReturn(new PageImpl<>(List.of(user)));

        mockMvc.perform(get("/user/get?page=0&size=2"))
                .andExpect(status().isOk());
    }

    @Test
    void testUserDelete() throws Exception {

        mockMvc.perform(delete("/user/delete/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAllInfoByUserId() throws Exception {

        User user = new User();
        user.setId(1);
        user.setName("Ram");

        when(impl.getAllInfoByUserId(1)).thenReturn(user);

        mockMvc.perform(get("/user/getinfo/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testUserUpdate() throws Exception {

        User user = new User();
        user.setId(1);
        user.setName("Rama");

        when(impl.userUpdate(1,user)).thenReturn(user);

        mockMvc.perform(put("/user/update/1")
                .contentType("application/json")
                .content(mapper.writeValueAsString(user)))
                .andExpect(status().isOk());
    }

    @Test
    void testFindById() throws Exception {

        User user = new User();
        user.setId(1);
        user.setName("Ram");

        when(impl.findById(1)).thenReturn(user);

        mockMvc.perform(get("/user/get/1"))
                .andExpect(status().isOk());
    }
}
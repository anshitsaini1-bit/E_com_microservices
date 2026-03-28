package com.action.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.action.entity.User;

@ExtendWith(MockitoExtension.class)
class UserClientTest {

    @Mock
    UserClient userClient;

    @Test
    void testFindById() {

        User user = new User();
        user.setName("Rahul");

        when(userClient.findById(1)).thenReturn(user);

        User result = userClient.findById(1);

        assertEquals("Rahul", result.getName());
    }
}
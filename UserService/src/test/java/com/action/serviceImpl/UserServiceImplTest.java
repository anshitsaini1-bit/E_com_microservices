package com.action.serviceImpl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.action.entity.Order;
import com.action.entity.Product;
import com.action.entity.User;
import com.action.repository.UserRepo;
import com.action.service.OrderClient;
import com.action.service.ProductClient;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    UserRepo userRepo;

    @Mock
    OrderClient oc;

    @Mock
    ProductClient pc;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserServiceImpl userServiceImpl;

    // SAVE USER
    @Test
    void testUserSave() {

        User user = new User();
        user.setName("Ram");
        user.setPassword("Ram@12345");

        when(passwordEncoder.encode("Ram@12345")).thenReturn("encodedPassword");
        when(userRepo.save(any(User.class))).thenReturn(user);

        User saved = userServiceImpl.userSave(user);

        assertThat(saved).isNotNull();
        assertThat(saved.getRole()).isEqualTo("USER");

        verify(passwordEncoder).encode("Ram@12345");
        verify(userRepo).save(user);
    }

    // GET USERS WITH PAGINATION
    @Test
    void testUsers() {

        User user = new User();
        user.setName("Ram");

        Page<User> page = new PageImpl<>(List.of(user));

        when(userRepo.findAll(any(Pageable.class))).thenReturn(page);

        Page<User> result = userServiceImpl.users(0, 2);

        assertThat(result.getContent().size()).isEqualTo(1);

        verify(userRepo).findAll(any(Pageable.class));
    }

    // UPDATE USER
    @Test
    void testUserUpdate() {

        User existing = new User();
        existing.setId(1);
        existing.setEmail("old@gmail.com");

        User update = new User();
        update.setEmail("new@gmail.com");
        update.setNumber("9999999999");
        update.setPassword("abc123");

        when(userRepo.findById(1)).thenReturn(Optional.of(existing));
        when(passwordEncoder.encode("abc123")).thenReturn("encoded");
        when(userRepo.save(existing)).thenReturn(existing);

        User updated = userServiceImpl.userUpdate(1, update);

        assertThat(updated.getEmail()).isEqualTo("new@gmail.com");

        verify(userRepo).findById(1);
        verify(userRepo).save(existing);
    }

    // GET USER COMPLETE INFO
    @Test
    void testGetAllInfoByUserId() {

        User user = new User();
        user.setId(1);

        Order order = new Order();
        order.setProductId(10);

        Product product = new Product();
        product.setName("Laptop");

        when(userRepo.findById(1)).thenReturn(Optional.of(user));
        when(oc.findByUserId(1)).thenReturn(List.of(order));
        when(pc.findByProductId(10)).thenReturn(product);

        User result = userServiceImpl.getAllInfoByUserId(1);

        assertThat(result.getOrders()).isNotNull();
        assertThat(result.getOrders().get(0).getProductname()).isEqualTo("Laptop");

        verify(userRepo).findById(1);
        verify(oc).findByUserId(1);
        verify(pc).findByProductId(10);
    }

    // DELETE USER
    @Test
    void testUserDelete() {

        userServiceImpl.userDelete(1);

        verify(userRepo).deleteById(1);
    }

    // FIND USER BY ID
    @Test
    void testFindById() {

        User user = new User();
        user.setId(1);
        user.setName("Ram");

        when(userRepo.findById(1)).thenReturn(Optional.of(user));

        User result = userServiceImpl.findById(1);

        assertThat(result.getName()).isEqualTo("Ram");

        verify(userRepo).findById(1);
    }
}
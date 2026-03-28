package com.action.service;

import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.action.entity.User;
import com.action.repository.UserRepo;

@DataJpaTest
class UserServiceTest {

	@Autowired
	UserRepo userRepo;
	
	@Test
	void testUserSave() {

       User user=new User();
     
	    user.setName("Ram");
	    user.setNumber("1234567899");
	    user.setEmail("Ram@gmail.com");
	     user.setPassword("Ram@12345");
	     userRepo.save(user);
	     
	     assertThat(user.getName()).isEqualTo("Ram");
	}

	@Test
	void testUsers() {
		  User user = new User();
		    user.setName("Ram");
		    user.setNumber("1234567899");
		    user.setEmail("Ram@gmail.com");
		    user.setPassword("Ram@12345");
		    userRepo.save(user);

		    Page<User> firstPage = userRepo.findAll(PageRequest.of(0, 2));
		    assertThat(firstPage.getContent()).hasSize(1);  
	}

	@Test
	void testUserDelete() {
		   User user=new User();
		    user.setName("Ram");
		    user.setNumber("1234567899");
		    user.setEmail("Ram@gmail.com");
		     user.setPassword("Ram@12345");
		    User savedata = userRepo.save(user);
		     
		     userRepo.delete(savedata);
		   Optional<User> deleted = userRepo.findById(savedata.getId());
		   assertThat(deleted).isEmpty();

	}

	@Test
	void testGetAllInfoByUserId() {
		 User user = new User();
		    user.setName("Ram");
		    user.setNumber("1234567899");
		    user.setEmail("Ram@gmail.com");
		    user.setPassword("Ram@12345");
		    User savedUser = userRepo.save(user);

		    Optional<User> found = userRepo.findById(savedUser.getId());
		    assertThat(found.get().getName()).isEqualTo("Ram");
	}

	@Test
	void testUserUpdate() {
		
		 User user=new User();
		    user.setName("Ram");
		    user.setNumber("1234567899");
		    user.setEmail("Ram@gmail.com");
		     user.setPassword("Ram@12345");
		    User savedata = userRepo.save(user);
		    
		    User userupd=new User();
		    userupd.setName("Rama");
		    userupd.setNumber("9987654321");
		    userupd.setEmail("Rama@gmail.com");
		    userupd.setPassword("Ram@12345");
		    
		    User updated = userRepo.save( userupd);
		 assertThat(updated.getName()).isEqualTo("Rama");
		 assertThat(savedata.getName()).isNotEqualTo("Rama");
	}

	@Test
	void testFindById() {
		 User user = new User();
		    user.setName("Ram");
		    user.setNumber("1234567899");
		    user.setEmail("Ram@gmail.com");
		    user.setPassword("Ram@12345");
		    User savedUser = userRepo.save(user);

		    Optional<User> found = userRepo.findById(savedUser.getId());
		    assertThat(found).isPresent();
		    assertThat(found.get().getName()).isEqualTo("Ram");	
	}

}

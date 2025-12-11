package com.example.studytracker.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.studytracker.domain.model.user.User;
import com.example.studytracker.repository.memory.InMemoryUserRepository;
import com.example.studytracker.service.api.UserService;
import com.example.studytracker.service.exception.ValidationException;
import com.example.studytracker.service.impl.UserServiceImpl;

public class UserServiceTest {
	
	private UserService userService;
	
	@BeforeEach
	void setup() {
		// 毎回空の InMemoryUserRepository を使う
		this.userService = new UserServiceImpl(new InMemoryUserRepository());
	}
	
	@Test
	void registerUser_ID_is_assigned_and_can_be_obtained() {
		User user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		
		assertTrue(user.id() > 0, "ID は 0 より大きい値が採番されるべき");
		assertEquals("Taro", user.name());
		assertEquals("taro@example.com", user.email());
		
		Optional<User> found = userService.findByEmail("taro@example.com");
		assertTrue(found.isPresent());
		assertEquals(user.id(), found.get().id());
	}
	
	@Test
	void registerUser_ValidationException_due_to_duplicate_email() {
		userService.registerUser("Taro", "taro@example.com", "password123", false);
		
		assertThrows(ValidationException.class, () ->
				userService.registerUser("Hanako", "taro@example.com", "password456", false)
		);
	}
	
	@Test
	void registerUser_ValidationException_due_to_invalid_mail_format() {
		assertThrows(ValidationException.class, () ->
			userService.registerUser("Invalid", "invalid-email", "password123", false)
		);
	}
	
	@Test
	void registerUser_ValidationException_for_passwords_that_are_too_short() {
		assertThrows(ValidationException.class, () ->
			userService.registerUser("Taro", "taro2@example.com", "123", false)
		);
	}
}

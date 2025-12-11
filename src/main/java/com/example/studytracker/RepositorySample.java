package com.example.studytracker;

import com.example.studytracker.domain.model.user.User;
import com.example.studytracker.repository.api.UserRepository;
import com.example.studytracker.repository.memory.InMemoryUserRepository;

public class RepositorySample {
	public void main(String[] args) {
		UserRepository userRepository = new InMemoryUserRepository();
		
		User newUser = new User(0L, "Taro", "taro@example.com", "hashed-password", false);
		userRepository.save(newUser);
		
		userRepository.findAll().forEach(System.out::println);
		
		userRepository.findByEmail("taro@example.com")
		.ifPresent(u -> System.out.println("found: " + u));
	}
}

package com.example.studytracker.repository.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.example.studytracker.domain.model.user.User;
import com.example.studytracker.repository.api.UserRepository;

public class InMemoryUserRepository implements UserRepository {
	private final ConcurrentHashMap<Long, User> storage = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(1L);
	
	@Override
	public Optional<User> findById(Long id){
		return Optional.ofNullable(storage.get(id));
	}
	
	@Override
	public List<User> findAll(){
		return new ArrayList<>(storage.values());
	}
	
	@Override
	public User save(User user) {
		User toSave = user;
		if(user.id() == 0L) {
			long newId = idSequence.getAndIncrement();
			toSave = new User(
					newId,
					user.name(),
					user.email(),
					user.passwordHash(),
					user.admin()
			);
		}
		storage.put(toSave.id(), toSave);
		return toSave;
	}
	
	@Override
	public void deleteById(Long id) {
		storage.remove(id);
	}
	
	@Override
	public Optional<User> findByEmail(String email){
		return storage.values().stream()
				.filter(u -> u.email().equals(email))
				.findFirst();
	}
}

package com.example.studytracker.repository.memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.example.studytracker.domain.model.task.Task;
import com.example.studytracker.repository.api.TaskRepository;

public class InMemoryTaskRepository implements TaskRepository {
	private final ConcurrentHashMap<Long, Task> storage = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(1L);
	
	@Override
	public Optional<Task> findById(Long id){
		return Optional.ofNullable(storage.get(id));
	}
	
	@Override
	public List<Task> findAll(){
		return new ArrayList<>(storage.values());
	}
	
	@Override
	public Task save(Task task) {
		Task toSave = task;
		if(task.id() == 0L) {
			long newId = idSequence.getAndIncrement();
			toSave = new Task(
					newId,
					task.userId(),
					task.title(),
					task.description(),
					task.dueDate(),
					task.priority(),
					task.status(),
					task.deleted(),
					task.createdAt(),
					task.updatedAd()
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
	public List<Task> findByUserId(long userId){
		return storage.values().stream()
				.filter(t -> t.userId() == userId)
				.toList();
	}
	
	@Override
	public List<Task> findByUserIdAndNotDeleted(long userId){
		return storage.values().stream()
				.filter(t -> t.userId() == userId)
				.filter(t ->!t.deleted())
				.toList();
	}
}

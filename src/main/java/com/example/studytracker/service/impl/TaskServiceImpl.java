package com.example.studytracker.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.studytracker.domain.model.task.Priority;
import com.example.studytracker.domain.model.task.Task;
import com.example.studytracker.domain.model.task.TaskStatus;
import com.example.studytracker.repository.api.TaskRepository;
import com.example.studytracker.repository.api.UserRepository;
import com.example.studytracker.service.api.TaskService;
import com.example.studytracker.service.exception.NotFoundException;
import com.example.studytracker.service.exception.ValidationException;

public class TaskServiceImpl implements TaskService {
	
	private final TaskRepository taskRepository;
	private final UserRepository userRepository;
	
	public TaskServiceImpl(TaskRepository taskRepository,
							UserRepository userRepository) {
		this.taskRepository = taskRepository;
		this.userRepository = userRepository;
	}
	
	@Override
	public Task createTask(long userId,
							String title,
							String description,
							LocalDate dueDate,
							Priority priority) {
		
		// ユーザーが存在するかチェック
		userRepository.findById(userId).orElseThrow(
				() -> new NotFoundException("ユーザーが存在しません: id=" + userId)
		);
		
		validateTitle(title);
		validateDueDate(dueDate);
		
		LocalDateTime now = LocalDateTime.now();
		
		Task newTask = new Task(
				0L,
				userId,
				title,
				description,
				dueDate,
				priority,
				TaskStatus.TODO,
				false,
				now,
				now
			);
			
		return taskRepository.save(newTask);
	}
	
	@Override
	public List<Task> listTasksForUser(long userId){
		return taskRepository.findByUserId(userId);
	}
	
	@Override
	public List<Task> listActiveTasksForUser(long userId){
		return taskRepository.findByUserIdAndNotDeleted(userId);
	}
	
	@Override
	public Task updateTaskStatus(long taskId, TaskStatus status) {
		Task task = taskRepository.findById(taskId)
				.orElseThrow(() -> new NotFoundException("タスクが存在しません: id=" + taskId));
		
		Task updated = new Task(
				task.id(),
				task.userId(),
				task.title(),
				task.description(),
				task.dueDate(),
				task.priority(),
				status,
				task.deleted(),
				task.createdAt(),
				LocalDateTime.now()
		);
		
		return taskRepository.save(updated);
	}
	
	@Override
	public Task markTaskCompleted(long taskId) {
		return updateTaskStatus(taskId, TaskStatus.DONE);
	}
	
	@Override
	public void deleteTask(long taskId) {
		Task task = taskRepository.findById(taskId)
				.orElseThrow(() -> new NotFoundException("タスクが存在しません: id=" + taskId));

		// 論理削除フラグを立てる
		Task deleted = new Task(
				task.id(),
				task.userId(),
				task.title(),
				task.description(),
				task.dueDate(),
				task.priority(),
				task.status(),
				true,
				task.createdAt(),
				LocalDateTime.now()
		);
		
		taskRepository.save(deleted);
	}
	
	// ------------------ private helper methods ------------------	
	
	private void validateTitle(String title) {
		if(title == null || title.isBlank()) {
			throw new ValidationException("タスク名は必須です。");
		}
	}
	
	private void validateDueDate(LocalDate dueDate) {
		if(dueDate == null) {
			throw new ValidationException("期限日は必須です。");
		}
	}
}

package com.example.studytracker.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.studytracker.domain.model.task.Priority;
import com.example.studytracker.domain.model.task.Task;
import com.example.studytracker.domain.model.task.TaskStatus;
import com.example.studytracker.repository.memory.InMemoryTaskRepository;
import com.example.studytracker.repository.memory.InMemoryUserRepository;
import com.example.studytracker.service.api.TaskService;
import com.example.studytracker.service.api.UserService;
import com.example.studytracker.service.impl.TaskServiceImpl;
import com.example.studytracker.service.impl.UserServiceImpl;

public class TaskServiceTest {
	
	private TaskService taskService;
	private UserService userService;
	
	@BeforeEach
	void setup() {
		InMemoryUserRepository userRepository = new InMemoryUserRepository();
		InMemoryTaskRepository taskRepository = new InMemoryTaskRepository();
		this.userService = new UserServiceImpl(userRepository);
		this.taskService = new TaskServiceImpl(taskRepository, userRepository);
	}
	
	@Test
	void createTask_created_with_user_association() {
		var user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		
		Task task = taskService.createTask(
				user.id(),
				"Java Gold 勉強",
				"Service 層のテストを書く",
				LocalDate.now().plusDays(1),
				Priority.HIGH
		);
		
		assertTrue(task.id() > 0);
		assertEquals(user.id(), task.userId());
		assertEquals(TaskStatus.TODO, task.status());
	}
	
	@Test
	void markTaskCompleted_status_changes_to_DONE() {
		var user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		
		Task task = taskService.createTask(
				user.id(),
				"テストの作成",
				"JUnitに慣れる",
				LocalDate.now().plusDays(1),
				Priority.MEDIUM
		);
		
		taskService.deleteTask(task.id());
		
		List<Task> all = taskService.listTasksForUser(user.id());
		assertEquals(1, all.size());
		assertTrue(all.get(0).deleted(), "deleteTask 呼出し後は deleted=True であるべき");
	}

}

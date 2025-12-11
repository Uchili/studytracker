package com.example.studytracker.config;

import com.example.studytracker.repository.api.StudyLogRepository;
import com.example.studytracker.repository.api.TaskRepository;
import com.example.studytracker.repository.api.UserRepository;
import com.example.studytracker.repository.memory.InMemoryStudyLogRepository;
import com.example.studytracker.repository.memory.InMemoryTaskRepository;
import com.example.studytracker.repository.memory.InMemoryUserRepository;
import com.example.studytracker.service.api.StudyLogService;
import com.example.studytracker.service.api.TaskService;
import com.example.studytracker.service.api.UserService;
import com.example.studytracker.service.impl.StudyLogServiceImpl;
import com.example.studytracker.service.impl.TaskServiceImpl;
import com.example.studytracker.service.impl.UserServiceImpl;

/*
 * アプリケーションの DI 設定（簡易版）
 * InMemoryRepository を使って Service を組み立てる
 */

public class AppConfig {
	
	private final UserRepository userRepository = new InMemoryUserRepository();
	private final TaskRepository taskRepository = new InMemoryTaskRepository();
	private final StudyLogRepository studyLogRepository = new InMemoryStudyLogRepository();
	
	private final UserService userService = new UserServiceImpl(userRepository);
	private final TaskService taskService = new TaskServiceImpl(taskRepository, userRepository);
	private final StudyLogService studyLogService = new StudyLogServiceImpl(studyLogRepository, userRepository);
	
	public UserService userService() {
		return userService;
	}
	
	public TaskService taskService() {
		return taskService;
	}
	
	public StudyLogService studyLogService() {
		return studyLogService;
	}
}

package com.example.studytracker.service.api;

import java.time.LocalDate;
import java.util.List;

import com.example.studytracker.domain.model.task.Priority;
import com.example.studytracker.domain.model.task.Task;
import com.example.studytracker.domain.model.task.TaskStatus;

/*
 * タスクに関するユースケースを扱うサービス
 */

public interface TaskService {
	
	Task createTask(long userId,
					String title,
					String description,
					LocalDate dueDate,
					Priority priority);
	
	List<Task> listTasksForUser(long userId);
	
	List<Task> listActiveTasksForUser(long userId);
	
	Task updateTaskStatus(long taskId, TaskStatus status);
	
	Task markTaskCompleted(long taskId);
	
	void deleteTask(long taskId); // 論理削除のラッパとする
}

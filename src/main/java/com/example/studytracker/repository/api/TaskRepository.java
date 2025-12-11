package com.example.studytracker.repository.api;

import java.util.List;

import com.example.studytracker.domain.model.task.Task;

public interface TaskRepository extends Repository<Long, Task> {
	/*
	 * ユーザーIDでタスク一覧を取得
	 */
	List<Task> findByUserId(long userId);
	
	/*
	 * 論理削除されていないタスクのみ取得
	 */
	List<Task> findByUserIdAndNotDeleted(long userId);
}

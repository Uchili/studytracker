package com.example.studytracker.domain.model.task;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record Task(
	long id,				
	long userId,			// 所有しているユーザーのID
	String title,			
	String description,		
	LocalDate dueDate,		// 期限(日付)
	Priority priority,		// 優先度
	TaskStatus status,		// 状態
	boolean deleted,		// 論理削除フラグ
	LocalDateTime createdAt,	// 作成日時
	LocalDateTime updatedAd	// 最終更新日時
) {
}

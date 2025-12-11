package com.example.studytracker.domain.model.study;

import java.time.LocalDate;
import java.time.LocalDateTime;

/*
 * 1日の学習記録を表すドメインモデル
 */

public record StudyLog(
	long id,
	long userId,			// 学習したユーザーのID
	StudyTopic topic,		// 学習トピック
	int minutes,			// 学習時間（分）
	String memo,			// 簡単なメモ(任意）
	LocalDate date,			// 学習日
	LocalDateTime createdAt	// 記録を登録した日時
) {
}
package com.example.studytracker.service.api;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.example.studytracker.domain.model.study.StudyLog;
import com.example.studytracker.domain.model.study.StudyTopic;

/*
 * 学習ログに関するユースケースを扱うサービス
 */

public interface StudyLogService {
	
	StudyLog addStudyLog(long userId,
						StudyTopic topic,
						int minutes,
						String memo,
						LocalDate date);
	
	List<StudyLog> listLogsForUser(long userId);
	
	List<StudyLog> listLogsForUserAndRange(long userId,
											LocalDate from,
											LocalDate to);
	
	int totalMinutesForUserAndRange(long userId,
									LocalDate from,
									LocalDate to);
	
	Map<StudyTopic, Integer> totalMinutesPerTopic(long userId,
												LocalDate from,
												LocalDate to);
}

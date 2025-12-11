package com.example.studytracker.repository.api;

import java.time.LocalDate;
import java.util.List;

import com.example.studytracker.domain.model.study.StudyLog;

public interface StudyLogRepository extends Repository<Long, StudyLog> {
	List<StudyLog> findByUserId(long userId);
	
	List<StudyLog> findByUserIdAndDateRange(long userId, LocalDate from, LocalDate to);
}

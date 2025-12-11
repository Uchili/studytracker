package com.example.studytracker.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.example.studytracker.domain.model.study.StudyLog;
import com.example.studytracker.domain.model.study.StudyTopic;
import com.example.studytracker.repository.api.StudyLogRepository;
import com.example.studytracker.repository.api.UserRepository;
import com.example.studytracker.service.api.StudyLogService;
import com.example.studytracker.service.exception.NotFoundException;
import com.example.studytracker.service.exception.ValidationException;

public class StudyLogServiceImpl implements StudyLogService {
	
	private final StudyLogRepository studyLogRepository;
	private final UserRepository userRepository;
	
	public StudyLogServiceImpl(StudyLogRepository studyLogRepository,
								UserRepository userRepository) {
		this.studyLogRepository = studyLogRepository;
		this.userRepository = userRepository;
	}
	
	@Override
	public StudyLog addStudyLog(long userId,
								StudyTopic topic,
								int minutes,
								String memo,
								LocalDate date) {
		
		userRepository.findById(userId).orElseThrow(
			() -> new NotFoundException("ユーザーが存在しません: id=" + userId)
		);
		
		validateMinutes(minutes);
		LocalDate actualDate = (date != null) ? date : LocalDate.now();
		LocalDateTime now = LocalDateTime.now();
		
		StudyLog newLog = new StudyLog(
			0L,
			userId,
			topic,
			minutes,
			memo,
			actualDate,
			now
		);
		
		return studyLogRepository.save(newLog);
	}
	
	@Override
	public List<StudyLog> listLogsForUser(long userId){
		return studyLogRepository.findByUserId(userId);
	}
	
	@Override
	public List<StudyLog> listLogsForUserAndRange(long userId,
												LocalDate from,
												LocalDate to){
		return studyLogRepository.findByUserIdAndDateRange(userId, from, to);
	}
	
	@Override
	public int totalMinutesForUserAndRange(long userId,
										LocalDate from,
										LocalDate to) {
		
		return listLogsForUserAndRange(userId, from, to).stream()
				.mapToInt(StudyLog::minutes)
				.sum();
	}
	
	@Override
	public Map<StudyTopic, Integer> totalMinutesPerTopic(long userId,
														LocalDate from,
														LocalDate to){
		
		return listLogsForUserAndRange(userId, from, to).stream()
				.collect(Collectors.groupingBy(
						StudyLog::topic,
						Collectors.summingInt(StudyLog::minutes)
						));
	}
	
	// ------------------ private helper methods ------------------
	
	private void validateMinutes(int minutes) {
		if(minutes <= 0) {
			throw new ValidationException("学習時間は(分)は1分以上である必要があります。");
		}
	}
}

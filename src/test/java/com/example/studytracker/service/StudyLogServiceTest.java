package com.example.studytracker.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.studytracker.domain.model.study.StudyLog;
import com.example.studytracker.domain.model.study.StudyTopic;
import com.example.studytracker.repository.memory.InMemoryStudyLogRepository;
import com.example.studytracker.repository.memory.InMemoryUserRepository;
import com.example.studytracker.service.api.StudyLogService;
import com.example.studytracker.service.api.UserService;
import com.example.studytracker.service.exception.ValidationException;
import com.example.studytracker.service.impl.StudyLogServiceImpl;
import com.example.studytracker.service.impl.UserServiceImpl;

public class StudyLogServiceTest {

	private StudyLogService studyLogService;
	private UserService userService;
	
	@BeforeEach
	void setup() {
		InMemoryUserRepository userRepository = new InMemoryUserRepository();
		InMemoryStudyLogRepository studyLogRepository = new InMemoryStudyLogRepository();
		this.userService = new UserServiceImpl(userRepository);
		this.studyLogService = new StudyLogServiceImpl(studyLogRepository, userRepository);
	}
	
	@Test
	void addStudyLog_Created_with_user_association() {
		var user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		
		StudyLog log = studyLogService.addStudyLog(
				user.id(),
				StudyTopic.STREAM_API,
				60,
				"Stream API の復習",
				LocalDate.now()
		);
		
		assertTrue(log.id() > 0);
		assertEquals(user.id(), log.userId());
		assertEquals(StudyTopic.STREAM_API, log.topic());
		assertEquals(60, log.minutes());
	}
	
	@Test
	void addStudyLog_ValidationException_for_0_minutes_or_less() {
		var user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		
		assertThrows(ValidationException.class, () ->
			studyLogService.addStudyLog(
					user.id(),
					StudyTopic.CONCURRENCY,
					0,
					"不正な値",
					LocalDate.now()
			)
		);
	}
	
	@Test
	void totalMinutesForUserAndRange_aggregation_result_is_the_sum_of_minutes() {
		var user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		LocalDate today = LocalDate.now();
		
		studyLogService.addStudyLog(user.id(), StudyTopic.CONCURRENCY, 30, "test1", today);
		studyLogService.addStudyLog(user.id(), StudyTopic.STREAM_API, 45, "test2", today);
		
		int total = studyLogService.totalMinutesForUserAndRange(
				user.id(),
				today.minusDays(1),
				today.plusDays(1)
		);
		
		assertEquals(75, total);
	}
	
	@Test
	void totalMinutesPerTopic_specific_aggregation_will_be_conducted(){
		var user = userService.registerUser("Taro", "taro@example.com", "password123", false);
		LocalDate today = LocalDate.now();
		
		studyLogService.addStudyLog(user.id(), StudyTopic.CONCURRENCY, 30, "test1", today);
		studyLogService.addStudyLog(user.id(), StudyTopic.CONCURRENCY, 60, "test2", today);
		studyLogService.addStudyLog(user.id(), StudyTopic.STREAM_API, 45, "test3", today);
		
		Map<StudyTopic, Integer> map =
				studyLogService.totalMinutesPerTopic(
						user.id(),
						today.minusDays(1),
						today.plusDays(1)
				);
		
		assertEquals(2, map.size());
		assertEquals(90, map.get(StudyTopic.CONCURRENCY));
		assertEquals(45, map.get(StudyTopic.STREAM_API));
	}
}

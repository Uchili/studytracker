package com.example.studytracker;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.example.studytracker.config.AppConfig;
import com.example.studytracker.domain.model.study.StudyLog;
import com.example.studytracker.domain.model.study.StudyTopic;
import com.example.studytracker.domain.model.task.Priority;
import com.example.studytracker.domain.model.task.Task;
import com.example.studytracker.domain.model.user.User;
import com.example.studytracker.service.api.StudyLogService;
import com.example.studytracker.service.api.TaskService;
import com.example.studytracker.service.api.UserService;

public class ConsoleSmokeTest {
	public static void  main(String[] args) {
		AppConfig config = new AppConfig();
		
		UserService userService = config.userService();
		TaskService taskService = config.taskService();
		StudyLogService studyLogService = config.studyLogService();
		
		System.out.println("=== StudyTracker Service 層 スモークテスト開始 ===");
		
		//１．ユーザー登録
		User user = userService.registerUser(
				"Test User",
				"test@example.com",
				"password123",
				false
		);
		
		System.out.println("[User] 登録結果: " + user);
		
		// ２．タスク作成
		Task task1 = taskService.createTask(
				user.id(),
				"Java Gold SE17 勉強",
				"ドメイン/ Repository/ Service の復習",
				LocalDate.now().plusDays(3),
				Priority.HIGH
		);
		Task task2 = taskService.createTask(
				user.id(),
				"筋トレ",
				"腕立て&スクワット",
				LocalDate.now().plusDays(1),
				Priority.MEDIUM
		);
		
		System.out.println("[Task] 作成1: " + task1);
		System.out.println("[Task] 作成2: " + task2);
		
		// ３．タスク状態更新
		Task completed = taskService.markTaskCompleted(task1.id());
		System.out.println("[Task] 完了済みに更新: " + completed);
		
		// ４．学習ログ追加
		StudyLog log1 = studyLogService.addStudyLog(
				user.id(),
				StudyTopic.STREAM_API,
				60,
				"CollectorとgroupingByを学習",
				LocalDate.now()
		);
		StudyLog log2 = studyLogService.addStudyLog(
				user.id(),
				StudyTopic.CONCURRENCY,
				45,
				"ConcurrentHashMapとAtomicLongの挙動を確認",
				LocalDate.now()
		);
		
		System.out.println("[StudyLog] 追加1: " + log1);
		System.out.println("[StudyLog] 追加2: " + log2);
		
		// ５．一覧・集計
		List<Task> tasks = taskService.listTasksForUser(user.id());
		System.out.println("\n[Task] ユーザーの全タスク一覧:");
		tasks.forEach(System.out::println);
		
		List<StudyLog> logs = studyLogService.listLogsForUser(user.id());
		System.out.println("\n[StudyLog] ユーザーの全学習ログ一覧:");
		logs.forEach(System.out::println);
		
		int totalMinutes = studyLogService.totalMinutesForUserAndRange(
				user.id(),
				LocalDate.now().minusDays(1),
				LocalDate.now().plusDays(1)
		);
		System.out.println("\n[StudyLog] 今日±1日の合計学習時間(分): " + totalMinutes);
		
		Map<StudyTopic, Integer> minutesPerTopic =
				studyLogService.totalMinutesPerTopic(
						user.id(),
						LocalDate.now().minusDays(1),
						LocalDate.now().plusDays(1)
				);
		System.out.println("\n[StudyLog] トピック別学習時間:");
		minutesPerTopic.forEach((topic, minutes) ->
		System.out.println(" " + topic + " : " + minutes + " 分"));
		
		System.out.println("\n=== スモークテスト完了 ===");
	}
}
























package com.example.studytracker.repository.api;

import java.util.Optional;

import com.example.studytracker.domain.model.user.User;

public interface UserRepository extends Repository<Long, User> {
	/*
	 * メールアドレスでユーザーを検索
	 * ログイン時などに利用する
	 */
	Optional<User> findByEmail(String email);
}

package com.example.studytracker.service.api;

import java.util.List;
import java.util.Optional;

import com.example.studytracker.domain.model.user.User;

/*
 * ユーザーに関するユースケースを表すサービスインターフェース
 */

public interface UserService {
	
	/*
	 * 新規ユーザーを登録する
	 * メールアドレスの重複チェックなどは実装側で行う
	 * 
	 * @param name			表示名
	 * @param email			メールアドレス
	 * @param rawPassword	生パスワード
	 * @param admin			管理者フラグ
	 * @return 登録された User(ID 裁判済み)
	 */
	User registerUser(String name, String email, String rawPassword, boolean admin);
	
	Optional<User> findById(long id);
	Optional<User> findByEmail(String email);
	
	List<User> findAll();
}

package com.example.studytracker.domain.model.user;

/*
 * アプリのユーザーを表すドメインモデル 
 */
public record User(
	long id,
	String name,
	String email,
	String passwordHash,
	boolean admin
) {}
/*
	id：ユーザーID（DBの主キー想定）
	
	name：表示名
	
	email：ログインIDにもなるメールアドレス
	
	passwordHash：ハッシュ済みパスワード
	
	admin：管理者かどうか
*/
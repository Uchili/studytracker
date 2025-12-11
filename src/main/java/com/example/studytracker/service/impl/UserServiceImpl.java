package com.example.studytracker.service.impl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Optional;

import com.example.studytracker.domain.model.user.User;
import com.example.studytracker.repository.api.UserRepository;
import com.example.studytracker.service.api.UserService;
import com.example.studytracker.service.exception.ValidationException;

/*
 * UserService の標準実装
 */

public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	
	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	@Override
	public User registerUser(String name, String email, String rawPassword, boolean admin) {
		validateName(name);
		validateEmail(email);
		validatePassword(rawPassword);
		
		// メールアドレス重複チェック
		userRepository.findByEmail(email).ifPresent(u -> {
			throw new ValidationException("メールアドレスは既に登録されています: " + email);
		});
		
		String passwordHash = hashPassword(rawPassword);
		
		User newUser = new User(
				0L,
				name,
				email,
				passwordHash,
				admin
			);
		return userRepository.save(newUser);
	}
	
	@Override
	public Optional<User> findById(long id){
		return userRepository.findById(id);
	}
	
	@Override
	public Optional<User> findByEmail(String email){
		return userRepository.findByEmail(email);
	}
	
	@Override
	public List<User> findAll(){
		return userRepository.findAll();
	}
	
	// ------------------ private helper methods ------------------
	
	private void validateName(String name) {
		if(name == null || name.isBlank()) {
			throw new ValidationException("名前は必須です。");
		}
	}
	
	private void validateEmail(String email) {
		if(email == null || email.isBlank()) {
			throw new ValidationException("メールアドレスは必須です。");
		}
		if(!email.contains("@")){
			throw new ValidationException("メールアドレスの形式が不正です: " + email);
		}
	}
	
	private void validatePassword(String rawPassword) {
		if(rawPassword == null || rawPassword.length() < 6) {
			throw new ValidationException("パスワードは6文字以上である必要があります。");
		}
	}
	
	/*
	 * 非常に簡易なパスワードハッシュ例（SHA-256）
	 * 実運用ではソルト・ストレッチングなどを行うべき
	 */
	private String hashPassword(String rawPassword) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] bytes = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
			return HexFormat.of().formatHex(bytes);
		}catch(NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 アルゴリズムが利用できません。", e);
		}
	}
	
}

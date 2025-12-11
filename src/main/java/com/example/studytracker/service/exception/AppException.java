package com.example.studytracker.service.exception;

/*
 * アプリケーションレベルのベース例外
 * RuntimeException を継承し、呼び出し側に throws を強制しない
 */

public class AppException extends RuntimeException {

	public AppException(String message) {
		super(message);
	}

	public AppException(String message, Throwable cause) {
		super(message, cause);
	}
}

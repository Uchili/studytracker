package com.example.studytracker.service.exception;

/*
 * 要求されたリソースが存在しない場合に投げる例外
 */

public class NotFoundException extends AppException {
	
	public NotFoundException(String message) {
		super(message);
	}
}

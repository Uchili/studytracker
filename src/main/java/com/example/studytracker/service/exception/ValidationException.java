package com.example.studytracker.service.exception;


/*
 * 入力値やビジネスルール違反を表す例外
 */

public class ValidationException extends AppException {

		public ValidationException(String message) {
			super(message);
		}
}

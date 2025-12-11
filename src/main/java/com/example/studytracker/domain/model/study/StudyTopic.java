package com.example.studytracker.domain.model.study;

/*
 * 学習したトピックの種類
 * Java Gold SE17 の学習内容をざっくりカテゴリ分けしたもの
 */

public enum StudyTopic {
	JAVA_SYNTAX,	// 基本文法、クラス、インターフェースなど
	OOP,			// オブジェクト指向設計
	GENERICS,		// ジェネリクス
	STREAM_API,		// Stream / Collector
	CONCURRENCY,	// スレッド / Executor など
	JAVA_TIME,		// java.time API
	IO_NIO,			// I/O / NIO
	JVM,			// JVMの仕組み、メモリなど
	MODULE_SYSTEM,	// JPMS
	OTHER			// その他
}

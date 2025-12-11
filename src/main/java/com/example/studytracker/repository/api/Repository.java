package com.example.studytracker.repository.api;

import java.util.List;
import java.util.Optional;

/*
 * 汎用的なリポジトリインターフェース
 * IDの型とエンティティの型をジェネリクスで抽象化する
 */

public interface Repository<ID, E> {
	Optional<E> findById(ID id);
	List<E> findAll();
	
	/*
	 * エンティティを永続化する
	 * 既存IDであれば更新、新規IDであれば追加という意味にする
	 */
	E save(E entity);
	void deleteById(ID id);
}

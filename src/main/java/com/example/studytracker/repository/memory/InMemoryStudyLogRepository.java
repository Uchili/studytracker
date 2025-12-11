package com.example.studytracker.repository.memory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.example.studytracker.domain.model.study.StudyLog;
import com.example.studytracker.repository.api.StudyLogRepository;

public class InMemoryStudyLogRepository implements StudyLogRepository {
	private final ConcurrentHashMap<Long, StudyLog> storage = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(1L);
	
	@Override
	public Optional<StudyLog> findById(Long id){
		return Optional.ofNullable(storage.get(id));
	}
	
	@Override
	public List<StudyLog> findAll(){
		return new ArrayList<>(storage.values());
	}
	
	@Override
	public StudyLog save(StudyLog log) {
		StudyLog toSave = log;
		if(log.id() == 0L) {
			long newId = idSequence.getAndIncrement();
			toSave = new StudyLog(
					newId,
					log.userId(),
					log.topic(),
					log.minutes(),
					log.memo(),
					log.date(),
					log.createdAt()
			);
		}
		storage.put(toSave.id(), toSave);
		return toSave;
	}
	
	@Override
	public void deleteById(Long id) {
		storage.remove(id);
	}
	
	@Override
    public List<StudyLog> findByUserId(long userId) {
        return storage.values().stream()
                .filter(l -> l.userId() == userId)
                .toList();
    }
	
	@Override
	public List<StudyLog> findByUserIdAndDateRange(long userId, LocalDate from, LocalDate to){
		return storage.values().stream()
				.filter(l -> l.userId() == userId)
				.filter(l -> {
					LocalDate d = l.date();
					return (d.isEqual(from) || d.isAfter(from))
							&& (d.isEqual(to) || d.isBefore(to));
				})
				.toList();
	}
}

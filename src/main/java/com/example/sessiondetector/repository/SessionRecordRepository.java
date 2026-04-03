package com.example.sessiondetector.repository;

import com.example.sessiondetector.entity.SessionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionRecordRepository extends JpaRepository<SessionRecord, Long> {
    Optional<SessionRecord> findBySessionId(String sessionId);
}
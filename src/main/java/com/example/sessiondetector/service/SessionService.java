package com.example.sessiondetector.service;

import com.example.sessiondetector.entity.SessionRecord;
import com.example.sessiondetector.repository.SessionRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class SessionService {

    @Autowired
    private SessionRecordRepository repository;

    @Autowired
    private GeoIpService geoIpService;

    public SessionRecord createSession(String userId, String loginIp) {
    String sessionId = UUID.randomUUID().toString();

    String loginCountry = geoIpService.getCountryByIp(loginIp);

    SessionRecord session = new SessionRecord(
            userId,
            sessionId,
            loginIp,
            loginIp,
            loginCountry,
            loginCountry,
            LocalDateTime.now(),
            "ACTIVE"
    );

    return repository.save(session);
}

    public String validateSession(String sessionId, String currentIp) {
        Optional<SessionRecord> optionalSession = repository.findBySessionId(sessionId);

        if (optionalSession.isEmpty()) {
            return "Invalid session";
        }

        SessionRecord session = optionalSession.get();

        if (!session.getLoginIp().equals(currentIp)) {
    session.setCurrentIp(currentIp);
    session.setStatus("HIGH_RISK");

    String newCountry = geoIpService.getCountryByIp(currentIp);
    session.setCurrentCountry(newCountry);

    repository.save(session);

    return "Suspicious session detected! IP changed from "
            + session.getLoginIp() + " (" + session.getLoginCountry() + ") to "
            + currentIp + " (" + newCountry + ")";
}

        return "Session is safe. Current IP matches login IP.";
    }

    public java.util.List<SessionRecord> getAllSessions() {
        return repository.findAll();
    }
}
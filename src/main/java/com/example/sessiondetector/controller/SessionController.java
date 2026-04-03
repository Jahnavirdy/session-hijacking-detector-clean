package com.example.sessiondetector.controller;

import com.example.sessiondetector.entity.SessionRecord;
import com.example.sessiondetector.service.SessionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/session")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @GetMapping("/login")
    public String login(@RequestParam String userId, HttpServletRequest request) {
        String ipAddress = request.getRemoteAddr();
        SessionRecord session = sessionService.createSession(userId, ipAddress);

        return "Login successful!\nSession ID: " + session.getSessionId() +
                "\nLogin IP: " + session.getLoginIp() +
                "\nStatus: " + session.getStatus();
    }

    @GetMapping("/check")
    public String checkSession(@RequestParam String sessionId, @RequestParam String currentIp) {
        return sessionService.validateSession(sessionId, currentIp);
    }
    @GetMapping("/all")
public java.util.List<SessionRecord> getAllSessions() {
    return sessionService.getAllSessions();
}
}
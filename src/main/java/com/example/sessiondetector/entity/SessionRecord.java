package com.example.sessiondetector.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SessionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String sessionId;
    private String loginIp;
    private String currentIp;
    private LocalDateTime loginTime;
    private String status;
    private String loginCountry;
private String currentCountry;

    public SessionRecord() {
    }

    public SessionRecord(String userId, String sessionId, String loginIp, String currentIp,
                     String loginCountry, String currentCountry,
                     LocalDateTime loginTime, String status) {
    this.userId = userId;
    this.sessionId = sessionId;
    this.loginIp = loginIp;
    this.currentIp = currentIp;
    this.loginCountry = loginCountry;
    this.currentCountry = currentCountry;
    this.loginTime = loginTime;
    this.status = status;
}

    public Long getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public String getLoginIp() {
        return loginIp;
    }

    public String getCurrentIp() {
        return currentIp;
    }

    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    public String getStatus() {
        return status;
    }
    public String getLoginCountry() {
    return loginCountry;
}

public String getCurrentCountry() {
    return currentCountry;
}

    public void setCurrentIp(String currentIp) {
        this.currentIp = currentIp;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void setLoginCountry(String loginCountry) {
    this.loginCountry = loginCountry;
}

public void setCurrentCountry(String currentCountry) {
    this.currentCountry = currentCountry;
}
}

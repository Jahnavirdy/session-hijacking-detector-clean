package com.example.sessiondetector.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class GeoIpService {

    private final WebClient webClient;

    public GeoIpService() {
        this.webClient = WebClient.builder()
                .baseUrl("https://ipapi.co")
                .build();
    }

    public String getCountryByIp(String ip) {
        try {
            Map response = webClient.get()
                    .uri("/" + ip + "/json/")
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            if (response != null && response.get("country_name") != null) {
                return response.get("country_name").toString();
            }
        } catch (Exception e) {
            return "Unknown";
        }

        return "Unknown";
    }
}
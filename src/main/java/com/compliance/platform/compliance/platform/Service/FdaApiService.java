package com.compliance.platform.compliance.platform.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FdaApiService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String fetchEnforcements() {

        String url = "https://api.fda.gov/food/enforcement.json?limit=10";

        return restTemplate.getForObject(url, String.class);
    }
}
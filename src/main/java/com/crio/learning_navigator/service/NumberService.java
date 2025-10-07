package com.crio.learning_navigator.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NumberService {
    private final RestTemplate restTemplate;

    public NumberService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    

    private static final String NUMBERS_API_URL = "http://numbersapi.com/{number}";

    public String getNumberFact(int number){
        ResponseEntity<String> response = restTemplate.getForEntity(NUMBERS_API_URL, String.class, number);
        return response.getBody();
    }

}

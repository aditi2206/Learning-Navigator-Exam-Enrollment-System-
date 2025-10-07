package com.crio.learning_navigator.controller;

import com.crio.learning_navigator.dto.NumberApiResponse;
import com.crio.learning_navigator.service.NumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class NumberApiController {

    @Autowired
    private NumberService numberService;

    @GetMapping("/easter-egg/hidden-feature/{random_number}")
    public ResponseEntity<NumberApiResponse> getHiddenNumberFact(@PathVariable("random_number") int number) {
        String fact = numberService.getNumberFact(number);

        NumberApiResponse response = new NumberApiResponse(
            "Great! You have found the hidden number fact ",
            fact
        );

        return ResponseEntity.ok(response);
    } 
    
}

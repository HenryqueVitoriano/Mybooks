package com.app.MyBooks.Controllers;

import com.app.MyBooks.Service.RecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {
    private final RecommendationService service;

    public RecommendationController(RecommendationService service){
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Ask recommendation books to AI based in your better books reviews ")
    public ResponseEntity<String> recommendationBooks(){
        String recommendations = service.recommendations();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(recommendations);
    }
}

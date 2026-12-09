package com.ProjectOne.Fitease.controllers;

import com.ProjectOne.Fitease.models.Recommendation;
import com.ProjectOne.Fitease.models.RecommendationResponseDTO;
import com.ProjectOne.Fitease.models.RecommendationsDTO;
import com.ProjectOne.Fitease.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationControllers {
    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public RecommendationResponseDTO generateRecommendation(@RequestBody RecommendationsDTO dto){
     return   recommendationService.generateRecommendation(dto);
    }

    @GetMapping("/activity/{id}")
    public List<Recommendation> readRecommendationByActivity(@PathVariable String id){
        return recommendationService.readRecommendationByActivity(id);
    }

    @GetMapping("/users/{id}")
    public List<Recommendation> readRecommendationByUsers(@PathVariable String id){
        return recommendationService.readRecommendationByUsers(id);
    }

    @GetMapping("/all")
    public List<Recommendation> readRecommendationall(){
        return recommendationService.readRecommendationall();
    }



}

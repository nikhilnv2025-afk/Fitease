package com.ProjectOne.Fitease.controllers;

import com.ProjectOne.Fitease.models.Recommendation;
import com.ProjectOne.Fitease.models.RecommendationResponseDTO;
import com.ProjectOne.Fitease.models.RecommendationsDTO;
import com.ProjectOne.Fitease.service.RecommendationService;
import com.ProjectOne.Fitease.config.JwtAuthenticationInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationControllers {
    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public RecommendationResponseDTO generateRecommendation(
            @RequestBody RecommendationsDTO dto,
            HttpServletRequest request
    ){
        return recommendationService.generateRecommendation(dto, authenticatedUserId(request));
    }

    @GetMapping("/activity/{id}")
    public List<Recommendation> readRecommendationByActivity(
            @PathVariable String id,
            HttpServletRequest request
    ){
        return recommendationService.readRecommendationByActivity(id, authenticatedUserId(request));
    }

    @GetMapping("/users/{id}")
    public List<Recommendation> readRecommendationByUsers(
            @PathVariable String id,
            HttpServletRequest request
    ){
        return recommendationService.readRecommendationByUsers(id, authenticatedUserId(request));
    }

    @GetMapping("/all")
    public List<Recommendation> readRecommendationall(HttpServletRequest request){
        return recommendationService.readRecommendationall(authenticatedUserId(request));
    }

    private String authenticatedUserId(HttpServletRequest request) {
        return (String) request.getAttribute(JwtAuthenticationInterceptor.AUTHENTICATED_USER_ID);
    }
}

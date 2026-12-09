package com.ProjectOne.Fitease.service;

import com.ProjectOne.Fitease.mappers.RecommendationMapper;
import com.ProjectOne.Fitease.models.Recommendation;
import com.ProjectOne.Fitease.models.RecommendationResponseDTO;
import com.ProjectOne.Fitease.models.RecommendationsDTO;
import com.ProjectOne.Fitease.repositories.ActivityRepo;
import com.ProjectOne.Fitease.repositories.RecommendationRepo;
import com.ProjectOne.Fitease.repositories.UsersRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepo recommendationRepo;
    private final RecommendationMapper recommendationMapper;
    private final ActivityRepo activityRepo;
    private final UsersRepo usersRepo;


    public RecommendationResponseDTO generateRecommendation(RecommendationsDTO dto){
     var recommendation = recommendationMapper.toRecommendation(dto);
     return recommendationMapper.toRecommendationResponse(recommendationRepo.save(recommendation));


    }

    public List<Recommendation> readRecommendationByActivity(String id){
        return recommendationRepo.findByActivityId(id);
    }

    public List<Recommendation> readRecommendationByUsers(String id){
        return recommendationRepo.findByUsers_Id(id);
    }

    public List<Recommendation> readRecommendationall(){
        return recommendationRepo.findAll();
    }
}

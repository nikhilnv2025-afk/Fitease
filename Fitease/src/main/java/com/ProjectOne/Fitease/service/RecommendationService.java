package com.ProjectOne.Fitease.service;

import com.ProjectOne.Fitease.mappers.RecommendationMapper;
import com.ProjectOne.Fitease.models.Recommendation;
import com.ProjectOne.Fitease.models.RecommendationResponseDTO;
import com.ProjectOne.Fitease.models.RecommendationsDTO;
import com.ProjectOne.Fitease.repositories.ActivityRepo;
import com.ProjectOne.Fitease.repositories.RecommendationRepo;
import com.ProjectOne.Fitease.repositories.UsersRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepo recommendationRepo;
    private final RecommendationMapper recommendationMapper;
    private final ActivityRepo activityRepo;
    private final UsersRepo usersRepo;

    public RecommendationResponseDTO generateRecommendation(RecommendationsDTO dto, String userId){
        var activity = activityRepo.findById(dto.activity_id())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Activity not found."));
        requireActivityOwner(activity.getUsers().getId(), userId);
        var user = usersRepo.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "The authenticated user no longer exists."));
        var recommendation = recommendationMapper.toRecommendation(dto, activity, user);
        return recommendationMapper.toRecommendationResponse(recommendationRepo.save(recommendation));

    }

    public List<Recommendation> readRecommendationByActivity(String activityId, String userId){
        return recommendationRepo.findByActivityIdAndUsers_Id(activityId, userId);
    }

    public List<Recommendation> readRecommendationByUsers(String requestedUserId, String userId){
        if (!requestedUserId.equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You cannot access another user's recommendations.");
        }
        return recommendationRepo.findByUsers_Id(userId);
    }

    public List<Recommendation> readRecommendationall(String userId){
        return recommendationRepo.findByUsers_Id(userId);
    }

    private void requireActivityOwner(String activityOwnerId, String authenticatedUserId) {
        if (!activityOwnerId.equals(authenticatedUserId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You cannot access another user's activity.");
        }
    }
}

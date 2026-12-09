package com.ProjectOne.Fitease.mappers;

import com.ProjectOne.Fitease.models.*;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service
public class RecommendationMapper {
    public Recommendation toRecommendation(RecommendationsDTO dto){
        var recommendations = new Recommendation();
        recommendations.setImprovements(dto.improvements());
        recommendations.setSafety(dto.safety());
        recommendations.setType(dto.type());
        recommendations.setSuggestion(dto.suggestion());
        recommendations.setRecommendation(dto.recommendation());
        var activity = new Activity();
        activity.setId(dto.activity_id());
        recommendations.setActivity(activity);
        var user = new Users();
        user.setId(dto.userid());
        recommendations.setUsers(user);

        return recommendations;

    }

    public RecommendationResponseDTO toRecommendationResponse(Recommendation recommendation){
        return new RecommendationResponseDTO(recommendation.getRecommendation(),recommendation.getSafety(),recommendation.getSuggestion(),recommendation.getImprovements());
    }
}

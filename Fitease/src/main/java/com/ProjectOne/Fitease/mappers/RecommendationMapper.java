package com.ProjectOne.Fitease.mappers;

import com.ProjectOne.Fitease.models.*;
import org.springframework.stereotype.Service;

@Service
public class RecommendationMapper {
    public Recommendation toRecommendation(RecommendationsDTO dto, Activity activity, Users user){
        var recommendations = new Recommendation();
        recommendations.setImprovements(dto.improvements());
        recommendations.setSafety(dto.safety());
        recommendations.setType(dto.type());
        recommendations.setSuggestion(dto.suggestion());
        recommendations.setRecommendation(dto.recommendation());
        recommendations.setActivity(activity);
        recommendations.setUsers(user);

        return recommendations;

    }

    public RecommendationResponseDTO toRecommendationResponse(Recommendation recommendation){
        return new RecommendationResponseDTO(recommendation.getRecommendation(),recommendation.getSafety(),recommendation.getSuggestion(),recommendation.getImprovements());
    }
}

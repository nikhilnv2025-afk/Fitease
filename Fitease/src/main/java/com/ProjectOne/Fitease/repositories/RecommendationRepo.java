package com.ProjectOne.Fitease.repositories;

import com.ProjectOne.Fitease.models.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationRepo extends JpaRepository<Recommendation,String> {
    List<Recommendation> findByActivityId(String id);

    List<Recommendation> findByActivityIdAndUsers_Id(String activityId, String userId);

    List<Recommendation> findByUsers_Id(String id);
}

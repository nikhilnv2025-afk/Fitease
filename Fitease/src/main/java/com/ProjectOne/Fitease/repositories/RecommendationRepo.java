package com.ProjectOne.Fitease.repositories;

import com.ProjectOne.Fitease.models.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecommendationRepo extends JpaRepository<Recommendation,String> {
}

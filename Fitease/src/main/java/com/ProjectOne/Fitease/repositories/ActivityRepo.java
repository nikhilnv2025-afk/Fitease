package com.ProjectOne.Fitease.repositories;

import com.ProjectOne.Fitease.models.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepo extends JpaRepository<Activity,String> {
}

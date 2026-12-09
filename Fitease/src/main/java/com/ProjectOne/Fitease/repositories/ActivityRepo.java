package com.ProjectOne.Fitease.repositories;

import com.ProjectOne.Fitease.models.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepo extends JpaRepository<Activity,String> {
    List<Activity> findByUsers_Id(String user_id);
}

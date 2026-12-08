package com.ProjectOne.Fitease.service;

import com.ProjectOne.Fitease.mappers.ActivityMapper;
import com.ProjectOne.Fitease.models.Activity;
import com.ProjectOne.Fitease.models.ActivityDTO;
import com.ProjectOne.Fitease.models.ActivityResponseDTO;
import com.ProjectOne.Fitease.repositories.ActivityRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActvityService {
    private final ActivityRepo activityRepo;
    private final ActivityMapper activityMapper;

    @Transactional
    public ActivityResponseDTO createActivity(ActivityDTO activityDTO){
        var activity = activityMapper.toActivity(activityDTO);
        return activityMapper.toActivityResponseDTO(activityRepo.save(activity));
    }

    public List<ActivityResponseDTO> readActivity(){
        return activityRepo.findAll().stream().map(activityMapper::toActivityResponseDTO).collect(Collectors.toList());
    }
    public List<Activity> readActivityall(){
        return activityRepo.findAll();
    }

    public ActivityResponseDTO updateActivity(String id, ActivityDTO activityDTO){
            var user = activityRepo.findById(id).orElse(null);
            user.setActivityType(activityDTO.activityType());
            user.setDuration(activityDTO.duration());
            user.setCaloriesBurned(activityDTO.caloriesBurned());
            activityRepo.save(user);
            return activityMapper.toActivityResponseDTO(user);

    }

    @Transactional
    public String deleteActivity(String id){
        return activityRepo.findById(id).map(activity -> {
            activityRepo.delete(activity);
            return "ACTIVITY DELETED";
        }).orElse(null);
    }

}

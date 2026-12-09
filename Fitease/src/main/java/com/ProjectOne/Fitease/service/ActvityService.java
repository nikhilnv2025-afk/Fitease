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
            if(activityDTO.activityType()!=null){
                user.setActivityType(activityDTO.activityType());
            }
            if (activityDTO.duration()!=null){
                user.setDuration(activityDTO.duration());
            }
            if(activityDTO.caloriesBurned()!=null){
                user.setCaloriesBurned(activityDTO.caloriesBurned());
            }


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

    public List<Activity> findActivitythroughUserId(String user_id){
        return activityRepo.findByUsers_Id(user_id);
    }

}

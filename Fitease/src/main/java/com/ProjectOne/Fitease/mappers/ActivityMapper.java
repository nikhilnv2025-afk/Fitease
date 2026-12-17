package com.ProjectOne.Fitease.mappers;

import com.ProjectOne.Fitease.models.Activity;
import com.ProjectOne.Fitease.models.ActivityDTO;
import com.ProjectOne.Fitease.models.ActivityResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ActivityMapper {
    public Activity toActivity(ActivityDTO activityDTO, Users user){
        var activity = new Activity();
        activity.setActivityType(activityDTO.activityType());
        activity.setCaloriesBurned(activityDTO.caloriesBurned());
        activity.setDuration(activityDTO.duration());
        activity.setUsers(user);
        LocalDateTime now = LocalDateTime.now();
        activity.setStartTime(now);
        activity.setCreateAt(now);
        activity.setUpdatedAt(now);

        return  activity;
    }

    public ActivityResponseDTO toActivityResponseDTO(Activity activity){
        return new ActivityResponseDTO(activity.getActivityType(),activity.getDuration(),activity.getCaloriesBurned());
    }
}

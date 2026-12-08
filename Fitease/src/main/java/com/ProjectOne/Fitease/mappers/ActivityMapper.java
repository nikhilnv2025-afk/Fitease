package com.ProjectOne.Fitease.mappers;

import com.ProjectOne.Fitease.models.Activity;
import com.ProjectOne.Fitease.models.ActivityDTO;
import com.ProjectOne.Fitease.models.ActivityResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;

@Service
public class ActivityMapper {
    public Activity toActivity(ActivityDTO activityDTO){
        var activity = new Activity();
        activity.setActivityType(activityDTO.activityType());
        activity.setCaloriesBurned(activityDTO.caloriesBurned());
        activity.setDuration(activityDTO.duration());
        var user = new Users();
        user.setId(activityDTO.user_id());
        activity.setUsers(user);
        activity.setStartTime(Instant.parse("2026-12-07T23:03:00.393Z").atZone(ZoneOffset.UTC).toLocalDateTime());
        activity.setUpdatedAt(Instant.parse("2026-12-07T23:03:00.393Z").atZone(ZoneOffset.UTC).toLocalDateTime());
        activity.setCreateAt(Instant.parse("2026-12-07T23:03:00.393Z").atZone(ZoneOffset.UTC).toLocalDateTime());


        return  activity;
    }

    public ActivityResponseDTO toActivityResponseDTO(Activity activity){
        return new ActivityResponseDTO(activity.getActivityType(),activity.getDuration(),activity.getCaloriesBurned());
    }
}

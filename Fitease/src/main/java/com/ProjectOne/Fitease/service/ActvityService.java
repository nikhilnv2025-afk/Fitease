package com.ProjectOne.Fitease.service;

import com.ProjectOne.Fitease.mappers.ActivityMapper;
import com.ProjectOne.Fitease.models.Activity;
import com.ProjectOne.Fitease.models.ActivityDTO;
import com.ProjectOne.Fitease.models.ActivityResponseDTO;
import com.ProjectOne.Fitease.repositories.ActivityRepo;
import com.ProjectOne.Fitease.repositories.UsersRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActvityService {
    private final ActivityRepo activityRepo;
    private final ActivityMapper activityMapper;
    private final UsersRepo usersRepo;

    @Transactional
    public ActivityResponseDTO createActivity(ActivityDTO activityDTO, String userId){
        if (activityDTO.activityType() == null
                || activityDTO.duration() == null || activityDTO.duration() < 1
                || activityDTO.caloriesBurned() == null || activityDTO.caloriesBurned() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Activity type, positive duration, and non-negative calories burned are required.");
        }
        var user = usersRepo.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "The authenticated user no longer exists."));
        var activity = activityMapper.toActivity(activityDTO, user);
        return activityMapper.toActivityResponseDTO(activityRepo.save(activity));
    }

    public List<ActivityResponseDTO> readActivity(String userId){
        return activityRepo.findByUsers_Id(userId).stream().map(activityMapper::toActivityResponseDTO).collect(Collectors.toList());
    }
    public List<Activity> readActivityall(String userId){
        return activityRepo.findByUsers_Id(userId);
    }

    public ActivityResponseDTO updateActivity(String id, ActivityDTO activityDTO, String userId){
        var activity = activityRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Activity not found."));
        requireOwner(activity, userId);
        if ((activityDTO.duration() != null && activityDTO.duration() < 1)
                || (activityDTO.caloriesBurned() != null && activityDTO.caloriesBurned() < 0)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Duration must be positive and calories burned must be non-negative.");
        }
        if (activityDTO.activityType() != null) {
            activity.setActivityType(activityDTO.activityType());
        }
        if (activityDTO.duration() != null) {
            activity.setDuration(activityDTO.duration());
        }
        if (activityDTO.caloriesBurned() != null) {
            activity.setCaloriesBurned(activityDTO.caloriesBurned());
        }

        activity.setUpdatedAt(LocalDateTime.now());
        activityRepo.save(activity);
        return activityMapper.toActivityResponseDTO(activity);
    }

    @Transactional
    public String deleteActivity(String id, String userId){
        var activity = activityRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Activity not found."));
        requireOwner(activity, userId);
        activityRepo.delete(activity);
        return "ACTIVITY DELETED";
    }

    public List<Activity> findActivitythroughUserId(String user_id){
        return activityRepo.findByUsers_Id(user_id);
    }

    private void requireOwner(Activity activity, String userId) {
        if (!activity.getUsers().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You cannot access another user's activity.");
        }
    }
}

package com.ProjectOne.Fitease.controllers;

import com.ProjectOne.Fitease.models.Activity;
import com.ProjectOne.Fitease.models.ActivityDTO;
import com.ProjectOne.Fitease.models.ActivityResponseDTO;
import com.ProjectOne.Fitease.models.ActivityType;
import com.ProjectOne.Fitease.service.ActvityService;
import com.ProjectOne.Fitease.config.JwtAuthenticationInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityControllers {
    private final ActvityService actvityService;

    @PostMapping("/create")
    public ActivityResponseDTO createActivity(
            @RequestBody ActivityDTO activityDTO,
            HttpServletRequest request
    ){
        return actvityService.createActivity(activityDTO, authenticatedUserId(request));
    }

    @GetMapping("/read")
    public List<ActivityResponseDTO> readActivity(HttpServletRequest request){
        return actvityService.readActivity(authenticatedUserId(request));
    }
    @GetMapping("/readall")
    public List<Activity> readActivityall(HttpServletRequest request){
        return actvityService.readActivityall(authenticatedUserId(request));
    }

    @GetMapping("/mine")
    public List<Activity> readMyActivities(HttpServletRequest request){
        return actvityService.findActivitythroughUserId(authenticatedUserId(request));
    }

    @GetMapping("/types")
    public ActivityType[] activityTypes(){
        return ActivityType.values();
    }

    @PostMapping("/edit/{id}")
    public ActivityResponseDTO updateActivity(
            @PathVariable String id,
            @RequestBody ActivityDTO activityDTO,
            HttpServletRequest request
    ){
        return actvityService.updateActivity(id, activityDTO, authenticatedUserId(request));
    }

    @DeleteMapping("/delete/{id}")
    public String deleteActivity(@PathVariable String id, HttpServletRequest request){
        return actvityService.deleteActivity(id, authenticatedUserId(request));
    }

    @GetMapping("/user/{user_id}")
    public List<Activity> giveActivityByUser(
            @PathVariable("user_id") String id,
            HttpServletRequest request
    ){
        if (!id.equals(authenticatedUserId(request))) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You cannot access another user's activities.");
        }
        return actvityService.findActivitythroughUserId(id);
    }

    private String authenticatedUserId(HttpServletRequest request) {
        return (String) request.getAttribute(JwtAuthenticationInterceptor.AUTHENTICATED_USER_ID);
    }
}

package com.ProjectOne.Fitease.controllers;

import com.ProjectOne.Fitease.models.Activity;
import com.ProjectOne.Fitease.models.ActivityDTO;
import com.ProjectOne.Fitease.models.ActivityResponseDTO;
import com.ProjectOne.Fitease.service.ActvityService;
import com.ProjectOne.Fitease.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityControllers {
    private final ActvityService actvityService;

    @PostMapping("/create")
    public ActivityResponseDTO createActivity(@RequestBody ActivityDTO activityDTO){
        return actvityService.createActivity(activityDTO);
    }

    @GetMapping("/read")
    public List<ActivityResponseDTO> readActivity(){
        return actvityService.readActivity();
    }
    @GetMapping("/readall")
    public List<Activity> readActivityall(){
        return actvityService.readActivityall();
    }

    @PostMapping("/edit/{id}")
    public ActivityResponseDTO updateActivity(@PathVariable String id, @RequestBody ActivityDTO activityDTO){
        return actvityService.updateActivity(id,activityDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteActivity(@PathVariable String id){
        if(actvityService.deleteActivity(id)!=null){
            return "Entry deleted successfully";
        }

        return "entry doesnot exist";

    }

    @GetMapping("/user/{user_id}")
    public List<Activity> giveActivityByUser(@PathVariable("user_id") String id){
        return actvityService.findActivitythroughUserId(id);
    }

}

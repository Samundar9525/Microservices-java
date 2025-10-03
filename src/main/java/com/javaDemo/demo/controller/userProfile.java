package com.javaDemo.demo.controller;

import com.javaDemo.demo.models.userProfileModel;
import com.javaDemo.demo.services.profileServices;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@Tag(name = "User Profile API", description = "Endpoints for user profile management")
public class userProfile {
    final profileServices profileServices;

    @Autowired
    userProfile(profileServices profileServices) {
        //constructor with DI of the service class
        this.profileServices = profileServices;
    }

    @GetMapping("/profiles")
    public List<userProfileModel> getProfiles() {
        return profileServices.showProfile();
    }

    @GetMapping("profiles/{userId}")
    public Optional<userProfileModel> getProfileById(@PathVariable int userId) {
        return profileServices.getProfileById(userId);
    }

    @PostMapping("/profiles")
    public userProfileModel addProfile(@RequestBody userProfileModel user) {
        return profileServices.addProfile(user);
    }

    @PatchMapping("/profiles/{userId}")
    public Optional<userProfileModel> updateProfileData(@PathVariable int userId, @RequestBody userProfileModel userData) {
        return profileServices.updateProfileField(userId, userData);
    }

    @PutMapping("/profiles/{userId}")
    public Optional<userProfileModel> updateProfile(@PathVariable int userId, @RequestBody userProfileModel userData) {
        return profileServices.updateProfile(userId, userData);
    }

    @DeleteMapping("/profiles")
    public void deleteProfile(@PathVariable int userId) {
        profileServices.deleteProfile(userId);
    }

}

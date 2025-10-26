package com.userprofile.controller;

import com.userprofile.service.IUserProfileService;
import jakarta.validation.Valid;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.userprofile.model.UserProfile;


import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user-profile")
public class UserProfileController {

    @Autowired
    private IUserProfileService userProfileService;
    private MongoTemplate mongoTemplate;


    @PostMapping(value = "/createUser", produces = "application/json", consumes = "application/json")
    public ResponseEntity<?> createUserProfile(@Valid @RequestBody UserProfile userProfile) {
        try {
            UserProfile created = userProfileService.createUserProfile(userProfile);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("User Profile Service is running!");
    }
}

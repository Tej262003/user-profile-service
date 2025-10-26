package com.userprofile.service;

import com.userprofile.commons.IRandomValues;
import com.userprofile.model.UserProfile;
import com.userprofile.repository.UserProfileRepository;
import com.userprofile.commons.RandomValues;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileService implements IUserProfileService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private IRandomValues randomValues;


    @Override
    public UserProfile createUserProfile(UserProfile userProfile) {
        // Check if username or email already exists
        userProfile.setUserId(randomValues.generateUserId());
        return userProfileRepository.save(userProfile);
    }
}

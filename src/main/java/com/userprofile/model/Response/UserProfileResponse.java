package com.userprofile.model.Response;

import com.userprofile.model.Common.Address;
import com.userprofile.model.UserProfile;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponse {
    private UUID id;
    private String username;
    private String email;
    private Address address;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String dateOfBirth;
    private String gender;

//    public UserProfileResponse(UserProfile userProfile) {
//        this.id = userProfile.getId();
//        this.username = userProfile.getUsername();
//        this.email = userProfile.getEmail();
//        this.address = userProfile.getAddress();
//        this.firstName = userProfile.getFirstName();
//        this.lastName = userProfile.getLastName();
//        this.phoneNumber = userProfile.getPhoneNumber();
//        this.dateOfBirth = userProfile.getDateOfBirth();
//        this.gender = userProfile.getGender();
//    }
}


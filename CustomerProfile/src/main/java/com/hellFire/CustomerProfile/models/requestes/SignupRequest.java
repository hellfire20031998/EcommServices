package com.hellFire.CustomerProfile.models.requestes;

import lombok.Data;
import lombok.NonNull;

@Data
public class SignupRequest {
    @NonNull
    private String username;
    @NonNull
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
}

package com.hellFire.CustomerProfile.models.requestes;

import lombok.Data;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class LoginRequest {
    @NonNull
    public String username;
    @NonNull
    public String password;
}

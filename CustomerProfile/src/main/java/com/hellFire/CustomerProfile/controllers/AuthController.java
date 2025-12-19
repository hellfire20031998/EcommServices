package com.hellFire.CustomerProfile.controllers;

import com.hellFire.CustomerProfile.models.requestes.SignupRequest;
import com.hellFire.CustomerProfile.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private CustomerService customerService;

    public ResponseEntity<?> signUp(@RequestBody SignupRequest request){
        try{

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

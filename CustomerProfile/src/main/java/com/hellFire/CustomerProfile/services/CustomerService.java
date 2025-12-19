package com.hellFire.CustomerProfile.services;

import com.hellFire.CustomerProfile.models.CustomerDetails;
import com.hellFire.CustomerProfile.models.requestes.LoginRequest;
import com.hellFire.CustomerProfile.repositories.CustomerDetailsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerDetailsRepository customerDetailsRepository;

    public void login(LoginRequest request){
        try{


        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public

    public CustomerDetails findCustomerByEmail(String username){
        return customerDetailsRepository.findByUsername(username);
    }
}

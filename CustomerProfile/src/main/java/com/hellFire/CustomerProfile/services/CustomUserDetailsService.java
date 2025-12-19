package com.hellFire.CustomerProfile.services;

import com.hellFire.CustomerProfile.models.CustomerDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private CustomerService customerService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        CustomerDetails customerDetails = customerService.findCustomerByEmail(username);
        if (customerDetails == null) {
            throw new UsernameNotFoundException(username);
        }
        return new CustomUserDetails(customerDetails);


    }
}

package com.hellFire.CustomerProfile.services;

import com.hellFire.CustomerProfile.models.CustomerDetails;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {

    private CustomerDetails customerDetails;

    public CustomUserDetails(CustomerDetails customerDetails) {
        this.customerDetails = customerDetails;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return customerDetails.getRoles().stream().map(role -> new SimpleGrantedAuthority(role.name())).collect(Collectors.toSet());
    }

    @Override
    public @Nullable String getPassword() {
        return customerDetails.getPassword();
    }

    @Override
    public String getUsername() {
        return customerDetails.getUsername();
    }
}

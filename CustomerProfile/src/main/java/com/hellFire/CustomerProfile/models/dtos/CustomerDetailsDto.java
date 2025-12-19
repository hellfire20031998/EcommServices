package com.hellFire.CustomerProfile.models.dtos;

import com.hellFire.CustomerProfile.models.Enum.Role;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Data
public class CustomerDetailsDto extends BaseEntityDto{
    private Long id;

    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    private Set<Role> roles;
}

package com.hellFire.CustomerProfile.models;

import com.hellFire.CustomerProfile.models.Enum.Role;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "customer_details")
public class CustomerDetails extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private Set<Role> roles;
}

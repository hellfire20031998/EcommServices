package com.hellFire.CustomerProfile.repositories;

import com.hellFire.CustomerProfile.models.CustomerDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerDetailsRepository extends JpaRepository<CustomerDetails, Long> {
    CustomerDetails findByUsername(String username);
}

package com.hellFire.CustomerProfile.mappers;

import com.hellFire.CustomerProfile.models.CustomerDetails;
import com.hellFire.CustomerProfile.models.dtos.CustomerDetailsDto;
import com.hellFire.CustomerProfile.models.requestes.SignupRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerDetailsMapper {
    CustomerDetailsDto toDto(CustomerDetails customerDetails);
    CustomerDetails toEntity(CustomerDetailsDto customerDetailsDto);
    CustomerDetails createEntity(SignupRequest signupRequest, @MappingTarget CustomerDetails customerDetails);
}

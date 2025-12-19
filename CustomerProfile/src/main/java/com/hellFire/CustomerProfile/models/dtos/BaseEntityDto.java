package com.hellFire.CustomerProfile.models.dtos;

import lombok.Data;

import java.util.Date;

@Data
public class BaseEntityDto {
    private Date createdAt;
    private Date updatedAt;
    private boolean deleted;
}

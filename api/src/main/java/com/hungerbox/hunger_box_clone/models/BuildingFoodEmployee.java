package com.hungerbox.hunger_box_clone.models;

import jakarta.persistence.Entity;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public abstract class BuildingFoodEmployee extends BaseModel {

    private String name;
    private String email;
    private String phoneNumber;
    private Date joinedDate;
    private Date exitDate;
    private RoleType roleType;

}

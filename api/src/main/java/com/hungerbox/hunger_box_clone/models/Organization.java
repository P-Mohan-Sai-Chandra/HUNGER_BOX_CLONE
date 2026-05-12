package com.hungerbox.hunger_box_clone.models;

import jakarta.persistence.Entity;
import lombok.Data;

import java.util.Date;
@Data
@Entity
public class Organization extends BaseModel {

    private String organizationName;
    private String organizationCode;
    private Date  registrationDate;
    private Date exitDate;

}

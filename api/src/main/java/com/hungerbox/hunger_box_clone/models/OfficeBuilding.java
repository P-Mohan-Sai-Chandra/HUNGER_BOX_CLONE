package com.hungerbox.hunger_box_clone.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class OfficeBuilding extends BaseModel {

    @ManyToOne
    private Organization organization;
    private String buildingNumber;
    private String buildingAddress;

}

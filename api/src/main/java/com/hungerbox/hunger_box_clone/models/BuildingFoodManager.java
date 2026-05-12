package com.hungerbox.hunger_box_clone.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class BuildingFoodManager extends BuildingFoodEmployee {

    @ManyToOne
    private OfficeBuilding building;
    private Date check_date_time;
    private Date check_out_time;


}

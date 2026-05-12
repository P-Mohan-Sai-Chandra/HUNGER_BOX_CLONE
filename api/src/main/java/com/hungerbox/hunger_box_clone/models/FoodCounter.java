package com.hungerbox.hunger_box_clone.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class FoodCounter extends  BaseModel{

    private String counterName;
    @ManyToOne
    private OfficeBuilding building;
    private int floorNumber;
    private CounterStatus status;
}

package com.hungerbox.hunger_box_clone.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

import java.util.Date;

@Entity
public class BuildingFoodServer extends BuildingFoodEmployee {

    @ManyToOne
    private FoodCounter counter;
    @OneToOne
    private BuildingFoodEmployee employee;
    private Date check_in_time;
    private Date check_out_time;

}

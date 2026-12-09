package com.example.bean_demo.beans;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Vehicle {

    private String name;

    // Initialize the bean after dependency injection
    @PostConstruct
    public void init() {
        //this.name = "Vehicle";
    }

}

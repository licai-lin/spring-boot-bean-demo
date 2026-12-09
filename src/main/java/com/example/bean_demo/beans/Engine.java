package com.example.bean_demo.beans;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Engine {

    private String name;
    private Double power;

    public void start() {
        System.out.println(name + " started with power " + power + " hp");
    }

    @PostConstruct
    public void init() {
        this.name = "EngineX";
        this.power = 100.0;

    }

}

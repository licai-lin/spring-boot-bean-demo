package com.example.bean_demo.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.bean_demo.beans.Engine;

import jakarta.annotation.PostConstruct;

// Component scanning registers this class as a Spring bean named "space_car".
@Component(value = "space_car")
public class SpaceCar {

    // @Autowired tells Spring to look for a bean of type Engine. It finds the
    // bean registered by ApplicationConfig.bean_engine() and sets this private
    // field after the constructor runs and before @PostConstruct. This is field
    // injection, so SpaceCar can use engine directly in drive().
    @Autowired
    private Engine engine;

    // Spring calls this constructor when it creates the SpaceCar bean.
    public SpaceCar() {
        System.out.println("SpaceCar is created");
    }

    // Spring calls this method after dependency injection, so the Engine is ready
    // to use when we print its name and power.
    @PostConstruct
    private void printEngineInfo() {
        System.out.println("Engine: " + engine.getName() + " (" + engine.getPower() + " hp)");
    }

    // Start the injected engine before printing that the SpaceCar is driving.
    public void drive() {
        this.engine.start();
        System.out.println("SpaceCar is driving");

    }

}

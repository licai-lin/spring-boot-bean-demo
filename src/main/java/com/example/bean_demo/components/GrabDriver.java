package com.example.bean_demo.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.example.bean_demo.beans.Driver;

import lombok.Getter;
import lombok.Setter;

// Component scanning registers this class as "grab_driver". Spring shares one
// instance per application context by default.
// Lombok generates public getters and setters. The demo uses setDriver() to
// switch the shared instance to the senior driver.
@Component("grab_driver")
@Getter
@Setter
public class GrabDriver {

    private Driver driver;
    private SpaceCar car;

    // Spring uses the only constructor automatically and selects the junior
    // Driver because ApplicationConfig marks that bean as @Primary.
    public GrabDriver(Driver driver, SpaceCar car) {
        this.driver = driver;
        this.car = car;
    }

    // After construction, Spring calls this method if the qualified junior bean
    // is available. It currently assigns the same driver as the constructor.
    // If no bean matches the qualifier, Spring skips this method.
    @Autowired(required = false)
    public void setPreferDriver(@Qualifier("bean_driver_junior") Driver driver) {
        this.driver = driver;
    }

    // Print the current assignment, then let SpaceCar start its engine and drive.
    public void startRide(){
        System.out.println(driver + " is driving " + car);
        this.car.drive();
         
    }
}

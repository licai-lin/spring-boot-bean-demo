package com.example.bean_demo.util;

import com.example.bean_demo.beans.Vehicle;
import org.springframework.stereotype.Component;

@Component
public class VehiclePrinter {
    private final Vehicle vehicle;

    // Spring looks for beans of type Vehicle. With no @Qualifier on this
    // parameter, it chooses "bean_vehicle" because that bean is marked @Primary.
    // Spring passes the shared singleton Vehicle when it creates this component.
    public VehiclePrinter(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public String readName() {
        // Read the current name from the shared Vehicle. Calling setName()
        // on that same instance changes the value read here.
        return vehicle.getName();
    }
}

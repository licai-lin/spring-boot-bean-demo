package com.example.bean_demo.util;

import com.example.bean_demo.beans.Vehicle;

// VehicleUtil is a plain Java utility class and works without @Component.
public class VehicleUtil {
    // Callers invoke this static method directly and pass a reference to a Vehicle.
    public static String readName(Vehicle vehicle) {
        // Read the current name from the exact Vehicle instance the caller passed.
        return vehicle.getName();
    }
}

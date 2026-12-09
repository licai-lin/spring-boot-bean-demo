package com.example.bean_demo.util;

import com.example.bean_demo.beans.Vehicle;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class VehicleFactory {
    private final ObjectProvider<Vehicle> vehicles;

    // Spring injects an ObjectProvider that resolves a Vehicle on demand.
    // The Vehicle type determines which beans are candidates. The qualifier
    // narrows those candidates to the bean named "prototype_vehicle".
    // Without the qualifier, getObject() selects "bean_vehicle" because it is @Primary.
    public VehicleFactory(@Qualifier("prototype_vehicle") ObjectProvider<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public Vehicle createVehicle() {
        // The provider looks up "prototype_vehicle" when getObject() is called.
        // Because this bean uses SCOPE_PROTOTYPE, each call to createVehicle()
        // returns a new Vehicle with the initial name "Tesla".
        return vehicles.getObject();
    }
}

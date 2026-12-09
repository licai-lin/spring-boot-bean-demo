package com.example.bean_demo.controller;

import com.example.bean_demo.beans.Vehicle;
import com.example.bean_demo.dto.PrototypeVehicle;
import com.example.bean_demo.dto.VehicleName;
import com.example.bean_demo.util.VehicleFactory;
import com.example.bean_demo.util.VehiclePrinter;
import com.example.bean_demo.util.VehicleUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// Component scanning registers this @Controller as a bean. Spring MVC routes
// HTTP GET requests to its @GetMapping methods.
@Controller
public class VehicleController {
    private final Vehicle sharedVehicle;
    private final VehiclePrinter printer;
    private final VehicleFactory factory;

    // Spring injects all three dependencies through the constructor. For the
    // Vehicle parameter, it selects the shared "bean_vehicle" marked @Primary.
    public VehicleController(Vehicle sharedVehicle, VehiclePrinter printer, VehicleFactory factory) {
        this.sharedVehicle = sharedVehicle;
        this.printer = printer;
        this.factory = factory;
    }

    // Render the vehicle demo page with all three results. The name query
    // parameter sets the first prototype Vehicle's name and defaults to "Audi".
    @GetMapping("/")
    public String showDemo(@RequestParam(defaultValue = "Audi2") String name, Model model) {

        model.addAttribute("passedVehicle", passedVehicle());
        model.addAttribute("injectedVehicle", injectedVehicle());
        model.addAttribute("prototype", compareFreshVehicles(name));

        // Thymeleaf renders templates/vehicle-demo.html with these values.
        return "vehicle-demo";
    }

    // @ResponseBody sends the result as JSON for these API routes.
    @GetMapping("/api/vehicles/passed")
    @ResponseBody
    public VehicleName passedVehicle() {
        // Pass the controller's shared Vehicle directly to the static method.
        return new VehicleName(VehicleUtil.readName(sharedVehicle));
    }

    @GetMapping("/api/vehicles/injected")
    @ResponseBody
    public VehicleName injectedVehicle() {
        // VehiclePrinter reads from the same singleton through its own injected reference.
        return new VehicleName(printer.readName());
    }

    @GetMapping("/api/vehicles/prototype")
    @ResponseBody
    public PrototypeVehicle prototypeVehicles(@RequestParam(defaultValue = "Audi") String name) {
        return compareFreshVehicles(name);
    }

    private PrototypeVehicle compareFreshVehicles(String name) {
        // Each factory call gets a fresh prototype Vehicle. Renaming the first
        // leaves the second with its initial name, "Tesla".
        var first = factory.createVehicle();
        var second = factory.createVehicle();
        first.setName(name);

        // For objects, == checks whether both variables point to the same instance.
        return new PrototypeVehicle(first.getName(), second.getName(), first == second);
    }
}

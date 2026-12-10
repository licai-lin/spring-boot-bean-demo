package com.example.bean_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.bean_demo.beans.Driver;
import com.example.bean_demo.beans.Vehicle;
import com.example.bean_demo.components.GrabDriver;
import com.example.bean_demo.components.SpaceCar;

// This annotation tells Spring Boot to configure the app and scan this package
// and its subpackages for Spring components, including ApplicationConfig.
@SpringBootApplication
public class BeanDemoApplication {

	// Java starts the program here. Static lets Java call this method without
	// creating an instance of this class. The args array holds command-line
	// arguments.
	public static void main(String[] args) {
		// Start Spring Boot and get the application context, which manages objects
		// called beans. With var, Java infers the variable's type from the value
		// assigned.
		var context = SpringApplication.run(BeanDemoApplication.class, args);

		// The new keyword creates a Vehicle directly. Its name starts as null
		// (no value), so getName() returns null and println prints it as text.
		var vehicle = new Vehicle();
		System.out.println("my vehicle name is " + vehicle.getName());

		// setName() updates this object's name. getName() reads it back.
		vehicle.setName("Audi");
		System.out.println("my vehicle name is " + vehicle.getName());

		// Look up the Spring-managed vehicle by type. Vehicle.class represents the
		// Vehicle type. ApplicationConfig gives this bean the initial name "Tesla".
		var beanVehicleRef = context.getBean(Vehicle.class);
		System.out.println("my vehicle name is (default value): " + beanVehicleRef.getName());

		// change the default value of the shared bean from "Tesla" to "Tesla 2".
		beanVehicleRef.setName("Tesla 2");

		// Look up the same shared bean again. Its name is now "Tesla 2".
		var beanVehicleRef2 = context.getBean(Vehicle.class);
		System.out.println("my vehicle name is (NOT default value): " + beanVehicleRef2.getName());

		var beanVehicleRef3_byName = context.getBean("bean_vehicle", Vehicle.class);

		// Looking up the bean by name returns the same shared Vehicle, so its name is
		// still "Tesla 2".
		System.out.println("my vehicle name is (NOT default value): " + beanVehicleRef3_byName.getName());

		// Spring discovers SpaceCar through @Component, registers it as "space_car",
		// and injects the Engine bean from ApplicationConfig. Look up the bean by
		// name and expected type, then call drive() to start its engine and print
		// "SpaceCar is driving".
		var spaceCar = context.getBean("space_car", SpaceCar.class);
		spaceCar.drive();

		// Look up the shared GrabDriver bean by name and expected type.
		// Spring has already injected the junior driver, so the first message shows "junior".
		var grabDriver = context.getBean("grab_driver", GrabDriver.class);
		System.out.println("I am a " + grabDriver.getDriver().getGrade() + " driver.");

		// Look up the senior Driver bean and assign it to the same GrabDriver instance.
		grabDriver.setDriver(context.getBean("bean_driver_senior", Driver.class));

		// Read the assigned driver's grade again. It now prints "senior".
		System.out.println("I am a " + grabDriver.getDriver().getGrade() + " driver.");


		// startRide() prints the current assignment and calls the car's drive() method.
		grabDriver.startRide();

	}

}

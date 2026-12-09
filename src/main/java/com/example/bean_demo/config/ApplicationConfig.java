package com.example.bean_demo.config;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.example.bean_demo.beans.Vehicle;

// This annotation tells Spring that this class contains bean definitions.
@Configuration
public class ApplicationConfig {

    // After Spring Boot starts, you can look up these beans anywhere in the app
    // where you have access to its application context. In BeanDemoApplication,
    // SpringApplication.run(...) returns that context.

    // @Bean tells Spring to call this method and manage the object it returns.
    // Spring uses the method name as the bean name by default. Pass the name
    // and the expected type to getBean() to retrieve the Vehicle.
    // Vehicle vehicle = context.getBean("bean_vehicle", Vehicle.class);
    // @Primary makes this the default Vehicle when Spring looks it up by type.
    @Bean
    @Primary
    Vehicle bean_vehicle() {
        return createDefaultVehicle();
    }

    // Prototype scope creates a fresh Vehicle on each lookup.
    // Vehicle fresh = context.getBean("prototype_vehicle", Vehicle.class);
    @Bean
    @Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    Vehicle prototype_vehicle() {
        return createDefaultVehicle();
    }

    private Vehicle createDefaultVehicle() {
        var vehicle = new Vehicle();

        // Set the starting name before handing the new object to Spring.
        vehicle.setName("Tesla");
        return vehicle;
    }

    // A bean can also be a String. Spring registers this greeting as "say_hello".
    // String greeting = context.getBean("say_hello", String.class);
    @Bean
    String say_hello() {
        return "Hello World";
    }

    // Integer is the object type for an int. Java automatically wraps the
    // number 18 in an Integer, which Spring registers as "get_lucky_number".
    // Integer number = context.getBean("get_lucky_number", Integer.class);
    @Bean
    Integer get_lucky_number() {
        return 18;
    }
}

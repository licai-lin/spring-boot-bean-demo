package com.example.bean_demo.config;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.example.bean_demo.beans.Vehicle;
import com.example.bean_demo.beans.Vehicle2;

// This annotation tells Spring that this class contains bean definitions.
@Configuration
public class ApplicationConfig {

    // After Spring Boot starts, you can look up these beans anywhere in the app
    // where you have access to its application context. In BeanDemoApplication,
    // SpringApplication.run(...) returns that context.

    // @Bean registers a bean using the method name by default. An explicit name
    // in getBean() selects the bean registered by the matching @Bean method.
    // The bean's scope determines when Spring runs that method and whether it
    // reuses the returned Vehicle.
    // Vehicle vehicle = context.getBean("bean_vehicle", Vehicle.class);
    //
    // @Primary makes bean_vehicle the default for a lookup of a single Vehicle by
    // type.
    // For example, context.getBean(Vehicle.class) returns bean_vehicle when both
    // bean_vehicle and prototype_vehicle match.
    //
    // Singleton scope decides how many instances Spring creates. Omitting @Scope
    // is equivalent to writing @Scope(ConfigurableBeanFactory.SCOPE_SINGLETON).
    // Spring runs bean_vehicle() once per application context, normally at startup,
    // and returns the same Vehicle on each lookup.
    @Bean
    @Primary
    Vehicle bean_vehicle() {
        return createDefaultVehicle();
    }

    // With prototype scope, Spring runs prototype_vehicle() on each lookup
    // and returns a fresh Vehicle.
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

    @Bean
    @Primary
    Vehicle2 bean_vehicle_2() {
        return new Vehicle2();
    }
}

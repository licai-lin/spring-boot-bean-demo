package com.example.bean_demo.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import com.example.bean_demo.beans.Driver;
import com.example.bean_demo.beans.Engine;
import com.example.bean_demo.beans.Person;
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

    // @Bean(name = ...) sets the lookup name explicitly.
    // @Description records metadata about the bean. The new Person starts with
    // its name and vehicle fields set to null.
    @Bean(name = "person_bean_plain")
    @Description("A plain Person bean with no explicit configuration")
    Person person_bean_plain() {
        var person = new Person();
        return person;
    }

    // @Qualifier selects prototype_vehicle. Spring creates a fresh Vehicle when
    // it constructs this singleton Person, which keeps that same Vehicle.
    //
    // This is the only @Primary Person bean, so context.getBean(Person.class)
    // returns it.
    @Bean(name = "person_bean_with_prototype_vehicle")
    @Primary
    @Description("A Person bean wired with the prototype Vehicle")
    Person person_bean_with_prototype_vehicle(
            @Qualifier("prototype_vehicle") Vehicle vehicle) {
        var person = new Person();
        person.setVehicle(vehicle);
        return person;
    }

    // With @Configuration's default proxying, Spring intercepts the call to
    // prototype_vehicle() and looks up the bean in the container. The prototype
    // scope gives this singleton Person its own Vehicle when Spring creates it.
    @Bean(name = "person_bean_with_prototype_vehicle_direct_call")
    @Description("A Person bean wired with the prototype Vehicle through a direct bean method call")
    Person person_bean_with_prototype_vehicle_direct_call() {
        var person = new Person();
        var vehicle = prototype_vehicle();
        person.setVehicle(vehicle);
        return person;
    }

    @Bean
    Engine bean_engine() {
        return new Engine();
    }

    @Bean(name = "bean_driver_junior")
    @Primary
    Driver bean_driver_junior() {
        var driver = new Driver();
        driver.setGrade("junior");
        return driver;
    }

    @Bean(name = "bean_driver_senior")
    Driver bean_driver_senior() {
        var driver = new Driver();
        driver.setGrade("senior");
        return driver;
    }
}

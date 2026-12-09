package com.example.bean_demo.beans;

import org.springframework.beans.factory.InitializingBean;
// import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;

/**
 * A vehicle used to demonstrate Spring bean registration and lookup.
 *
 * InitializingBean is a Spring interface that defines afterPropertiesSet().
 * Lombok generates getName() and setName(String) when Java compiles this class.
 *
 * Bean registration
 * This example shows two ways to register a Spring bean of type Vehicle2.
 * - Put @Bean on a method. Spring calls ApplicationConfig.bean_vehicle_2()
 *   and manages the returned instance under the name bean_vehicle_2.
 * - Put @Component on the class. Spring finds Vehicle2 during component
 *   scanning and registers a bean named vehicle2.
 *
 * With @Component commented out, only the @Bean registration is active.
 * Uncomment @Component and its import to register both beans.
 *
 * Component bean name
 * Use @Component(value = "vehicle2") or @Component("vehicle2") to set the name
 * explicitly. With plain @Component, Spring uses the same name by lowercasing
 * the first letter of Vehicle2.
 *
 * Lookup by type
 * Both beans have the same Java type. The call context.getBean(Vehicle2.class)
 * returns bean_vehicle_2 because its @Bean method has @Primary. If both beans
 * are registered and you remove @Primary, that lookup throws
 * NoUniqueBeanDefinitionException because Spring finds two matches.
 *
 * Lookup by name
 * An explicit bean name determines which bean Spring returns. When @Component
 * is enabled, context.getBean("vehicle2", Vehicle2.class) returns the component
 * bean, even though bean_vehicle_2 is marked @Primary.
 */
@Getter
@Setter
// @Component(value = "vehicle2")
public class Vehicle2 implements InitializingBean {

    // Each Vehicle2 object has its own name. The field starts as null
    // until a value is assigned to it.
    private String name;

    // When Spring manages a Vehicle2 as a bean, it calls init() after supplying
    // any dependencies. @PostConstruct tells Spring which method to call.
    @PostConstruct
    public void init() {
        // Uncomment the next line to set this object's name during initialization.
        // this.name = "SpaceCar";
    }

    // Spring calls this method after init(). @Override asks Java to check
    // that this method matches the one declared by InitializingBean.
    @Override
    public void afterPropertiesSet() throws Exception {
        // this.name = "SpaceCar";
    }

}

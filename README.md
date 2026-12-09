# Spring Bean Demo

A small Spring Boot app that demonstrates bean registration, constructor injection, and the difference between singleton and prototype scope. It includes a Thymeleaf page and three JSON endpoints for trying the examples.

## Run locally

The project is configured for JDK 27 and Spring Boot 4.2.0. Use the included Maven Wrapper from the project root.

```bash
./mvnw spring-boot:run
```

On Windows, run `mvnw.cmd spring-boot:run`.

Open [the demo page](http://localhost:8080/). Enter a name in **Create fresh vehicles** and select **Run comparison**. The first vehicle takes the entered name, the second keeps `Tesla`, and **Same object?** shows **No**.

## What the demo shows

| Example | What happens |
| --- | --- |
| Pass a vehicle | The controller passes its shared `Vehicle` to the static method `VehicleUtil.readName()`. |
| Inject a vehicle | Spring gives `VehiclePrinter` the same singleton through its constructor. `@Primary` makes `bean_vehicle` the default when Spring resolves a `Vehicle` by type. |
| Create fresh vehicles | `VehicleFactory` uses `@Qualifier` to select `prototype_vehicle`. Its `ObjectProvider<Vehicle>` gets a new instance on each call to `getObject()`. |

At startup, `BeanDemoApplication` changes the shared vehicle's name from `Tesla` to `Tesla 2`. Both singleton examples read `Tesla 2` after startup.

## JSON endpoints

| GET path | Result |
| --- | --- |
| `/api/vehicles/passed` | The shared vehicle's name, read by the static utility. |
| `/api/vehicles/injected` | The same name, read through the injected `VehiclePrinter`. |
| `/api/vehicles/prototype?name=Volvo` | `{"firstName":"Volvo","secondName":"Tesla","sameInstance":false}` |

## Source and tests

- [ApplicationConfig.java](src/main/java/com/example/bean_demo/config/ApplicationConfig.java) defines the beans and their scopes.
- [VehicleController.java](src/main/java/com/example/bean_demo/controller/VehicleController.java) serves the demo page and JSON endpoints.
- [VehicleFactory.java](src/main/java/com/example/bean_demo/util/VehicleFactory.java) looks up prototype vehicles on demand.

Run the application context smoke test with `./mvnw test`, or `mvnw.cmd test` on Windows.

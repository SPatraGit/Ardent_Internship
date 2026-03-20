package com.sp.DI_Setter.javabased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean
	public Engine engine() {
        Engine engine = new Engine();
        engine.setType("Diesel");
        return engine;
    }
	 @Bean
	    public Car car() {
	        Car car = new Car();
	        car.setEngine(engine());
	        return car;
	    }
}

package com.javabased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean
	public Car getobj() {
		Car c = new Car();
		c.setCar_name("Maruti Suzuki");
		c.setCar_no(952056);
		return c;
	}
	
	@Bean
	public Engine getobj1() {
		Engine e = new Engine();
		e.setModel_name("XYZ");
		return e;
	}
}

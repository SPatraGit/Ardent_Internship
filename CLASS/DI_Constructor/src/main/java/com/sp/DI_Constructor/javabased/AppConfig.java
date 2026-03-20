package com.sp.DI_Constructor.javabased;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Bean
	public College college() {
		return new College(101);
	}
	@Bean
	public Student student() {
		return new Student(college());
	}
}

package com.xmlbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/xmlbased/beans.xml");
		
		Car car = context.getBean("car", Car.class);
		car.display();
		
		Engine en = context.getBean("engine", Engine.class);
		en.display();
	}
}
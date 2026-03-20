package com.sp.BeanLifeCycle.annotationbased;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Client {
	 public static void main(String[] args) {
	        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("com/sp/BeanLifeCycle/annotationbased/spring.xml");

	        context.close();
	    }
}
package com.sp.BeanLifeCycle.xmlbased;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Client {
	public static void main(String[] args) {
        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("com/sp/BeanLifeCycle/xmlbased/spring.xml");
        context.close();
    }
}
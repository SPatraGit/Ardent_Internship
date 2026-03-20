package com.sp.BeanLifeCycle.interfacebased;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Client {
	public static void main(String[] args) throws Exception {

        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("com/sp/BeanLifeCycle/interfacebased/spring.xml");

        context.close();
    }
}
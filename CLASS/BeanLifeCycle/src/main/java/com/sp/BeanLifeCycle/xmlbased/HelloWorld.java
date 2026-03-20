package com.sp.BeanLifeCycle.xmlbased;

public class HelloWorld {
	public void init() {
        System.out.println("Bean initialized using XML");
    }
    public void destroy() {
        System.out.println("Bean destroyed using XML");
    }
}

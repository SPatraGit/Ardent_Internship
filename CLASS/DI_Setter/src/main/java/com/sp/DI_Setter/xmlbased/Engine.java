package com.sp.DI_Setter.xmlbased;

public class Engine {
	private String type;

    public Engine() {
        System.out.println("Engine object created");
    }

    public void setType(String type) {
        this.type = type;
    }

    public void start() {
        System.out.println("Engine type: " + type);
    }
}

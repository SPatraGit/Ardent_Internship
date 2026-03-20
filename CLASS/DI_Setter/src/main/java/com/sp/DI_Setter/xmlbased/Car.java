package com.sp.DI_Setter.xmlbased;

public class Car {
	private Engine engine;

    public Car() {
        System.out.println("Car object created");
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Car is running...");
    }
}

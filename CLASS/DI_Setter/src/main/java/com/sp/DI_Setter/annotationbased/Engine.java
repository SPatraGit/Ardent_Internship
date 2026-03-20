package com.sp.DI_Setter.annotationbased;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Engine {
	@Value("Diesel")
	private String type;

    public void setType(String type) {
        this.type = type;
    }

    public void start() {
        System.out.println("Engine Type: " + type);
    }
}

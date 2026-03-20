package com.sp.DI_Constructor.annotationbased;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class College {
	private int id;
	
	public College(@Value("101") int id){
        this.id = id;
    }
	
	public void start() {
        System.out.println("ID is: " + id);
    }
}
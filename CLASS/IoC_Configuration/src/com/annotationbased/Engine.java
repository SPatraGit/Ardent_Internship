package com.annotationbased;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Engine {
	@Value("XYZ")
	private String model_name;

	public String getModel_name() {
		return model_name;
	}

	public void setModel_name(String model_name) {
		this.model_name = model_name;
	}

	@Override
	public String toString() {
		return "Engine [model_name=" + model_name + "]";
	}
	public void display() {
		System.out.println("Engine Model Name: "+model_name);
	}
}
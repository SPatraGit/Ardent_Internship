package com.annotationbased;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Car {
	@Value("Maruti Suzuki")
	private String car_name;
	
	@Value("952056")
	private int car_no;
	
	public String getCar_name() {
		return car_name;
	}
	public void setCar_name(String car_name) {
		this.car_name = car_name;
	}
	public int getCar_no() {
		return car_no;
	}
	public void setCar_no(int car_no) {
		this.car_no = car_no;
	}
	@Override
	public String toString() {
		return "Car [car_name=" + car_name + ", car_no=" + car_no + "]";
	}
	
	public void display() {
		System.out.println("Car Name: "+car_name);
		System.out.println("Car Number: "+car_no);
	}
}
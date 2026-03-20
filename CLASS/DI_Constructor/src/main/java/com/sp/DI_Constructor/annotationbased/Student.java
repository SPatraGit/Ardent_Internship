package com.sp.DI_Constructor.annotationbased;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	private College college;
	
	@Autowired
	 public Student (College college) {
	        this.college = college;
	    }
	
	 public void display() {
	        System.out.println("College is XYZ");
	        college.start();
	    }
}
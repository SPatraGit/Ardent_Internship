package com.sp.DI_Constructor.javabased;

public class Student {
	private College college;
	
	 public Student (College college) {
	        this.college = college;
	    }
	
	 public void display() {
	        System.out.println("College is XYZ");
	        college.start();
	    }
}
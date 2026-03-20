package com.sp.DI_Constructor.javabased;

public class College {
	private int id;
	
	public College(int id){
        this.id = id;
    }
	
	public void start() {
        System.out.println("ID is: " + id);
    }
}
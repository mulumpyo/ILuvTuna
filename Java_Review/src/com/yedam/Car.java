package com.yedam;

public class Car {
	
	private String model;
	private static Car instance;
	
	public void drive() {
		System.out.println(model + " 운행");
	}
	
	
	public Car(String model) {
		this.model = model;
	}
	

	public static Car getInstance(String model) {
		if (instance == null) {
			instance = new Car(model);
		}
		return instance;
	}


	public String getModel() {
		return model;
	}


	public void setModel(String model) {
		this.model = model;
	}
	
}

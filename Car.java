package com.nit.Car_HAS_A_Engine;

public class Car{
	private String company;
	private String model;
	private Engine engine;
	
	public Car(String company, String model, Engine engine) {
		this.company = company;
		this.model = model;
		this.engine = engine;
	}
	
	public String displayCarDetails() {
		return "Car Company : " + company+
				"\nCar Model : " + model +
				"\nEngine Model : " + this.engine.getModel();
	}
}

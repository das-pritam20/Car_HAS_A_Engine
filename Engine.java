package com.nit.Car_HAS_A_Engine;

public class Engine{
	private String engineModel;
	public Engine(String engineModel) {
		this.engineModel = engineModel;
	}
	public String getModel() {
		return engineModel;
	}
	public String displyEngineDetails() {
		return "Engine Model : " + engineModel;
	}
}

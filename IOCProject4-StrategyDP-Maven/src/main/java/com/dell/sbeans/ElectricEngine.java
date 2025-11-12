package com.dell.sbeans;

import org.springframework.stereotype.Component;

@Component("eEngine")
public final class ElectricEngine implements IEngine {
	
	public ElectricEngine() {
		
		System.out.println("ElectricEngine:: 0-param constructor");
	}

	@Override
	public void startEngine() {

		System.out.println("ElectricEngine is started ");
	}

	@Override
	public void stopEngine() {
		System.out.println("ElectricEngine is stopped ");

	}

}

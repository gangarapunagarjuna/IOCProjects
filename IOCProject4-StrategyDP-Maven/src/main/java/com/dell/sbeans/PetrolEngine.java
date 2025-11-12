package com.dell.sbeans;

import org.springframework.stereotype.Component;

@Component("pEngine")
public final class PetrolEngine implements IEngine {
	
	public PetrolEngine() {
		
		System.out.println("PetrolEngine:: 0-param constructor");
	}

	@Override
	public void startEngine() {

		System.out.println("PetrolEngine is started ");
	}

	@Override
	public void stopEngine() {
		System.out.println("PetrolEngine is stopped ");

	}

}

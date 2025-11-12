package com.dell.sbeans;

import org.springframework.stereotype.Component;

@Component("dEngine")
public final class DeiselEngine implements IEngine {
	
	public DeiselEngine() {
		
		System.out.println("DeiselEngine:: 0-param constructor");
	}

	@Override
	public void startEngine() {

		System.out.println("DeiselEngine is started ");
	}

	@Override
	public void stopEngine() {
		System.out.println("DeiselEngine is stopped ");

	}

}

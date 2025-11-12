package com.dell.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("vehicle")
public class Vehicle {
	
	@Autowired
	@Qualifier("pEngine")
	IEngine engine;
	
	
	public void journey(String source, String destination) {
		
		System.out.println("Journey started from : "+source);
		engine.startEngine();
		System.out.println("Journey reached to : "+destination);
		engine.stopEngine();
		
		
		
	}

}

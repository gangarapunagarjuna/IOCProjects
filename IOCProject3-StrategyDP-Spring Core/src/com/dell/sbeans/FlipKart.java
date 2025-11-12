package com.dell.sbeans;

import java.util.Arrays;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("fpkt")
public final class FlipKart {
	
	@Autowired
	@Qualifier("bdart")
	private ICourier courier;
	
	public void setCourier(ICourier courier) {
		
		System.out.println("FlipKart.setCourier()");
		this.courier = courier;
	}

	
	public String shopping(String items[],double prices[]) {
		
		double billAmount=0.0;
		for(double p:prices) {
			
			billAmount=billAmount+p;
		}
			int oid=new Random().nextInt(10000);
			String message=courier.deliver(oid);
		
		return Arrays.toString(items)+" Items with bill amount:"+billAmount+"--- "+message;
		
		
	}
}

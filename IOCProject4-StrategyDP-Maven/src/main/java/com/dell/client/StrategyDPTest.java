package com.dell.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.dell.config.AppConfig;
import com.dell.sbeans.Vehicle;

public class StrategyDPTest {

	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		Vehicle vechile=ctx.getBean("vehicle",Vehicle.class);
		vechile.journey("Hyderbad", "Bangalore");
		
		ctx.close();

	}

}

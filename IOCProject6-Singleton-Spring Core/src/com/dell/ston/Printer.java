package com.dell.ston;

public class Printer {
	
	private static Printer INSTANCE;
	
	private Printer() {
		
		System.out.println("Printer:: 0-param constructor");
	}
	
	
	public static Printer getInstance() {
		
		
		if(INSTANCE==null)
			return INSTANCE=new Printer();
		else
			return INSTANCE;
	}
	
	public void printMessage(String message) {
		
		System.out.println(message);
		
	}
	
	

}

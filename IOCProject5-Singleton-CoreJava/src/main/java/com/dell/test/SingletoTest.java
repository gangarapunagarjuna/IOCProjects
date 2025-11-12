package com.dell.test;

import com.dell.ston.Printer;

public class SingletoTest {

	public static void main(String[] args) {
		

		Printer p1=Printer.getInstance();
		p1.printMessage("Printing the message");
		Printer p2=Printer.getInstance();
		
		System.out.println("P1:"+p1.hashCode()+" "+"p2:"+p2.hashCode());
		System.out.println("p1==p2?:"+(p1==p2));
		
	}

}

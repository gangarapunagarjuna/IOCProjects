package com.dell.sbean;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("wmg")
public class WishMessageGenerator {

	//Field injection
	@Autowired
	private LocalDateTime dateTime;
	
	//Setter Injection
	@Autowired
	public void setDateTime(LocalDateTime dateTime) {
		System.out.println("WishMessageGenerator.setDateTime()");
		this.dateTime = dateTime;
	}
	
	/**
	 * @param dateTime
	 */
	//Constructor Injection
	@Autowired
	public WishMessageGenerator(LocalDateTime dateTime) {
		
		System.out.println("WishMessageGenerator.WishMessageGenerator()");
		this.dateTime = dateTime;
	}
	
	
	//Aribetaory method injection
	
	@Autowired
	public void setLDT(LocalDateTime dateTime) {
		System.out.println("WishMessageGenerator.setLDT()");
		this.dateTime=dateTime;
		
	}
	
	
	public String showWishMessage(String user) {
		
		int hour=dateTime.getHour();
		if (hour<12)
			return "Good Morning :"+user;
		else if(hour<16)
			return "Good Afternoon :"+user;
		else if(hour<20)
			return "Good Evening :"+user;
		else
			 return "Good Night :"+user;
	}


	

}

package com.dell.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.dell.config.AppConfig;
import com.dell.sbeans.SeasonFinder;

public class SeasonFinderTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Statring of the application");
		AnnotationConfigApplicationContext acac=new AnnotationConfigApplicationContext(AppConfig.class);
		
		System.out.println("acac object is:"+acac);
		SeasonFinder seasonFinder= acac.getBean("sf",SeasonFinder.class);
		System.out.println("seasonFinder object:"+seasonFinder);
		
		System.out.println("Finding the season of month");
		String message=seasonFinder.findSeason();
		System.out.println("Season is:"+message);
		
		System.out.println("Finding the weekday or not");
		
		String week=seasonFinder.findWeekDay();
		
		System.out.println("Today Type of day is:"+week);
		
		acac.close();
		
		System.out.println("End of the Application");
		
		
	}

}

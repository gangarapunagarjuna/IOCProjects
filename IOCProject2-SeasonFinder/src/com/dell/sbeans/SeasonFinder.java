package com.dell.sbeans;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class SeasonFinder {
	
	@Autowired
	public LocalDate localDate;
	String weekDay;
	 DayOfWeek dayOfWeek= localDate.now().getDayOfWeek();
	
	public String findWeekDay() {
		
	
		
		
		if(dayOfWeek.toString().equals("SATURDAY")) {
			
			System.out.println("SATURDAY");
			
			return weekDay="WeekEnd";
			
		}else if(dayOfWeek.toString().equals("SUNDAY")) {
			System.out.println("SUNDAY");
			return weekDay="WeekEnd";
			
		}else {
			System.out.println("Today is:"+dayOfWeek.toString());
			return weekDay="WeekDay";
			
		}
		
		/*switch (localDate.now().getDayOfWeek()) {
				
				case MONDAY:
				case TUESDAY:
				case WEDNESDAY:
				case THURSDAY:
				case FRIDAY:
				
					weekDay="WeekDay";
					break;
					
				case SATURDAY:
				case SUNDAY:
					weekDay="WeekEnd";
				default:
					throw new IllegalArgumentException("Unexpected value: " + localDate.now());
				}
				
		return weekDay;*/
	}
	
	public String findSeason() {
		
		String season;
		
		
		int month=localDate.getMonthValue();
		
	      switch (month)
	        {
	            case 1:
	            case 2:
	              season = "Winter";
	              break;
	            case 3:
	            case 4:
	              season = "Spring";
	              break;
	            case 5:
	            case 6:
	              season = "Summer";
	              break;
	            case 7:
	            case 8:
	              season = "Monsoon";
	              break;
	            case 9:
	            case 10:
	            	season="Autumn";
	            	break;
	            case 11:
	            case 12:
	            	season="Pre-winter";
	            	break;
	            default:
	            season = "Bogus Month";
	       }
		
		return season;
	}

}

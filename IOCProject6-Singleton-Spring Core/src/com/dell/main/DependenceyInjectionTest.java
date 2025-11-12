package com.dell.main;

import java.time.LocalDateTime;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.dell.config.AppConfig;
import com.dell.sbean.WishMessageGenerator;
import com.dell.ston.Printer;

public class DependenceyInjectionTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Starting app");
		
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		
			
		WishMessageGenerator wishMessageGenerator= ctx.getBean("wmg",WishMessageGenerator.class);
		WishMessageGenerator wishMessageGenerator1= ctx.getBean("wmg",WishMessageGenerator.class);
		WishMessageGenerator wishMessageGenerator2= ctx.getBean("wmg",WishMessageGenerator.class);
		
		System.out.println(wishMessageGenerator+"  "+wishMessageGenerator1+"  "+wishMessageGenerator2);
		System.out.println("wishMessageGenerator==wishMessageGenerator1 ?"+(wishMessageGenerator==wishMessageGenerator1));
		System.out.println("wishMessageGenerator1==wishMessageGenerator3 ?"+(wishMessageGenerator2==wishMessageGenerator1));
		
		/*String message=wishMessageGenerator.showWishMessage("Nagarjuna");
		System.out.println(message);*/
		
		System.out.println("_________________________");
		
		LocalDateTime ldt1=ctx.getBean("dt",LocalDateTime.class);
		LocalDateTime ldt2=ctx.getBean("dt",LocalDateTime.class);
		
		System.out.println(ldt1.hashCode()+"  "+ldt2.hashCode());
		
		
		LocalDateTime ldt3=ctx.getBean("dt1",LocalDateTime.class);
		LocalDateTime ldt4=ctx.getBean("dt1",LocalDateTime.class);
		
		System.out.println(ldt3.hashCode()+"  "+ldt4.hashCode());
		
	System.out.println("-------------------------------");
	
	Printer p1=ctx.getBean("prn1",Printer.class);
	Printer p2=ctx.getBean("prn1",Printer.class);
	
	System.out.println(p1.hashCode()+"  "+p2.hashCode());
		
	
System.out.println("-------------------------------");
	
	Printer p3=ctx.getBean("prn2",Printer.class);
	Printer p4=ctx.getBean("prn2",Printer.class);
	
	System.out.println(p3.hashCode()+"  "+p4.hashCode());
		ctx.close();
		

	}

}

package com.dell.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.dell.config.AppConfig;
import com.dell.sbean.WishMessageGenerator;

public class DependenceyInjectionTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Starting app");
		
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		
			
		WishMessageGenerator wishMessageGenerator= ctx.getBean("wmg",WishMessageGenerator.class);
		
		String message=wishMessageGenerator.showWishMessage("Nagarjuna");
		System.out.println(message);
		
		ctx.close();
		
		Class c1=WishMessageGenerator.class;
		System.out.println("Class Name:"+c1.getName());
		System.out.println("End of the programme");

	}

}

package com.dell.config;

import java.time.LocalDateTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.dell.ston.Printer;

@Configuration
@ComponentScan(basePackages = "com.dell")
public class AppConfig {
	
	

	/**
	 * 
	 */
	public AppConfig() {
		System.out.println("AppConfig: 0-param constructior ");
	}

	@Bean(name="dt")
	@Scope("singleton")
	public LocalDateTime createLDT() {
		System.out.println("AppConfig.createLDT()");
		
		return LocalDateTime.now();
	}
	
	@Bean(name="dt1")
	@Scope("singleton")
	public LocalDateTime createLDT1() {
		System.out.println("AppConfig.createLDT1()");
		
		return LocalDateTime.now();
	}
	
	@Bean("prn1")
	public Printer createPrinter1() {
		
		return Printer.getInstance();
	}
	
	@Bean("prn2")
	public Printer createPrinter2() {
		
		return Printer.getInstance();
	}
	

}

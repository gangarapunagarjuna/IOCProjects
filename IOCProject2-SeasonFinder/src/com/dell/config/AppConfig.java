package com.dell.config;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.dell.sbeans")
public class AppConfig {

	/**
	 * 
	 */
	public AppConfig() {
		System.out.println("AppConfig.AppConfig()");
	}
	
	@Bean(name="ldt")
	public LocalDate createLD() {
		System.out.println("AppConfig.createLD()");
		
		return LocalDate.now();
	}
	
	

}

package com.dell.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.dell")
public class AppConfig {
	
	public AppConfig() {
		
		System.out.println("AppConfig:: 0-param constructor");
	}

}

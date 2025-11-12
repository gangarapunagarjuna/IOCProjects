package com.dell;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.dell.sbeans.SeasonFinder;

@SpringBootApplication
public class BootProj1DependencyInjectionApplication {

    @Bean(name = "id")
    LocalDate createDate() {
	
	return LocalDate.now();
}

	public static void main(String[] args) {
		
	ApplicationContext ctx=	SpringApplication.run(BootProj1DependencyInjectionApplication.class, args);
	SeasonFinder seasonFinder=ctx.getBean("sf",SeasonFinder.class);
	String seasonName=seasonFinder.findSeason();
	
	System.out.println("Season Name is :"+seasonName);
	((ConfigurableApplicationContext)ctx).close();
	
	
	
	}

}

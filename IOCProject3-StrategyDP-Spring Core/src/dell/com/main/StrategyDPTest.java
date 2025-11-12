package dell.com.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.dell.config.AppConfig;
import com.dell.sbeans.FlipKart;

public class StrategyDPTest {

	public static void main(String[] args) {

		
		//Create the IOC Container
		
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		
		FlipKart flipKart=ctx.getBean("fpkt",FlipKart.class);
		
		//Invike the businees method
		
		String resultMessage=flipKart.shopping(new String[] {"Kurta","Panjama","Attar"},
				                               new double[] {1472.0,800.0,300.0});
		
		System.out.println("resultMessage:  "+resultMessage);
		ctx.close();
	}

}

package com.pack.Config;

import java.util.HashMap;
import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import com.pack.Model.Plan;

@Component
@ComponentScan("com.pack")
@Configuration
public class PlanConfig {
	
	@Bean
	@Primary
	public Map<String,Plan> storePlanDetails(){
		
		Map<String, Plan> detailsMap = new HashMap<>();
		
		detailsMap.put("p-101", new Plan("p-101", "1GB/Perday,100sms", 299, "28days"));
		
		detailsMap.put("p-102", new Plan("p-102", "1.5GB/Perday,100sms", 384, "26days"));
		
		detailsMap.put("p-103", new Plan("p-103", "2GB/Perday,100sms", 799, "56days"));
		
		return detailsMap;	
	}
	
	@Bean
	public Map<String,Plan> storePlanDetails2(){
		
		Map<String, Plan> detailsMap = new HashMap<>();
		
		detailsMap.put("p-104", new Plan("p-104", "1GB/Perday,100sms", 299, "28days"));
		
		detailsMap.put("p-105", new Plan("p-105", "1.5GB/Perday,100sms", 384, "26days"));
		
		detailsMap.put("p-106", new Plan("p-106", "2GB/Perday,100sms", 799, "56days"));
		
		return detailsMap;	
	}
}

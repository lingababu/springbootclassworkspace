package com.pack.Main;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.pack.Config.PlanConfig;
import com.pack.Model.Plan;
import com.pack.Service.PlanService;

public class PlanAppMain {

	public static void main(String[] args) {

		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(PlanConfig.class);

		PlanService ps = context.getBean(PlanService.class);
		
		System.out.println(ps.retriveById("p-103"));
		System.out.println();
		ps.retriveAllPlanDetails();
		
//		Map<String, Plan> entryset =  ps.retriveAllPlanDetails();
//		
//		entryset.forEach((t, u) -> System.out.println(););
//		
		context.close();

	}
}

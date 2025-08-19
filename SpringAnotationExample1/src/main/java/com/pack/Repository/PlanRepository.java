package com.pack.Repository;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
//import com.pack.Config.PlanAppConfig;
import com.pack.Model.Plan;

@Repository
public class PlanRepository {
	
	//private PlanAppConfig planAppConfig;

	@Autowired
	Map<String, Plan> planMap; //= planAppConfig.storePlanDetails();
	
	@Autowired
	@Qualifier
	Map<String, Plan> planMap2;

	public Plan findById(String id) {

		return planMap.get(id);
	}
	
//	public Map<String, Plan> findAll(){
//		
//		return planMap;
//	}
//	
	public void findAllPlanDetails(){
		
		for(Map.Entry<String, Plan> entry: planMap2.entrySet()) {
			
			System.out.println(entry.getValue());
		}	
	}
}

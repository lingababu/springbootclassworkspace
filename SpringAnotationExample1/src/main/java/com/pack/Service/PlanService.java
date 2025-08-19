package com.pack.Service;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pack.Model.Plan;
import com.pack.Repository.PlanRepository;

@Service
public class PlanService {

	@Autowired
	private PlanRepository planRepository;

	public Plan retriveById(String id) {

		return planRepository.findById(id); 
	}

	public void retriveAllPlanDetails() {

		planRepository.findAllPlanDetails();

	}

}

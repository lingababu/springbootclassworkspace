package com.Employee.runner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.Employee.entity.EmployeeEntity;
import com.Employee.service.EmployeeService;

@Component
public class EmployeeRunner implements ApplicationRunner {
	
	@Autowired
	private EmployeeService employeeService;
	
	private Logger logger = LoggerFactory.getLogger(EmployeeRunner.class);
	

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		logger.info("Entered into runner component.");
		
		EmployeeEntity employeeEntity1 = new EmployeeEntity("LB", "lb@gmail.com");
		EmployeeEntity employeeEntity2 = new EmployeeEntity("Vijay", "vijay@gmail.com");
		EmployeeEntity employeeEntity3 = new EmployeeEntity("Chand", "chand@gmail.com");
		EmployeeEntity employeeEntity4 = new EmployeeEntity("Sumiya", "sumiya@gmail.com");
		EmployeeEntity employeeEntity5 = new EmployeeEntity("Gowthami", "gowthami@gmail.com");
		
		

		logger.info("Employee object creation completed.");
	
		employeeService.saveEmp(employeeEntity1);
		employeeService.saveEmp(employeeEntity2);
		employeeService.saveEmp(employeeEntity3);
		employeeService.saveEmp(employeeEntity4);
		employeeService.saveEmp(employeeEntity5);
		
		logger.info("Employee object saved");
		
		
		
		
		
	}

}

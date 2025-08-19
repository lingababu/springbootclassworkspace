package com.Employee.service;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.entity.EmployeeEntity;
import com.Employee.repo.EmployeeRepo;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepo employeeRepo;

	private Logger logger = LoggerFactory.getLogger(EmployeeService.class);

	public EmployeeEntity saveEmp(EmployeeEntity employeeEntity) {

		logger.info("Entered into employee service class :: save method.");

		EmployeeEntity savedEmp = employeeRepo.save(employeeEntity);
		
		logger.info("Employee Id: "+ savedEmp.getEmployeeId());

		logger.info("employee saved and existing save emp method.");
		
		return savedEmp;
	}
}

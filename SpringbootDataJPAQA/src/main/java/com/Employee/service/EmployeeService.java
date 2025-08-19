package com.Employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.entity.Employee;
import com.Employee.repo.EmployeeRepo;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepo employeeRepo;

	public Employee save(Employee employee) {

		return employeeRepo.save(employee);
	}

	public List<Employee> getDeptNo(int deptNo) {

		return employeeRepo.findByDeptNo(deptNo);
	}

	public Employee getByName(String name) {

		return employeeRepo.findByempName(name);
	}

	public List<String> getEmpNamesBasedOnSal(double sal1, double sal2) {

		return employeeRepo.findBysalGreaterThanOrsalLessThan(sal1, sal2);
	}

	public List<String> getEmpNamesGreaterThan(double sal) {

		return employeeRepo.findBysalGreaterThan(sal);
	}

}

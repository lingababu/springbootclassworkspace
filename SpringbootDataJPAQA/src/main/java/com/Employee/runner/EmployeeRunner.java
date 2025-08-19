package com.Employee.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.Employee.entity.DeptName;
import com.Employee.entity.Employee;
import com.Employee.service.EmployeeService;

@Component
public class EmployeeRunner implements ApplicationRunner {

	@Autowired
	EmployeeService employeeService;

	@Override
	public void run(ApplicationArguments args) throws Exception {

		Employee e1 = new Employee(101L, "LB", 80000.00, DeptName.DEVELOPER, 26);
		Employee e2 = new Employee(102L, "Vijay", 45000.00, DeptName.TESTING, 44);
		Employee e3 = new Employee(103L, "Chand", 91000.00, DeptName.DEVELOPER, 26);
		Employee e4 = new Employee(104L, "Sumiya", 880000.00, DeptName.DEVELOPER, 26);
		Employee e5 = new Employee(105L, "Gowthami", 40000.00, DeptName.ITINFRASTRUCTURE, 16);
		Employee e6 = new Employee(106L, "Anil", 25000.00, DeptName.ITINFRASTRUCTURE, 16);

		employeeService.save(e1);
		employeeService.save(e2);
		employeeService.save(e3);
		employeeService.save(e4);
		employeeService.save(e5);
		employeeService.save(e6);

		System.out.println("*".repeat(30));

		List<Employee> empDno = employeeService.getDeptNo(26);

		empDno.forEach(System.out::println);

		System.out.println("*".repeat(30));

		Employee emp = employeeService.getByName("LB");

		System.out.println(emp);

		System.out.println("*".repeat(30));

		List<String> names = employeeService.getEmpNamesBasedOnSal(80000.00, 91000.00);

		names.forEach(System.out::println);

		List<String> empNames = employeeService.getEmpNamesGreaterThan(40000.00);

		empNames.forEach(System.out::println);

	}

}

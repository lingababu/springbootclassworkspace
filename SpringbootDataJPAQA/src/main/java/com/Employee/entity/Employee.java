package com.Employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "emp")
public class Employee {

	@Id
	@Column(name = "employee_id")
	private Long empId;

	@Column(name = "employee_name")
	private String empName;

	@Column(name = "salary")
	private double sal;

	@Enumerated(value = EnumType.STRING)
	@Column(name = "dept_name")
	private DeptName deptName;

	@Column(name = "dept_No")
	private int deptNo;

}

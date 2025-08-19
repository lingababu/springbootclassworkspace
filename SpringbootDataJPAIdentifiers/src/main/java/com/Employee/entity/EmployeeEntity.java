package com.Employee.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@NamedNativeQuery(name = "EmployeeEntity.saveEmployee", 
					query = "insert into Employee(name,email) values(?,?)",resultClass= EmployeeEntity.class)
@Table(name = "Employee")
public class EmployeeEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer employeeId;

	private String name;

	private String email;

	public EmployeeEntity(String name, String email) {
		this.name = name;
		this.email = email;
	}

}

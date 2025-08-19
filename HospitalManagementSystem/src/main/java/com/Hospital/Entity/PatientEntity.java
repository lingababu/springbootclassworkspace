package com.Hospital.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
public class PatientEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private int age;
	private String disease;
	private boolean doctorAssigned;
	
	public PatientEntity() {
		 
	}
	
	public PatientEntity(Integer id, String name, int age, String disease, boolean doctorAssigned) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.disease = disease;
		this.doctorAssigned = doctorAssigned;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public boolean isDoctorAssigned() {
		return doctorAssigned;
	}

	public void setDoctorAssigned(boolean doctorAssigned) {
		this.doctorAssigned = doctorAssigned;
	}
}

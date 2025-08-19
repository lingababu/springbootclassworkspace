package com.Employee.entity;

public enum DeptName {

	TESTING("testing"), DEVELOPER("developer"), ITINFRASTRUCTURE("itinfrastructure"),;

	private String value;

	private DeptName(String value) {
		this.value = value;
	}

	public String getValue() {
		return value;
	}

}

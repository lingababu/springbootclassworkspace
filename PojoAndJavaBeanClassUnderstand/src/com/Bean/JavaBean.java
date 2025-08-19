package com.Bean;

import java.io.Serializable;

/*
Must implement serializable interface*/
public class JavaBean implements Serializable {

	/*
	 * fields should be declare with private access modifier
	 */
	private int empid;
	private String name;

	/*
	 * No argument constructor is mandatory
	 */
	public JavaBean() {

	}

	public JavaBean(int empid, String name) {
		this.empid = empid;
		this.name = name;
	}

	/*
	 * getters and setters are mandatory
	 */

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}

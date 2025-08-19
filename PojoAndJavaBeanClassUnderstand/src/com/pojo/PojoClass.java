package com.pojo;

import java.io.Serializable;

public class PojoClass implements Serializable {
	
	private int empid;
	private String ename;
	
	public PojoClass(int empid, String ename) {
		
		this.empid=empid;
		this.ename=ename;
	}
	
	/*
	 * Getters and Setters are optional other methods are also optional.
	 */
}

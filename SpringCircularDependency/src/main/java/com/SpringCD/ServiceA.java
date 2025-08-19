package com.SpringCD;

public class ServiceA {
	
	ServiceB serviceB;
	
	public void setServiceB(ServiceB serviceB) {
		this.serviceB = serviceB;
	}
	
	public void m1() {
		System.out.println("In SeviceA :: m1()");
		serviceB.f2();
	}
	
	public void m2() {
		System.out.println("In serviceA :: m2()");
		serviceB.f3();
	}

}

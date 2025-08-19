package com.SpringCD;

public class ServiceB {
	
	ServiceA serviceA;
	
	public ServiceB(ServiceA serviceA) {
		this.serviceA = serviceA;
	}
	
	public void f2() {
		
		System.out.println("In serviceB :: f2()");
	}
	
	public void f3() {
		
		System.out.println("In seviceB :: f3()");
	}

}

package com.IAndD;

//import org.springframework.beans.factory.DisposableBean;
//import org.springframework.beans.factory.InitializingBean;

public class ServiceA /* implements InitializingBean,DisposableBean */ {
	
	public ServiceA() {
		System.out.println("Bean is created.");
	}

	/*
	 * @Override public void destroy() throws Exception {
	 * 
	 * System.out.println("Disposable logic."); }
	 * 
	 * @Override public void afterPropertiesSet() throws Exception {
	 * 
	 * System.out.println("Initializing logic."); }
	 */
	
	
	//init-method
	public void programmerCreationMethod() {
		
		System.out.println("loigc method.");
	}
	
	//destory-method
	public void programmerDestroyMethod() {
		
		System.out.println("Programmer destroy method.");
	}
}

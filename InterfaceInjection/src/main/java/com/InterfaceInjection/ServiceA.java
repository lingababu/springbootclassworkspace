package com.InterfaceInjection;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

public class ServiceA implements BeanNameAware, ApplicationContextAware {
	
	public ServiceA() {
		
		System.out.println("ServiceA :: constructor");
	}

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		
		System.out.println("Set application context method.");
		
	}

	@Override
	public void setBeanName(String name) {
		
		System.out.println("set bean name method.");
		
	}
}

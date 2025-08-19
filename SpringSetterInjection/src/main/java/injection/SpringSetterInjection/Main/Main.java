package injection.SpringSetterInjection.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import injection.SpringSetterInjection.UserService;

public class Main {
	
	public static void main(String[] args) {
		
		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		
		Object object = context.getBean("userService");
		
		UserService userService = (UserService) object;
		
		System.out.println("saving the user...");
		userService.saveUser("Lingababu", "Mahesh1!");
		
		System.out.println("Calling the user with user name..");
		userService.fetchUser("Mahesh");
		
	}
	

}

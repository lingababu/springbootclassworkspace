package injection.SpringSetterInjection;

import java.util.HashMap;

public class UserService {
	
	private PasswordService passwordService;
	
	HashMap<String, User> userMap = new HashMap<>();
	
	public void setPasswordService(PasswordService passwordService) {
		this.passwordService =passwordService;
	}
	
	public void saveUser(String userName, String password) {
		
		String encodePassword = passwordService.encodePassword(password);
		System.out.println("save user method...");
		System.out.println("Password: "+ password);
		
		System.out.println("encoded password: "+ encodePassword);
		
		User user = new User(userName, encodePassword);
		
		userMap.put(userName, user);
		
		System.out.println("User is Saved.");
		
	}
	
	public void fetchUser(String userName) {
		
		User user = userMap.get(userName);
		
		if(user != null) {
			String password = passwordService.decodePassword(user.getPassword());
			
			System.out.println("Username: "+ userName);
			
			System.out.println("Password: "+ password);
		}else
			System.out.println(userName+" doesn't exist.");		
	}
}

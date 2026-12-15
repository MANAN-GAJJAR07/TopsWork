//<p>Write 'PasswordChecker.java' holding 6 username and password pairs of your own in two `String[]` arrays, 
//and print 'Accepted' or the reason for rejection for each pair. The password length must be 8 to 16 characters (use `length()`),
//and it must not equal 'password123' or 'admin@123' (use `equals()`). Include at least one pair for each rejection reason.</p>

public class PasswordChecker {
	public static void main(String[] args) {
		String[] usernames = {
				"manan","yash","mihir","harsh","arjun","tarun"
		};
		String[] password = {
				"manan@123",
				"y@123",
				"mihir@123",
				"password@123",
				"admin@123",
				"tarun@123",
		};
		for(int i = 0;i < usernames.length;i++) {
			System.out.println("Usernames:" + usernames[i]);
			if(password[i].length() < 8 || password[i].length() > 16) {
				System.out.println("Rejected: Password length must be 8 to 16 characters");
			}else if(password[i].equals("password@123") || password[i].equals("admin@123")){
				System.out.println("Rejected: Password is not allowed");
			}else {
				System.out.println("Accepted");
			}
			System.out.println("----------------------");
		}
	}
}
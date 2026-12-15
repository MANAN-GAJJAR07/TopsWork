//<p>Extend 'PasswordChecker.java' to grade every accepted password: loop through its characters with `charAt()` and check for an uppercase letter
//(`Character.isUpperCase()`), a digit (`Character.isDigit()`) and a special character (`!Character.isLetterOrDigit()`). 
//Print 'Weak' for none or one of these, 'Medium' for two and 'Strong' for all three. Constraint: Do not use regular expressions.</p>

public class PasswordChecker {
	public static void main(String[] args) {
		String[] usernames = {
				"manan","yash","mihir","harsh","arjun","tarun"
		};
		String[] password = {
				"mAnAn@123",
				"y@123",
				"mihir@123",
				"password@123",
				"admin@123",
				"tarunnnn",
		};
		for(int i = 0;i < usernames.length;i++) {
			System.out.println("Usernames:" + usernames[i]);
			if(password[i].length() < 8 || password[i].length() > 16) {
				System.out.println("Rejected: Password length must be 8 to 16 characters");
			}else if(password[i].equals("password@123") || password[i].equals("admin@123")){
				System.out.println("Rejected: Password is not allowed");
			}else {
				System.out.println("Accepted");
				
				boolean uppercase = false;
				boolean digit = false;
				boolean special = false;
				
				for(int j = 0;j < password[i].length();j++) {
					char ch = password[i].charAt(j);
					
					if(Character.isUpperCase(ch)) {
						uppercase = true;
					}
					if(Character.isDigit(ch)) {
						digit = true;
					}
					if(Character.isLetterOrDigit(ch)) {
						special = true;
					}
				}
				
				int count = 0;
				
				if(uppercase) {
					count++;
				}
				if(digit) {
					count++;
				}
				if(special) {
					count++;
				}
				if(count<=1) {
					System.out.println("Strength: Weak");
				}else if(count == 2) {
					System.out.println("Strength: Medium");
				}else {
					System.out.println("Strength: Strong");
				}
				
			}
			System.out.println("----------------------");
		}
	}
}
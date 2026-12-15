//<p>Sort the 6 username and password pairs alphabetically by username using `compareTo()` and a swap loop, keeping each password with its username.
//Build the report text in one `StringBuilder` with `append()` and print it once, writing each username with a capital first letter made with
//`substring()` and `toUpperCase()`. Constraint: Do not use `Arrays.sort()` or collections.</p>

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
		 String[] results = new String[6];
		for(int i = 0;i < usernames.length;i++) {
			System.out.println("Usernames:" + usernames[i]);
			if(password[i].length() < 8 || password[i].length() > 16) {
				results[i] = "Rejected: Invalid length";
			}else if(password[i].equals("password@123") || password[i].equals("admin@123")){
				results[i] = "Rejected: Password not allowed";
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
					results[i] = "Accepted - Weak";
				}else if(count == 2) {
					results[i] = "Accepted - Medium";
				}else {
					results[i] = "Accepted - Strong";
				}	
			}			
		}
		for(int i = 0;i < usernames.length - 1;i++) {
			for(int j = 0;j < usernames.length - 1 - i;j++) {
				if(usernames[j].compareTo(usernames[j + 1]) > 0){
					
					String temp = usernames[j];
					usernames[j] = usernames[j + 1];
					usernames[j + 1] = temp;
					
					temp = password[j];
					password[j] = password[j + 1];
					password[j + 1] = temp;
					
					temp = results[j];
					results[j] = results[j + 1];
					results[j + 1] = temp;
				}
			}
		}
		StringBuilder report = new StringBuilder();
		
		for(int i = 0;i < usernames.length;i++) {
			String capitalName = usernames[i].substring(0,1).toUpperCase()+usernames[i].substring(1);
			report.append("\nUsername:").append(capitalName).append("\n");
			report.append("Password:").append(password[i]).append("\n");
			report.append("Result:").append(results[i]).append("\n");
			report.append("----------------------\n");
		}
		System.out.println(report);
	}
}
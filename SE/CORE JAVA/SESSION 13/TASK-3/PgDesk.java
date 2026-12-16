//<p>Add a method `static void validateAge(int age) throws Exception` to 'PgDesk.java' that throws `new Exception("Age must be 17 to 60")`
//outside that range, and call it for every application with a valid number, inside its own try-catch that prints the message. Test with ages 16, 21 and 61.
//Hint: A method that throws a checked exception must declare it with `throws`, or the code will not compile.</p>

public class PgDesk {
	static void validateAge(int age) throws Exception{
		if(age < 17 || age > 60) {
			throw new Exception("Age must be 17 to 60");
		}else {
			System.out.println("Age is valid:" + age);
		}
	}
	public static void main(String[] args) {
		String[] applications = {
				"101:16",
	            "102:21",
	            "101:61",
	            "102:30",
	            "101:25",
	            "102:19"	
		};
		for(int i = 0;i < applications.length;i++) {
			try {
				String[] parts = applications[i].split(":");
				
				int roomNo = Integer.parseInt(parts[0]);
				int age = Integer.parseInt(parts[1]);
				
				System.out.println("Room Number:" + roomNo);
				validateAge(age);
				
			} catch (NumberFormatException  e) {
				System.out.println("Skipped bad entry:" + applications[i]);
			} catch (Exception e ) {
				System.out.println(e.getMessage());
			}
			System.out.println("-------------------");
		}
	}
}

//<p>Extend 'PgDesk.java' with a `String[]` of 6 raw applications in the form 'roomNo:age', for example '101:21', where 2 entries have non-numeric parts 
//such as 'abc:19' or '102:two'. Convert each part with `split(":")` and `Integer.parseInt()` inside a try-catch for `NumberFormatException`,
//printing 'Skipped bad entry: ...' and carrying on. Hint: `split(":")` returns a `String[]`; `parts[0]` is the room and `parts[1]` is the age.</p>

public class PgDesk {
	public static void main(String[] args) {
		String[] applications = {
				"101:21",
	            "102:25",
	            "abc:19",
	            "101:two",
	            "102:30",
	            "101:22"	
		};
		for(int i = 0;i < applications.length;i++) {
			try {
				String[] parts = applications[i].split(":");
				
				int roomNo = Integer.parseInt(parts[0]);
				int age = Integer.parseInt(parts[1]);
				
				System.out.println("Room Number:" + roomNo);
				System.out.println("Age:" + age);
				
			} catch (NumberFormatException  e) {
				System.out.println("Skipped bad entry:" + applications[i]);
			}
			System.out.println("-------------------");
		}
	}
}

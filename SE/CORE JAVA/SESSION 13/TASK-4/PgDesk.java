//<p>Finish 'PgDesk.java': create rooms 101 (capacity 2) and 102 (capacity 1) and process 7 applications of your own for these two rooms, 
//each inside one try-catch-finally where `finally` prints 'Application n processed'. Include a successful allotment, a full room, a bad number and a bad age, 
//print the allotted and rejected totals, paste the output as a comment and submit the 'PgAllotment' folder. Constraint: Use one `catch (Exception e)` per application; 
//separate catch blocks come next session.</p>

public class PgDesk {
	static void validateAge(int age) throws Exception{
		if(age < 17 || age > 60) {
			throw new Exception("Age must be 17 to 60");
		}else {
			System.out.println("Age is valid:" + age);
		}
	}
	public static void main(String[] args) {
		PgRoom room1 = new PgRoom(101,2);
		PgRoom room2 = new PgRoom(102,1);
		
		String[] applications = {
				"101:16",
	            "102:21",
	            "101:61",
	            "102:30",
	            "101:25",
	            "102:19"	
		};
		
		int allotted = 0;
		int rejected = 0;
		
		for(int i = 0;i < applications.length;i++) {
			try {
				System.out.println("Application:" + (i + 1));
				
				String[] parts = applications[i].split(":");
				
				int roomNo = Integer.parseInt(parts[0]);
				int age = Integer.parseInt(parts[1]);
				
				System.out.println("Room Number:" + roomNo);
				validateAge(age);
				
				if(roomNo == 101) {
					room1.allotBed();
				}else if(roomNo == 102) {
					room2.allotBed();
				}else {
					throw new Exception("Room not found");
				}
				allotted++;
				
			} catch (Exception e ) {
				System.out.println("Rejected:" + e.getMessage());
				rejected++;
			} finally {
				System.out.println("Application " + (i + 1) + " processed");
                System.out.println("--------------------");
			}
		}
		System.out.println("Total Allotted: " + allotted);
        System.out.println("Total Rejected: " + rejected);
	}
}

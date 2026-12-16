
public class PgDesk {

    static void validateAge(int age) throws InvalidAgeException {

        if (age < 17 || age > 60) {
            throw new InvalidAgeException(age);
        }
    }

    public static void main(String[] args) {

    	PgRoom room1 = new PgRoom(101, 2);
    	PgRoom room2 = new PgRoom(102, 1);

        String[] applications = {
        	    "101:21",
        	    "101:25",
        	    "101:30",
        	    "102:22",
        	    "102:16",
        	    "101:abc",
        	    "102",
        	    "101:61"
        	};
        
        int allotted = 0;
        int roomFull = 0;
        int invalidAge = 0;
        int badNumber = 0;
        int missingAge = 0;
        int otherErrors = 0;

        for (int i = 0; i < applications.length; i++) {

            try {

                System.out.println("Application: " + (i + 1));

                String[] parts = applications[i].split(":");

                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                validateAge(age);
                
                if (roomNo == 101) {
                    room1.allotBed();
                } else if (roomNo == 102) {
                    room2.allotBed();
                } else {
                    throw new Exception("Room not found");
                }
                allotted++;
                
            } catch (RoomFullException e) {

                System.out.println(e.getMessage());
                roomFull++;

            } catch (InvalidAgeException e) {

                System.out.println("Age " + e.getAge() + " is not allowed (17 to 60)");
                invalidAge++;

            } catch (NumberFormatException e) {
            	System.out.println("Invalid number: " + applications[i]);
                badNumber++;
            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println("Age is missing: " + applications[i]);
                missingAge++;
            } catch (Exception e) {

                System.out.println("Other Error: " + e.getMessage());
                otherErrors++;

            } finally {

                System.out.println("Application "
                        + (i + 1) + " processed");

                System.out.println("------------------------");
            }
        }
        System.out.println("========== FINAL REPORT ==========");

        System.out.println("Total Allotted: " + allotted);
        System.out.println("Room Full: " + roomFull);
        System.out.println("Invalid Age: " + invalidAge);
        System.out.println("Invalid Number: " + badNumber);
        System.out.println("Missing Age: " + missingAge);
        System.out.println("Other Errors: " + otherErrors);
    }
}

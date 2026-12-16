
public class PgDesk {

    static void validateAge(int age) throws InvalidAgeException {

        if (age < 17 || age > 60) {
            throw new InvalidAgeException(age);
        }
    }

    public static void main(String[] args) {

        PgRoom room = new PgRoom(101, 2);

        String[] applications = {
            "101:21",
            "101:16",
            "101:25",
            "101:60"
        };

        for (int i = 0; i < applications.length; i++) {

            try {

                System.out.println("Application: " + (i + 1));

                String[] parts = applications[i].split(":");

                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                validateAge(age);

                room.allotBed();

            } catch (RoomFullException e) {

                System.out.println(e.getMessage());

            } catch (InvalidAgeException e) {

                System.out.println("Age " + e.getAge() + " is not allowed (17 to 60)");

            }

            System.out.println("------------------------");
        }
    }
}

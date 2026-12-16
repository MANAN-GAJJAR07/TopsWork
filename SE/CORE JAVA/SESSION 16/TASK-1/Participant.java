//<p>Create a folder 'FestRegistration' with 'Participant.java' (fields `participantId` like 'FEST-101', `name`, `college`, `event` and `fee`, plus a constructor)
//and 'FestRegistration.java', whose `main` stores 8 participants in a `List<Participant>` created as an `ArrayList` and prints them with a for-each loop.
//Use fictional names, colleges in Indian cities, events such as Quiz, Debate and Dance, and fees from ₹100 to ₹500. 
//Hint: Import `java.util.List` and `java.util.ArrayList`.</p>

package FestRegistration;

public class Participant {
	String participantId;
    String name;
    String college;
    String event;
    double fee;

    Participant(String participantId, String name,
                String college, String event, double fee) {

        this.participantId = participantId;
        this.name = name;
        this.college = college;
        this.event = event;
        this.fee = fee;
    }
}

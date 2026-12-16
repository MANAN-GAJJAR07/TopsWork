//<p>Extend 'FestRegistration.java' to change the list with `add(0, participant)` for a walk-in, `remove(int)` for a participant who withdraws 
//(found by looping with `get(i)` and comparing names with `equals`), and `set(index, participant)` to correct one record. Print `size()` and 
//the whole list after each change.</p>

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

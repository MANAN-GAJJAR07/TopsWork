package FestRegistration;

import java.util.ArrayList;
import java.util.List;

public class FestRegistration {
	public static void main(String[] args) {
		List<Participant>participants = new ArrayList<>();
		participants.add(new Participant("FEST-101", "Manan","LJ College Ahmedabad", "Quiz", 200));
		participants.add(new Participant("FEST-102", "Yash","RK University Rajkot", "Dance", 300));
	    participants.add(new Participant("FEST-103", "Raj","Gujarat University Ahmedabad", "Debate", 150));
	    participants.add(new Participant("FEST-104", "Mihir","Parul University Vadodara", "Quiz", 250));
	    participants.add(new Participant("FEST-105", "Harsh","Nirma University Ahmedabad", "Dance", 400));
	    participants.add(new Participant("FEST-106", "Yashvi","Marwadi University Rajkot", "Debate", 350));
	    participants.add(new Participant("FEST-107", "Karan","MS University Vadodara", "Quiz", 100));
	    participants.add(new Participant("FEST-108", "Priya","LJ College Ahmedabad", "Dance", 500));
	    
	    System.out.println("===== ORIGINAL LIST =====");

        for (Participant p : participants) {
            System.out.println(p.name + " - " + p.participantId);
        }
        System.out.println("Total Participants: " + participants.size());
        participants.add(0, new Participant("FEST-109", "Amit","Silver Oak University Ahmedabad", "Quiz", 250));

        
        System.out.println("\n===== AFTER ADDING WALK-IN =====");
        for (Participant p : participants) {
            System.out.println(p.name + " - " + p.participantId);
        }
        System.out.println("Total Participants: " + participants.size());


        for (int i = 0; i < participants.size(); i++) {
            if (participants.get(i).name.equals("Raj")) {
                participants.remove(i);
                break;
            }
        }

        
        
        System.out.println("\n===== AFTER REMOVING RAJ =====");
        for (Participant p : participants) {
            System.out.println(p.name + " - " + p.participantId);
        }
        System.out.println("Total Participants: " + participants.size());

        
        
        participants.set(1, new Participant("FEST-102", "Yash","RK University Rajkot", "Debate", 450));
        System.out.println("\n===== AFTER UPDATING PARTICIPANT =====");
        for (Participant p : participants) {
            System.out.println(p.name + " - " + p.participantId + " - " + p.event + " - " + p.fee);
        }
        System.out.println("Total Participants: " + participants.size());
	}
}

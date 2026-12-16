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
	    
        System.out.println("===== FEST PARTICIPANTS =====");
        
        for(Participant p : participants) {
        	System.out.println("Participant ID: " + p.participantId);
            System.out.println("Name: " + p.name);
            System.out.println("College: " + p.college);
            System.out.println("Event: " + p.event);
            System.out.println("Fee: " + p.fee);

            System.out.println("--------------------------");
        }
	}
}

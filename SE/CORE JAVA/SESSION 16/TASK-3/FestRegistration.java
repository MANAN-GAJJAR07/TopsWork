//<p>Rework the registration in 'FestRegistration.java' so it tries to register 10 participants, 2 of them with an already-used `participantId`.
//Keep the ids in a `HashSet<String>` and add a participant to the list only when the set's `add()` returns true; otherwise print 'Duplicate ID: ...
//'. Constraint: Do not use the list's `contains()`; rely on the return value of `add()`.</p>

package FestRegistration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FestRegistration {
	public static void main(String[] args) {
		List<Participant>participants = new ArrayList<>();
		Set<String> participantIds = new HashSet<>();
		Participant[] registrations = {
				new Participant("FEST-101", "Manan","LJ College Ahmedabad", "Quiz", 200),
				new Participant("FEST-102", "Yash","RK University Rajkot", "Dance", 300),
			    new Participant("FEST-103", "Raj","Gujarat University Ahmedabad", "Debate", 150),
			    new Participant("FEST-104", "Mihir","Parul University Vadodara", "Quiz", 250),
			    new Participant("FEST-105", "Harsh","Nirma University Ahmedabad", "Dance", 400),
			    new Participant("FEST-106", "Yashvi","Marwadi University Rajkot", "Debate", 350),
			    new Participant("FEST-107", "Karan","MS University Vadodara", "Quiz", 100),
			    new Participant("FEST-108", "Priya","LJ College Ahmedabad", "Dance", 500),
			    
			    new Participant("FEST-103", "Amit","Silver Oak University Ahmedabad", "Quiz", 250),
	            new Participant("FEST-105", "Neha","MS University Vadodara", "Debate", 300)
		};
		
		
	    
	    System.out.println("===== ORIGINAL LIST =====");
	    for (Participant p : registrations) {
            if (participantIds.add(p.participantId)) {
                participants.add(p);
                System.out.println("Registered: " + p.name);
            } else {
                System.out.println("Duplicate ID: " + p.participantId);
            }
        }

        System.out.println("\n===== FINAL REGISTRATION LIST =====");
        for (Participant p : participants) {
            System.out.println(p.participantId + " - " + p.name+ " - " + p.college + " - " + p.event+ " - " + p.fee);
        }
        System.out.println("\nTotal Registration Attempts: "+ registrations.length);
        System.out.println("Successful Registrations: "+ participants.size());
    }
}
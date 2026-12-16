//<p>Finish 'FestRegistration.java' by adding a second `HashSet<String>` for college names, then print the number of distinct colleges, 
//the final number of registrations, the total fees collected and the participant with the highest fee. Run it with your 10 attempts and submit
//the 'FestRegistration' folder.</p>

package FestRegistration;

import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class FestRegistration {

    public static void main(String[] args) {
        List<Participant> participants = new ArrayList<>();
        Set<String> participantIds = new HashSet<>();
        Set<String> colleges = new HashSet<>();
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

        for (Participant p : registrations) {
            if (participantIds.add(p.participantId)) {
                participants.add(p);
                colleges.add(p.college);
                System.out.println("Registered: " + p.name);
            } else {
                System.out.println("Duplicate ID: " + p.participantId);
            }
        }

        double totalFees = 0;
        Participant highestFee = participants.get(0);
        for (Participant p : participants) {
            totalFees = totalFees + p.fee;
            if (p.fee > highestFee.fee) {
                highestFee = p;
            }
        }

        System.out.println("\n===== FINAL FEST REPORT =====");

        System.out.println("Total Registration Attempts: "+ registrations.length);
        System.out.println("Successful Registrations: "+ participants.size());
        System.out.println("Duplicate Registrations: "+ (registrations.length - participants.size()));
        System.out.println("Distinct Colleges: " + colleges.size());
        System.out.println("Total Fees Collected: ₹" + totalFees);
        System.out.println("Highest Fee Participant: "+ highestFee.name);
        System.out.println("Highest Fee: ₹" + highestFee.fee);
    }
}

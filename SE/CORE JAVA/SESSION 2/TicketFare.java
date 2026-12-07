//1.
//<p>Write a program named 'TicketFare.java' for a railway ticket. Declare variables of the most suitable type for passenger name
//(`String`), age (`int`), distance in km (`int`), fare per km (`double`, ₹1.45) and senior-citizen flag (`boolean`), assign the values
//for a passenger you invent aged 62, travelling 340 km, flag true, and print each one with a label. Hint: Use `double` for money values, never `int`.</p>
//
//2.
//<p>Extend 'TicketFare.java' to calculate and print the base fare (distance × rate), a reservation charge of ₹40, a superfast charge of ₹30 added only 
//when the distance is above 300 km, and 5% GST on the sum of those three amounts. Test with 340 km and then 120 km. Constraint: Use the ternary operator
//for the superfast charge; do not use if statements.</p>
//
//3.
//<p>Add a senior-citizen concession to 'TicketFare.java': take 40% off the base fare only when the age is 60 or more and the senior flag is true.
//Use relational operators and `&&` to set a `boolean eligible` before the fare is calculated. Test with age 62 and flag true, age 62 and flag false,
//and age 45 and flag true. Constraint: Use the ternary operator, not if-else.</p>
//
//4.
//<p>Finish 'TicketFare.java' by showing the final payable amount two ways: as an `int` with an explicit `(int)` cast, which drops the paise, and as an `int` using `Math.round()`,
//which rounds to the nearest rupee. Run it for a 340 km senior, a 120 km non-senior and a 560 km non-senior, and paste the three outputs as comments at the end of
//the file. Hint: `Math.round(double)` returns a `long`, so cast it with `(int)` before storing it.</p>


public class TicketFare {

	public static void main(String[] args) {
		String PassengerName = "Manan";
		int age = 62;
		int distance = 340;
		double farePerKm = 1.45;
		boolean seniorCitizen = true;
		
		System.out.println("Passenger Name:" + PassengerName);
		System.out.println("Age:" + age);
		System.out.println("Distance:" + distance);
		System.out.println("Fare Per Km:" + farePerKm);
		System.out.println("Senior Citizen:" + seniorCitizen);
		
		double baseFare = distance * farePerKm;
		double reservationCharge = 40;
		double superfast = 0;

		if (distance > 300) {
		    superfast = 30;
		} else {
		    superfast = 0;
		}
		
		
		System.out.println("Basefare:" + baseFare);
		System.out.println("Reservation Charge:" + reservationCharge);
		System.out.println("Superfast:" + superfast);
		
		
		
		boolean eligible = (age >= 60 && seniorCitizen);
		double discount = 0;

		if (eligible == true) {
		    discount = baseFare * 0.40;
		} else {
		    discount = 0;
		}

		double discountedFare = baseFare - discount;
		double total =  discountedFare + reservationCharge + superfast;
		double gst = total * 0.05;
		double finalFare = total + gst;
		
		
		System.out.println("--------------------------");
		System.out.println("--------------------------");
		System.out.println("Eligible: " + eligible);
		System.out.println("Discount: " + discount);
		System.out.println("Discounted Fare: " + discountedFare);
		System.out.println("--------------------------");
		System.out.println("--------------------------");
		
		
		System.out.println("Total:" + total);
		System.out.println("GST:" + gst);
		System.out.println("Finalfare:" + finalFare);
		
	}
}
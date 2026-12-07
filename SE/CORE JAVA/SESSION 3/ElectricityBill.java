//Tasks
//1.
//<p>Write 'ElectricityBill.java' with a consumer name and units consumed stored in variables, and calculate the energy charge with if, else-if and else, 
//charging each slab only for the units inside it: first 100 units at ₹3.00, the next 150 units (101 to 250) at ₹4.60, and units above 250 at ₹6.80.
//Print the charge for 80, 180 and 320 units by changing the variable between runs (expected ₹240, ₹668 and ₹1,466). Constraint: Do not use loops.</p>
//
//2.
//<p>Extend 'ElectricityBill.java' with a `char` consumer category ('H' for home, 'S' for shop, 'F' for factory) and use a switch statement to set the fixed charge:
//₹30 for H, ₹90 for S and ₹250 for F. For any other letter, print 'Unknown category' and set the fixed charge to ₹0. Constraint: Use the classic `case ...: break;
//` style with a `default` case.</p>
//
//3.
//<p>Add a nested if to 'ElectricityBill.java': when the consumer is a shop or a factory and the `boolean summer` variable is true, a peak-load surcharge of ₹150 applies 
//only if the units are above 500. Homes never pay it. Hint: Put the category check inside parentheses when joining with `||`, then test the units in an inner if.</p>
//
//4.
//<p>Finish 'ElectricityBill.java' with a 5% early-payment discount on the total when `paidWithinDue` is true. Ask ChatGPT (free version) to show 
//how to write this discount with the ternary operator, put the line you choose into your program, then run 80 units (H, on time), 180 units (S, summer, late),
//600 units (F, summer, on time) and 100 units (X, on time), and paste the four outputs as a comment. Hint: Both sides of `? :` need compatible types,
//such as `double`.</p>



import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter Your Name:");
		String ConsumerName=scan.next();
		
		System.out.println("Enter Your Units");
		int units=scan.nextInt();
		
		System.out.println("Enter Consumer Category (H/S/F):");
        char category = scan.next().charAt(0);
        
        System.out.println("Is it Summer? (true/false):");
        boolean summer = scan.nextBoolean();
        
        System.out.println("Paid Within Due Date? (true/false):");
        boolean paidWithinDue = scan.nextBoolean();
		
		double energyCharge = 0;
		
		if(units < 100) {
			energyCharge = units * 3.00;
		}else if(units < 250) {
			energyCharge = (100 * 3.00) + (units - 100) * 4.60;
		}else {
			energyCharge = (100 * 3.00) + (150 * 4.60) + (units - 250) * 6.80;
		}
		
		System.out.println("Consumer Name: " + ConsumerName);
        System.out.println("Units Consumed: " + units);
        System.out.println("Energy Charge: " + energyCharge);
        
        double fixedCharge = 0;
        
        switch(category) {
        case 'H':
        	fixedCharge = 30;
        	break;
        	
        case 'S':
        	fixedCharge = 90;
        	break;
        
        case 'F':
        	fixedCharge = 250;
        	break;
        	
        default:
        	System.out.println("Unknown category");
        	fixedCharge = 0;
        	break;
        }
        
        
        System.out.println("Category: " + category);
        System.out.println("Fixed Charge: " + fixedCharge);
        
        double peakSurcharge = 0;

        if ((category == 'S' || category == 'F') && summer == true) {

            if (units > 500) {

                peakSurcharge = 150;

            }
        }
        
        double totalBill = energyCharge + fixedCharge + peakSurcharge;
        
        System.out.println("Summer: " + summer);
        System.out.println("Peak Surcharge: " + peakSurcharge);
        System.out.println("Total Bill: " + totalBill);
        
        double discount = 0;

        if (paidWithinDue == true) {

            discount = totalBill * 0.05;

        } else {

            discount = 0;

        }
        double finalBill = totalBill - discount;

        System.out.println("Paid Within Due Date: " + paidWithinDue);
        System.out.println("Early Payment Discount: " + discount);
        System.out.println("Final Electricity Bill: " + finalBill);

	}
}
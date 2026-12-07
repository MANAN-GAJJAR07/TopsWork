//4.
//<p>Finish 'MaintenanceRegister.java' with a `do-while` loop that asks 'Enter amount received (0 to stop)', adds each amount to the total collected,
//prints the running total, and always asks at least once. Test with 1800, 2200, 1800 and 0, then print the pending amount (`totalDemand` minus collected).
//Hint: Read numbers with `java.util.Scanner`: `Scanner sc = new Scanner(System.in);` then `sc.nextInt()`.</p>


import java.util.Scanner;

public class zeroTostop {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		int totalDemand = 20000;
		int amount;
		int totalCollected = 0;
		
		do {
			System.out.println("Enter amount received (0 to stop)");
			amount = scan.nextInt();
			
			totalCollected  = totalCollected + amount;
			
			System.out.println("Total Collected = " + totalCollected);
		}while(amount != 0);
		
		int pendingAmount = totalDemand - totalCollected;
		
		System.out.println("Total Collected = " + totalCollected);
		System.out.println("Total Pending = " + pendingAmount);
	}
}

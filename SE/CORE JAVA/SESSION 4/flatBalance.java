//2.
//<p>Extend 'MaintenanceRegister.java' with a `while` loop for one flat that has opening arrears of ₹28,000 and pays ₹2,500 every month:
//	print the balance after each payment, stop when it reaches zero or below, then print how many months it took and the amount overpaid 
//	(expected: 12 months and ₹2,000).</p>


public class flatBalance {
	public static void main(String[] args) {
		int balance = 28000;
		int payment = 2500;
		int months = 0;
		
		while(balance > 0) {
			balance = balance - payment;
			months++;
			
			System.out.println("Months" + months + "Balance = " + balance);
		}
		int overpaid = 0 - balance;
		
		System.out.println("Total Months:" + months);
		System.out.println("Total Overpaid balance:" + overpaid);
	}
}

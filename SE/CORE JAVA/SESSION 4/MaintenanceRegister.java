//1.
//<p>Write 'MaintenanceRegister.java' for a fictional society, using a `for` loop to print a 12-month maintenance table for one flat that shows the month number,
//the amount and the running total. The amount is ₹1,800 for months 1 to 6 and ₹2,000 for months 7 to 12. Constraint: Do not use arrays; they are not taught yet.</p>


public class MaintenanceRegister {
	public static void main(String[] args) {
		int total = 0;
		int amount;
		
		System.out.println("Month \t Amount \t Total");
		
		for(int i = 0;i <= 12; i++) {
			if(i <= 6) {
				amount = 1800;
			}else {
				amount = 2000;
			}
			total = total + amount;
			
			System.out.println(i + "\t" + amount + "\t\t" + total);
		}
		System.out.println("Final total:" + total);
	}
}

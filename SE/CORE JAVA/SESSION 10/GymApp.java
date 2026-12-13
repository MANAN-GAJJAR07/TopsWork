
public class GymApp {
	public static void main(String[] args) {
		Member m1 = new Member(101, "Manan", "Ahmedabad", 1500);
		m1.showCard();
		
		studentMember s1 = new studentMember(102, "Yash", "Surendranagar", 1500, "LJ");
		studentMember s2 = new studentMember(103, "Yashvi", "Surendranagar", 1500, "RK");
		s1.showCard();
		s2.showCard();
		
		PremiumMember p1 = new PremiumMember(104, "Raj", "Surendranagar", 1500, 10, "Amit");
		PremiumMember p2 = new PremiumMember(105, "Harsh", "Surendranagar", 1500, 11, "Rahul");
		p1.showCard();
		System.out.println("Locker Number:" + p1.lockerNumber);
		System.out.println( "Trainer Name:" + p1.trainerName);
		p2.showCard();
		System.out.println("Locker Number:" + p2.lockerNumber);
		System.out.println("Trainer Name:" + p2.trainerName);
		
		VipMember v1 = new VipMember(106, "Mihir", "Ahmedabad", 1500, 12, "Amit", true);
		v1.showCard();
		System.out.println("Locker Number: " + v1.lockerNumber);
		System.out.println("Trainer Name: " + v1.trainerName);
		System.out.println("Steam Access: " + v1.hasStreamAccess);		
		
		System.out.println("\nMember Charge : " + m1.monthlyCharge());
		System.out.println("Premium Charge : " + p1.monthlyCharge());
		System.out.println("VIP Charge : " + v1.monthlyCharge());
		
		Member[] all = {m1, s1, s2, p1, p2, v1};
		double totalCharge = 0;
		
		for(int i = 0;i < all.length;i++) {
			all[i].showCard();
			System.out.println("\nMonthly Charges:" + all[i].monthlyCharge());
			totalCharge = totalCharge + all[i].monthlyCharge();
		}
		System.out.println("\nTotal Monthly Charges:" + totalCharge);
		
		
		System.out.println("\n===== RENEWAL TEST =====");
		System.out.println("Without Coupon: " + m1.renewalAmount(3));
		System.out.println("With GYM10: " + m1.renewalAmount(3, "GYM10"));
		System.out.println("With gym10: " + m1.renewalAmount(3, "gym10"));
		
		
		System.out.println("\n===== 3 MONTH RENEWAL DETAILS =====");
		for (int i = 0; i < all.length; i++) {
		    System.out.println("\nMember Name: " + all[i].name);
		    System.out.println("Without Coupon: " + all[i].renewalAmount(3));
		    System.out.println("With GYM10: " + all[i].renewalAmount(3, "GYM10"));
		    System.out.println("With gym10: " + all[i].renewalAmount(3, "gym10"));
		}
	}
}
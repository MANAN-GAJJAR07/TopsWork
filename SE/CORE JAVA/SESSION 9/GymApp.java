
public class GymApp {
	public static void main(String[] args) {
		Member m1 = new Member(101,"Manan","Ahmedabad",1200);
		Member m2 = new Member(102,"Manav","Ahmedabad",1500);
		m1.showCard();
		m2.showCard();
		
		studentMember s1 = new studentMember(103,"Yash","Surendranagar",1500,"LJ");
		studentMember s2 = new studentMember(104,"Yashvi","Surendranagar",1500,"RK");
		s1.showCard();
		s1.showCollege();
		
		s2.showCard();
		s2.showCollege();
		
		PremiumMember p1 = new PremiumMember(105,"Raj","Surendranagar",1500,10,"Amit");
		PremiumMember p2 = new PremiumMember(106,"Harsh","Surendranagar",1500,11,"Rahul");
		p1.showCard();
		System.out.println("Locker Number:" + p1.lockerNumber);
		System.out.println( "Trainer Name:" + p1.trainerName);
		p2.showCard();
		System.out.println("Locker Number:" + p2.lockerNumber);
		System.out.println("Trainer Name:" + p2.trainerName);
		
		VipMember v1 = new VipMember(107,"Mihir","Ahmedabad",1500,12,"Amit",true);
		VipMember v2 = new VipMember(108,"Tarun","Ahmedabad",1500,13,"Rahul",true);
		v1.showCard();
		System.out.println("Locker Number: " + v1.lockerNumber);
		System.out.println("Trainer Name: " + v1.trainerName);
		System.out.println("Steam Access: " + v1.hasStreamAccess);
		v2.showCard();
		System.out.println("Locker Number: " + v2.lockerNumber);
		System.out.println("Trainer Name: " + v2.trainerName);
		System.out.println("Steam Access " + v2.hasStreamAccess);
	}
}
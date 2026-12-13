//Task-1
public class Member {
	int memberId;
	String name;
	String city;
	double monthlyFee;
	
	Member(int memberId,String name,String city,double monthlyFee){
		this.memberId = memberId;
		this.name = name;
		this.city = city;
		this.monthlyFee = monthlyFee;
	}
	
	void showCard() {
		System.out.println("Member Id:" + memberId);
		System.out.println("Name:" + name);
		System.out.println("City:" + city);
		System.out.println("Monthly Fee:" + monthlyFee);
		System.out.println("--------------------");
	}
}
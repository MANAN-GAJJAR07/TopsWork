
public class studentMember extends Member {
	String collegeName;
	
	studentMember(int memberId,String name,String city,double monthlyFee,String collegeName){
		super(memberId,name,city,monthlyFee * 0.80);
		this.collegeName = collegeName;
	}
	
	@Override
	void showCard() {
	    super.showCard();
	    System.out.println("College Name: " + collegeName);
	    System.out.println("Member Type: Student");
	}
}

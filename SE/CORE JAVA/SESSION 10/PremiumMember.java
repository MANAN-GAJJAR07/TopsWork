
public class PremiumMember extends Member {
	int lockerNumber;
	String trainerName;
	
	PremiumMember(int memberId,String name,String city,double monthlyFee,int lockerNumber,String trainerName){
		super(memberId,name,city,monthlyFee + 800);
		
		this.lockerNumber = lockerNumber;
		this.trainerName = trainerName;
	}
	
	@Override
	double monthlyCharge() {
		return super.monthlyCharge() + 150;
	}
	@Override
	void showCard() {

	    super.showCard();

	    System.out.println("Locker Number: " + lockerNumber);
	    System.out.println("Trainer Name: " + trainerName);
	    System.out.println("Member Type: Premium");
	}
}

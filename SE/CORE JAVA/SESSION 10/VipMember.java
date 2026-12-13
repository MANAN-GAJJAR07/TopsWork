
public class VipMember extends PremiumMember {
	boolean hasStreamAccess;
	
	VipMember(int memberId,String name,String city,double monthlyFee,int lockerNumber,String trainerName,boolean hasStreamAccess){
		super(memberId,name,city,monthlyFee + 400,lockerNumber,trainerName);
		
		this.hasStreamAccess = hasStreamAccess;
	}
	
	double monthlyCharge() {
		return super.monthlyCharge() + 250;
	}
	@Override
	void showCard() {
		super.showCard();
	    System.out.println("Member Type: VIP");
		System.out.println("Stream Access" + hasStreamAccess);
	}
}

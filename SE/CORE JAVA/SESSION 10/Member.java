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
	double monthlyCharge() {

        return monthlyFee;
    }

    // Renewal without Coupon
    double renewalAmount(int months) {

        return months * monthlyCharge();
    }

    // Renewal with Coupon
    double renewalAmount(int months, String couponCode) {

        double amount = months * monthlyCharge();

        if ("GYM10".equals(couponCode)) {

            amount = amount - (amount * 0.10);
        }

        return amount;
    }
}
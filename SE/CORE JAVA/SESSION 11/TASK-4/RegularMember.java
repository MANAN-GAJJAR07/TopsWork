
public class RegularMember extends Member {

    RegularMember(int memberId, String name, String city, double monthlyFee) {
        super(memberId, name, city, monthlyFee);
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }

    @Override
    public String billLabel() {
        return "Regular Member";
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("Type: Regular");
    }
}

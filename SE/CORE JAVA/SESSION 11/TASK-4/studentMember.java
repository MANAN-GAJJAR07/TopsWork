
public class studentMember extends Member {

    private String collegeName;

    studentMember(int memberId, String name, String city,
                  double monthlyFee, String collegeName) {

        super(memberId, name, city, monthlyFee * 0.80);
        this.collegeName = collegeName;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }

    @Override
    public String billLabel() {
        return "Student Member";
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("College: " + collegeName);
        System.out.println("Type: Student");
    }
}

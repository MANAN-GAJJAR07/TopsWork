
public class studentMember extends Member {

    private String collegeName;

    studentMember(int memberId, String name, String city,
                  double monthlyFee, String collegeName) {

        super(memberId, name, city, monthlyFee * 0.80);
        this.collegeName = collegeName;
    }

    @Override
    double monthlyCharge() {
        return getMonthlyFee();
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("College: " + collegeName);
        System.out.println("Type: Student");
    }
}

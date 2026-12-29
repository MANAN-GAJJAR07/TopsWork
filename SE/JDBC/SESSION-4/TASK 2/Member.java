
public class Member {

    private int memberId;
    private String fullName;
    private String city;
    private String plan;
    private double monthlyFee;

    // Constructor
    public Member(int memberId, String fullName, String city,
            String plan, double monthlyFee) {

        this.memberId = memberId;
        this.fullName = fullName;
        this.city = city;
        this.plan = plan;
        this.monthlyFee = monthlyFee;
    }

    // Getters
    public int getMemberId() {
        return memberId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getCity() {
        return city;
    }

    public String getPlan() {
        return plan;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    // toString method
    @Override
    public String toString() {

        return "ID: " + memberId
                + ", Name: " + fullName
                + ", City: " + city
                + ", Plan: " + plan
                + ", Monthly Fee: " + monthlyFee;
    }
}

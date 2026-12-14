
public abstract class Member implements Billable {

    private int memberId;
    private String name;
    private String city;
    private double monthlyFee;

    Member(int memberId, String name, String city, double monthlyFee) {
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee >= 500 && monthlyFee <= 5000) {
            this.monthlyFee = monthlyFee;
        } else {
            System.out.println("Invalid fee");
        }
    }

    protected String membershipCode() {
        return "GYM-" + memberId;
    }

    String branchName() {
        return "Ahmedabad Main Branch";
    }

    void showCard() {
        System.out.println("Member ID: " + getMemberId());
        System.out.println("Membership Code: " + membershipCode());
        System.out.println("Name: " + getName());
        System.out.println("City: " + getCity());
        System.out.println("Monthly Fee: " + getMonthlyFee());
    }

    public abstract double monthlyCharge();

    public abstract String billLabel();
}

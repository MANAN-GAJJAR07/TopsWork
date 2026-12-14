
public class PremiumMember extends Member {

    private int lockerNumber;
    private String trainerName;

    PremiumMember(int memberId, String name, String city,
                  double monthlyFee, int lockerNumber, String trainerName) {

        super(memberId, name, city, monthlyFee + 800);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee() + 150;
    }

    @Override
    public String billLabel() {
        return "Premium Member";
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("Locker: " + lockerNumber);
        System.out.println("Trainer: " + trainerName);
        System.out.println("Type: Premium");
    }
}

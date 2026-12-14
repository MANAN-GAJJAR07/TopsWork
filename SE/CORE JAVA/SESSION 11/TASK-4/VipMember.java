
public class VipMember extends PremiumMember {

    private boolean hasSteamAccess;

    VipMember(int memberId, String name, String city,
              double monthlyFee, int lockerNumber,
              String trainerName, boolean hasSteamAccess) {

        super(memberId, name, city, monthlyFee + 400,
                lockerNumber, trainerName);

        this.hasSteamAccess = hasSteamAccess;
    }

    @Override
    public double monthlyCharge() {
        return super.monthlyCharge() + 250;
    }

    @Override
    public String billLabel() {
        return "VIP Member";
    }

    @Override
    void showCard() {
        super.showCard();
        System.out.println("Type: VIP");
        System.out.println("Steam Access: " + hasSteamAccess);
    }
}

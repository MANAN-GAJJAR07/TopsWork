
public class LockerRental implements Billable {

    private int lockerNumber;

    LockerRental(int lockerNumber) {
        this.lockerNumber = lockerNumber;
    }

    @Override
    public double monthlyCharge() {
        return 300;
    }

    @Override
    public String billLabel() {
        return "Locker Rental " + lockerNumber;
    }
}

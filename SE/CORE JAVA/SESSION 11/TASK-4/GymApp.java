
public class GymApp {

    public static void main(String[] args) {

        RegularMember m1 = new RegularMember(
                101, "Manan", "Ahmedabad", 1500);

        studentMember s1 = new studentMember(
                102, "Yash", "Surendranagar", 1500, "LJ College");

        studentMember s2 = new studentMember(
                103, "Yashvi", "Ahmedabad", 1500, "LJ College");

        PremiumMember p1 = new PremiumMember(
                104, "Raj", "Ahmedabad", 1500, 10, "Amit");

        PremiumMember p2 = new PremiumMember(
                105, "Harsh", "Surendranagar", 1500, 11, "Rahul");

        VipMember v1 = new VipMember(
                106, "Mihir", "Ahmedabad", 1500, 12, "Amit", true);

        LockerRental l1 = new LockerRental(20);
        LockerRental l2 = new LockerRental(21);

        Billable[] bills = {
            m1, s1, s2, p1, p2, v1, l1, l2
        };

        double total = 0;

        for (int i = 0; i < bills.length; i++) {

            System.out.println("Bill: " + bills[i].billLabel());

            System.out.println("Monthly Charge: "
                    + bills[i].monthlyCharge());

            total = total + bills[i].monthlyCharge();

            System.out.println("--------------------");
        }

        System.out.println("Grand Total: " + total);
    }
}

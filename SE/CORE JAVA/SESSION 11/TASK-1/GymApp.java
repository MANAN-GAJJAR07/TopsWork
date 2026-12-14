public class GymApp {

    public static void main(String[] args) {

        Member m1 = new Member(101, "Manan", "Ahmedabad", 1500);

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

        Member[] members = {m1, s1, s2, p1, p2, v1};

        double total = 0;

        for (int i = 0; i < members.length; i++) {

            members[i].showCard();

            System.out.println("Monthly Charge: "
                    + members[i].monthlyCharge());

            total = total + members[i].monthlyCharge();

            System.out.println("--------------------");
        }

        System.out.println("Total Monthly Collection: " + total);


        m1.setMonthlyFee(450);
        m1.setMonthlyFee(1800);

        System.out.println("Updated Fee: " + m1.getMonthlyFee());
    }
}

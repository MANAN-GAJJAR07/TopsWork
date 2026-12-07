//3.
//<p>Add nested `for` loops to print the demand for 3 floors with 4 flats each (flats 101 to 104, 201 to 204 and 301 to 304) at ₹1,800 per flat and ₹2,200 on floor 
//3. Use `continue` to skip vacant flats whose number ends in 04, and `break` to stop as soon as the running demand crosses ₹15,000.
//Keep the final figure in a variable `totalDemand`.</p>

public class floorFlats {

    public static void main(String[] args) {

        int Totaldemands = 0;
        int amount;

        for(int floor = 1; floor <= 3; floor++) {

            for(int flats = 1; flats <= 4; flats++) {

                int flatNo = floor * 100 + flats;

                if(flats == 4) {
                    continue;
                }

                if(floor == 3) {
                    amount = 2200;
                }
                else {
                    amount = 1800;
                }

                Totaldemands = Totaldemands + amount;

                System.out.println("Flat " + flatNo + " Amount = " + amount);

                if(Totaldemands > 15000) {
                    break;
                }
            }

            if(Totaldemands > 15000) {
                break;
            }
        }

        System.out.println("Total Demand = " + Totaldemands);
    }
}

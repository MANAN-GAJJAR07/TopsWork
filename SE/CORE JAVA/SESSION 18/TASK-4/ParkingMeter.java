//<p>Finish 'ParkingApp.java': keep the three meters and threads in two `ArrayList`s, start them in a loop, `join()` them all, then add up each meter's fee in `main` 
//and write one line per bay plus 'Total collected: ₹X' (expected ₹225) to 'parking_summary.txt' using `FileWriter`. Submit the 'ParkingLot' folder with the summary file.
//Hint: Add a `getFee()` method to `ParkingMeter` so `main` can read each fee after the threads end.</p>


public class ParkingMeter implements Runnable {

    String bayName;
    double ratePerTick;
    int delayMillis;
    double fee = 0;

    ParkingMeter(String bayName, double ratePerTick, int delayMillis) {
        this.bayName = bayName;
        this.ratePerTick = ratePerTick;
        this.delayMillis = delayMillis;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(delayMillis);
                fee = fee + ratePerTick;
                System.out.println(bayName + " fee: ₹" + fee);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + bayName);
                break;
            }
        }
    }
    double getFee() {
        return fee;
    }
}

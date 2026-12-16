//<p>Create a folder 'ParkingLot' with a class `ParkingMeter` in 'ParkingMeter.java' that implements `Runnable`. Its constructor takes `bayName`, `ratePerTick` 
//(₹) and `delayMillis`; `run()` repeats 5 times: waits with `Thread.sleep(delayMillis)`, adds the rate to a `fee` field and prints 'Bay-1 fee: ₹X'.
//Start one meter with `new Thread(meter).start()` from 'ParkingApp.java'. Hint: `Thread.sleep()` throws the checked `InterruptedException`, so wrap it in try-catch.</p>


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
}

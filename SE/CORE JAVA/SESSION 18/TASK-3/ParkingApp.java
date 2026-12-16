//<p>Run three bays at the same time: create meters 'Bay-1', 'Bay-2' and 'Bay-3' with rates ₹10, ₹15 and ₹20 and delays of 1000, 1500 and 2000 ms, 
//each in its own `Thread`, and start all three from 'ParkingApp.java' so that their lines appear mixed together. Constraint: Do not use `synchronized`,
//`ExecutorService` or a static variable shared between the meters.</p>

public class ParkingApp {
    public static void main(String[] args) {
    	// Create three parking meters
        ParkingMeter meter1 = new ParkingMeter("Bay-1", 10, 1000);
        ParkingMeter meter2 = new ParkingMeter("Bay-2", 15, 1500);
        ParkingMeter meter3 = new ParkingMeter("Bay-3", 20, 2000);

        Thread thread1 = new Thread(meter1);
        Thread thread2 = new Thread(meter2);
        Thread thread3 = new Thread(meter3);

        thread1.start();
        thread2.start();
        thread3.start();	
    }
}

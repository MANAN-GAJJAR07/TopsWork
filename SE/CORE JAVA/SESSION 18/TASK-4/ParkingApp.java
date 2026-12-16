
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class ParkingApp {

    public static void main(String[] args) {

        ArrayList<ParkingMeter> meters = new ArrayList<>();
        meters.add(new ParkingMeter("Bay-1", 10, 1000));
        meters.add(new ParkingMeter("Bay-2", 15, 1500));
        meters.add(new ParkingMeter("Bay-3", 20, 2000));

        ArrayList<Thread> threads = new ArrayList<>();
        for (ParkingMeter meter : meters) {
            threads.add(new Thread(meter));
        }


        System.out.println("===== PARKING STARTED =====");
        for (Thread thread : threads) {
            thread.start();
        }

 
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted.");
                Thread.currentThread().interrupt();
                return;
            }
        }


        double total = 0;
        FileWriter writer = null;
        try {
            writer = new FileWriter("parking_summary.txt");
            writer.write("===== PARKING SUMMARY =====\n");
            for (ParkingMeter meter : meters) {
                writer.write(meter.bayName + " collected: ₹" + meter.getFee() + "\n");
                total = total + meter.getFee();
            }
            writer.write("Total collected: ₹" + total + "\n");
            System.out.println("\nParking summary saved successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error while closing file.");
            }
        }
    }
}

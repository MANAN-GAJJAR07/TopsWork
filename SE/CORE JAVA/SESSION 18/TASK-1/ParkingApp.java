public class ParkingApp {
    public static void main(String[] args) {
        ParkingMeter meter = new ParkingMeter("Bay-1", 10, 1000);
        Thread thread = new Thread(meter);
        thread.start();
    }
}

//
//<p>Extend 'ParkingApp.java' to display the lifecycle states of one meter thread by printing `thread.getState()` before `start()`, about half a second after starting,
//and after `join()` has returned (you should see NEW, TIMED_WAITING and TERMINATED). Hint: Use `Thread.sleep(500)` in `main` before the second check; `join()` 
//makes `main` wait for the thread to finish.</p>

public class ParkingApp {
    public static void main(String[] args) {
    	ParkingMeter meter = new ParkingMeter("Bay-1", 10, 1000);
        Thread thread = new Thread(meter);
        System.out.println("Before Start: " + thread.getState());
        thread.start();

        try {
            Thread.sleep(500);
            System.out.println("After Start: " + thread.getState());
            thread.join();
            System.out.println("After Join: " + thread.getState());
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }	
    }
}

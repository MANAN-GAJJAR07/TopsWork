//<p>Create 'AddOrder.java' that appends one new order line to 'tiffin_orders.txt' using `new FileWriter("tiffin_orders.txt", true)`, 
//keeping the existing orders. Run it 3 times, changing the order details in the code each time, so the file ends with 9 lines. Hint: 
//In Eclipse or IntelliJ, a relative file name is created in the project's root folder.</p>

import java.io.FileWriter;
import java.io.IOException;

public class AddOrder {
	public static void main(String[] args) {
		FileWriter writer = null;
		try {
			writer = new FileWriter("tiffin_orders.txt",true);
			writer.write("Mihir Satani,Veg Thali,18,2520\n");

            System.out.println("New order added successfully.");
		} catch (IOException e) {
			System.out.println("Error:" + e.getMessage());
		}	finally {
			try {

                if (writer != null) {
                    writer.close();
                    System.out.println("File closed successfully.");
                }

            } catch (IOException e) {

                System.out.println("Error while closing file.");
            }
		}
	}
}

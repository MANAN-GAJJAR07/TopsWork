//<p>Write 'TiffinOrderBook.java' that uses `FileWriter` to save 6 tiffin orders to a text file named 'tiffin_orders.txt', one order per line 
//in the format 'customer,plan,days,amount' (for example Asha Patel,Veg Thali,26,3640), with amounts between ₹1,000 and ₹5,000. Handle `IOException`
//with try-catch-finally and close the writer in `finally`. Hint: `write()` does not add a line break; end each line with `\n`. 
//Constraint: Do not use try-with-resources.</p>


import java.io.FileWriter;
import java.io.IOException;

public class TiffinOrderBook {
	public static void main(String[] args) {
		FileWriter writer = null;
		
		try {
			writer = new FileWriter("tiffin_orders.txt");
			
			writer.write("Raj Patel,Veg Thali,26,3640\n");
            writer.write("Manan Gajjar,Gujarati Thali,20,3000\n");
            writer.write("Shakti Joshi,Jain Thali,15,2250\n");
            writer.write("Yash Mehta,Special Thali,25,4500\n");
            writer.write("Yug Patel,Veg Thali,10,1400\n");
            writer.write("Harsh Shah,Gujarati Thali,30,4200\n");
            System.out.println("All 6 orders saved successfully.");

		} catch (IOException  e) {
			System.out.println("Error:" + e.getMessage());
		}	finally {
			try {
				if(writer != null) {
					writer.close();
					System.out.println("File closed successfully");
				}
			} catch (IOException e) {
				System.out.println("Error while closing file");
			}
		}
	}
}

//
//<p>Create 'ReadOrders.java' that reads 'tiffin_orders.txt' with `FileReader`, one character at a time, printing the text exactly as stored,
//and then prints the number of orders by counting the line breaks. Hint: `read()` returns an `int`; cast it with `(char)` to print it, 
//and -1 means the end of the file.</p>

import java.io.FileReader;
import java.io.IOException;

public class ReadOrders {
	public static void main(String[] args) {
		FileReader reader = null;
		
		int character;
		int linecount = 0;
		
		try {
			reader = new FileReader("tiffin_orders.txt");
			System.out.println("TIFFIN ORDERS\n");
			while((character = reader.read()) != -1) {
				System.out.print((char)character);
				if(character == '\n') {
					linecount++;
				}
			}
			System.out.println("Total orders:" + linecount);
		} catch (IOException e) {
			System.out.println("Error:" + e.getMessage());
		} finally {
			try {
			if (reader != null) {
                reader.close();
                System.out.println("File closed successfully.");
            }

        } catch (IOException e) {

            System.out.println("Error while closing file.");
        }
		}
	}
}

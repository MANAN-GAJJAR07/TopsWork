//<p>Finish by creating 'BackupOrders.java' that copies 'tiffin_orders.txt' to 'tiffin_backup.txt' byte by byte using `FileInputStream.read()` and
//`FileOutputStream.write(int)`. Then run 'TiffinOrderBook', 'AddOrder', 'ReadOrders' and 'BackupOrders' in that order and submit the folder 'TiffinOrderBook' 
//with all four .java files and both .txt files.</p>

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BackupOrders {
	public static void main(String[] args) {
		 FileInputStream input = null;
	     FileOutputStream output = null;
	     
	     int data;
	     
	     try {
	    	 input = new FileInputStream("tiffin_orders.txt");

	         output = new FileOutputStream("tiffin_backup.txt");
	         
	         while ((data = input.read()) != -1) {

	                output.write(data);
	            }

	            System.out.println("Backup created successfully.");
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			try {

                if (input != null) {
                    input.close();
                }

                if (output != null) {
                    output.close();
                }

                System.out.println("Files closed successfully.");

            } catch (IOException e) {

                System.out.println("Error while closing files.");
            }
		}
	}
}

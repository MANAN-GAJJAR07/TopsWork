

package HardwareStock;

import java.util.HashMap;

public class HardwareStock {
	public static void main(String[] args) {
		HashMap<String,Item> stock = new HashMap<>();
		stock.put("HW-101", new Item("HW-101", "Hammer", 350, 20));
        stock.put("HW-102", new Item("HW-102", "Screwdriver", 150, 15));
        stock.put("HW-103", new Item("HW-103", "Drill Machine", 2500, 10));
        stock.put("HW-104", new Item("HW-104", "Pliers", 250, 0));
        stock.put("HW-105", new Item("HW-105", "Wrench", 400, 12));
        stock.put("HW-106", new Item("HW-106", "Measuring Tape", 200, 0));
        stock.put("HW-107", new Item("HW-107", "Electric Saw", 3500, 8));
        stock.put("HW-108", new Item("HW-108", "Paint Brush", 100, 25));
        System.out.println("===== ITEM SEARCH =====");

        Item item1 = stock.get("HW-101");
        if (item1 != null) {
            System.out.println("Item Found: " + item1.name);
        } else {
            System.out.println("Item not found");
        }


        Item item2 = stock.get("HW-105");
        if (item2 != null) {
            System.out.println("Item Found: " + item2.name);
        } else {
            System.out.println("Item not found");
        }


        Item item3 = stock.get("HW-999");
        if (item3 != null) {
            System.out.println("Item Found: " + item3.name);
        } else {
            System.out.println("Item not found");
        }



        System.out.println("\n===== UPDATE QUANTITY =====");
        if (stock.containsKey("HW-103")) {
            Item item = stock.get("HW-103");
            item.quantity = item.quantity + 25;
            System.out.println("Updated Quantity: " + item.quantity);
        } else {
            System.out.println("Item not found");
        }
	}
}

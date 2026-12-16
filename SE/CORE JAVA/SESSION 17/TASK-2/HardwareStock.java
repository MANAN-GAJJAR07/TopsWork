//<p>Change the map in 'HardwareStock.java' to a `LinkedHashMap` and print the whole stock with a for-each loop over `entrySet()`, 
//showing code, name, price and quantity in the order you added the items. Constraint: Do not loop over `keySet()` and call `get()`; 
//use `Map.Entry` with `getKey()` and `getValue()`.</p>

package HardwareStock;

import java.util.LinkedHashMap;
import java.util.Map;

public class HardwareStock {
    public static void main(String[] args) {
        LinkedHashMap<String, Item> stock = new LinkedHashMap<>();

        stock.put("HW-101", new Item("HW-101", "Hammer", 350, 20));
        stock.put("HW-102", new Item("HW-102", "Screwdriver", 150, 15));
        stock.put("HW-103", new Item("HW-103", "Drill Machine", 2500, 10));
        stock.put("HW-104", new Item("HW-104", "Pliers", 250, 0));
        stock.put("HW-105", new Item("HW-105", "Wrench", 400, 12));
        stock.put("HW-106", new Item("HW-106", "Measuring Tape", 200, 0));
        stock.put("HW-107", new Item("HW-107", "Electric Saw", 3500, 8));
        stock.put("HW-108", new Item("HW-108", "Paint Brush", 100, 25));

        System.out.println("===== HARDWARE STOCK =====");
        for (Map.Entry<String, Item> entry : stock.entrySet()) {
            Item item = entry.getValue();
            System.out.println("Item Code: " + entry.getKey());
            System.out.println("Name: " + item.name);
            System.out.println("Price: " + item.price);
            System.out.println("Quantity: " + item.quantity);
            System.out.println("-------------------------");
        }
        System.out.println("Total Items: " + stock.size());
    }
}
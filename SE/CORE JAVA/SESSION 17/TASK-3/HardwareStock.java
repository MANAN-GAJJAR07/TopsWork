//<p>Use an `Iterator<Map.Entry<String, Item>>` with `hasNext()`, `next()` and `remove()` to delete every item whose quantity is
//0 (make at least 2 of your 8 items out of stock), printing the map size before and after. Hint: Calling `stock.remove(key)` inside 
//a for-each loop throws `ConcurrentModificationException`; use the iterator's own `remove()`.</p>

package HardwareStock;

import java.util.Iterator;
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
        

        System.out.println("\nBefore Removing: " + stock.size() + "\n");
        
        Iterator<Map.Entry<String, Item>> iterator = stock.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Item> entry = iterator.next();
            Item item = entry.getValue();
            if (item.quantity == 0) {
                System.out.println("Removing: " + item.name);
                iterator.remove();
            }
        }
        System.out.println("\nAfter Removing: " + stock.size());
    }
}
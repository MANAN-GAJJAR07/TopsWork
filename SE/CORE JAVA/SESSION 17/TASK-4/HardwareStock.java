//<p>Finish 'HardwareStock.java' with a restock report: copy the items with quantity 10 or less into a new `ArrayList<Item>`, make `Item` implement
//`Comparable<Item>` so `compareTo` orders by price, sort the list with `Collections.sort()`, and print it cheapest first.
//Make sure at least 3 items qualify, and submit the 'HardwareStock' folder. Hint: Use `Double.compare(this.price, other.price)` inside `compareTo`.</p>

package HardwareStock;

import java.util.ArrayList;
import java.util.Collections;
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

     // TASK 1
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


        // TASK 2
        System.out.println("\n===== HARDWARE STOCK =====");
        for (Map.Entry<String, Item> entry : stock.entrySet()) {
            Item item = entry.getValue();
            System.out.println("Item Code: " + entry.getKey());
            System.out.println("Name: " + item.name);
            System.out.println("Price: " + item.price);
            System.out.println("Quantity: " + item.quantity);
            System.out.println("-------------------------");
        }


        // TASK 3
        System.out.println("\n===== REMOVE OUT OF STOCK =====");
        System.out.println("Before Removing: " + stock.size());
        Iterator<Map.Entry<String, Item>> iterator =
                stock.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Item> entry = iterator.next();
            Item item = entry.getValue();
            if (item.quantity == 0) {
                System.out.println("Removing: " + item.name);
                iterator.remove();
            }
        }

        System.out.println("After Removing: " + stock.size());


        // TASK 4
        ArrayList<Item> restockList = new ArrayList<>();
        for (Item item : stock.values()) {
            if (item.quantity <= 10) {
                restockList.add(item);
            }
        }
        Collections.sort(restockList);
    

        System.out.println("\n===== RESTOCK REPORT =====");
        for (Item item : restockList) {
            System.out.println("Item Code: " + item.itemCode);
            System.out.println("Name: " + item.name);
            System.out.println("Price: " + item.price);
            System.out.println("Quantity: " + item.quantity);
            System.out.println("-------------------------");
        }
        System.out.println("Total Restock Items: " + restockList.size());
    }
}
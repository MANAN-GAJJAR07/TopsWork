//<p>Create a folder 'HardwareStock' with 'Item.java' (fields `itemCode` like 'HW-101', `name`, `price` and `quantity`, plus a constructor) and
//'HardwareStock.java', which stores 8 items of a fictional hardware shop in a `HashMap<String, Item>` keyed by `itemCode`. Look up 3 codes with `get()`,
//one of them missing (print 'Item not found'), and raise the quantity of one item by 25 after checking it with `containsKey()`.</p>


package HardwareStock;

public class Item {

    String itemCode;
    String name;
    double price;
    int quantity;

    Item(String itemCode, String name, double price, int quantity) {

        this.itemCode = itemCode;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

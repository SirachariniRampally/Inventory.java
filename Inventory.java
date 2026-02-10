import java.io.*;
import java.util.*;

class Product implements Serializable {
    String id, name;
    int qty;
    double price;

    Product(String id, String name, int qty, double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }

    public String toString() {
        return id + " " + name + " Qty:" + qty + " Price:" + price;
    }
}

public class Inventory {
    static HashMap<String, Product> map = new HashMap<>();

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // ADD
        System.out.print("Enter id: ");
        String id = sc.next();
        if (!map.containsKey(id)) {
            map.put(id, new Product(id, "Pen", 10, 5.0));
        }

        // VIEW
        map.values().forEach(System.out::println);

        // SAVE
        ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("data.dat"));
        oos.writeObject(map);
        oos.close();
    }
}

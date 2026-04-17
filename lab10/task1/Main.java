package task1;

import java.util.*;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();
        products.add(new Product("Phone", 300, true));
        products.add(new Product("Mouse", 25, true));
        products.add(new Product("Keyboard", 45, false));
        products.add(new Product("USB Cable", 10, true));
        products.add(new Product("Monitor", 150, true));

        Predicate<Product> isAffordable = p -> p.price < 50 && p.inStock;

        products.removeIf(p -> !isAffordable.test(p));

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
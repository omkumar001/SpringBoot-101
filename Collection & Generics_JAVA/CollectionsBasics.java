import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class CollectionsBasics {
    public static void main(String[] args) {
        System.out.println("Welcome to Collections and Generics !!");

        List<String> productNames = new ArrayList<>();
        productNames.add("Apple");
        productNames.add("Table");
        productNames.add("Apple");
        productNames.add("Books");
        productNames.add("Pencil");
        System.out.println("Total no. of products : "+productNames.size());
        System.out.println("Product no. 3 is : "+productNames.get(2));

        Set<String> productNames1 = new HashSet<>(productNames);
        System.out.println("Total no. of unique products : "+productNames1.size());

        Map<Integer,String> products = new HashMap<>();
        products.put(1,"Apple");
        products.put(2,"Table");
        products.put(3,"Books");
        products.put(4,"Pencil");
        products.put(5,"Chips");
        System.out.println("Product with id 1 is : "+products.get(1));
        products.put(1, "Soft Toy");
        System.out.println("Product with id 1 is : "+products.get(1));

        Queue<Integer> productId = new ArrayDeque<>();
        productId.offer(1);
        productId.offer(3);
        productId.offer(5);
        System.out.println("Processing the 1st order : "+products.get(productId.poll()));
        System.out.println("2nd order is : "+products.get(productId.peek()));

    }
}

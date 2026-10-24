import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPerformanceDemo {
    public static void main(String[] args) {
        // Exercise 1 — ArrayList
        List<String> products = new ArrayList<>();
        products.add("Pencil");
        products.add("Books");
        products.add("Table");
        products.add("Chair");
        products.add("Fruits");
        System.out.println("Product at 3rd index is : "+products.get(3));
        //products.set(1, "Chocolates");
        products.add(1,"Chocolates");
        System.out.println("Updated product at index 1 is : "+products.get(1));
        // for(int i = 2; i < products.size() - 1; i++){
        //     products.set(i, products.get(i+1));
        // }
        products.remove(2);
        for (String product : products) {
            System.out.println(product);
        }

        // Exercise 2 — LinkedList
        List<String> tasks = new LinkedList<>();
        tasks.add("Sleep");
        tasks.add("Wake Up");
        tasks.add("Brush");
        tasks.add("Shower");
        tasks.add("Study");
        tasks.addFirst("Revise");
        tasks.addLast("Sleep");
        tasks.removeFirst();
        tasks.removeLast();
        System.out.println("Task at index 3 is : "+tasks.get(3));
        for (String task : tasks){
            System.out.println(task);
        }

        // Exercise 3 — Compare the behavior
        // Without benchmarking yet, explain why indexed retrieval differs between the two implementations. Do not assume that a single timing measurement proves which data structure is faster.
        // Solution : Indexed retrival in case of ArrayList() is a constant time O(1) operation, whereas in case of LinkedList the index retrival is O(N) for searching the node and then O(1) getting its value, provided we don't have the reference to the nodes whose value we want to retrieve ..
    }
}

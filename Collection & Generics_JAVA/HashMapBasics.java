import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Product {
    private final int id;

    Product(int id){
        this.id = id;
    }

    @Override 
    public boolean equals(Object obj){
        if (this == obj){
            return true;
        }

        if(obj == null || this.getClass() != obj.getClass()){
            return false;
        }
        Product p = (Product) obj;
        return this.id == p.id;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(id);
    }

}

public class HashMapBasics {
    public static void main(String[] args) {
        // Exercise 1 — Basic operations
        Map<Integer,String> products= new HashMap<>();
        products.put(101, "Pencil");
        products.put(102, "Table");
        products.put(103, "Chair");
        products.put(104, "Fruits");
        products.put(105, "Chocolates");
        System.out.println("Product with id 103 is : "+products.get(103));
        products.put(103, "Milk");
        System.out.println("Product with id 103 is : "+products.get(103));
        System.out.println("Product with id 107 exists : "+products.containsKey(107));
        System.out.println("Size of the Map is : "+products.size());
        products.remove(103);
        System.out.println("Size of the Map is : "+products.size());

        // Exercise 2 — Demonstrate a collision
        String s1 = new String("FB");
        String s2 = new String("Ea");
        System.out.println("Hash Code of s1 is : "+s1.hashCode());
        System.out.println("Hash Code of s2 is : "+s2.hashCode());
        System.out.println("Strings are equal in reference : "+ (s1 == s2));
        System.out.println("Strings are equal : "+s1.equals(s2));

        Map<String,Integer> strings = new HashMap<>();
        strings.put(s1, 101);
        strings.put(s2, 102);
        System.out.println("String s1 value is : "+strings.get(s1));
        System.out.println("String s2 value is : "+strings.get(s2));

        // 1. Explain why the collision does not cause one entry to overwrite the other.
        // - Because both are not equal() , while is like checked while inserting the key if the other key exists in the same bucket.


        // Exercise 3 — Custom key
        Product p1 = new Product(101);
        Product p2 = new Product(101);
        System.out.println(p1.equals(p2)); // true
        System.out.println(p1.hashCode() == p2.hashCode()); // true
        Map<Product,String> product = new HashMap<>();
        product.put(new Product(101), "Apple");
        System.out.println("Product with id 101 is : "+product.get(new Product(101)));
        // Explain why this works.
        // - It works because the moment we look for the product with the Key 101 ,
        //  it uses the hashCode to deterime the bucket index , which comes out to be the same in our case due to the override, becuse we have used id to create the hash.
        // And then once it get the bucket index , then it looks in that bucket if the key = 101 already exists using the equals() method.
        // Which is again overridden in our case with the id property , so , it display the product already mapped to it.

    }
}

package JavaCoreExampleCodes;
import java.util.Objects;

// Defines a Product class.
class Product {

    // Stores the product's unique identifier.
    private int productId;

    // Stores the product's name.
    private String productName;

    // Stores the product's price.
    private double price;

    // Initializes a Product object.
    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Overrides the equals method inherited from Object.
    @Override
    public boolean equals(Object obj) {

        // Checks whether both references point to the same object.
        if (this == obj) {
            return true;
        }

        // Checks whether the other reference is null.
        if (obj == null) {
            return false;
        }

        // Checks whether both objects have the same runtime class.
        if (getClass() != obj.getClass()) {
            return false;
        }

        // Converts the Object reference to a Product reference.
        Product other = (Product) obj;

        // Compares product identifiers to determine logical equality.
        return productId == other.productId;
    }

    // Overrides the hashCode method inherited from Object.
    @Override
    public int hashCode() {

        // Generates a hash code using the product identifier.
        return Objects.hash(productId);
    }

    // Overrides the toString method inherited from Object.
    @Override
    public String toString() {

        // Returns a readable representation of the Product object.
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", price=" + price +
                '}';
    }
}

// Provides the program entry point.
public class ProductTest {

    // The JVM starts execution from the main method.
    public static void main(String[] args) {

        // Creates the first Product object.
        Product p1 = new Product(101, "Keyboard", 1500.0);

        // Creates a second Product object with the same identifier.
        Product p2 = new Product(101, "Mechanical Keyboard", 2500.0);

        // Creates a third Product object with a different identifier.
        Product p3 = new Product(102, "Mouse", 800.0);

        // Compares p1 and p2 using the overridden equals method.
        System.out.println(p1.equals(p2));

        // Compares p1 and p3 using the overridden equals method.
        System.out.println(p1.equals(p3));

        // Prints the hash code of p1.
        System.out.println(p1.hashCode());

        // Prints the hash code of p2.
        System.out.println(p2.hashCode());

        // Prints the readable representation of p1.
        System.out.println(p1);
    }
}

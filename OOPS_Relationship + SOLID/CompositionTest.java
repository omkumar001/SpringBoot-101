import java.util.ArrayList;
import java.util.List;

class OrderItem {
    private final String name;
    private final int count;
    OrderItem(String name, int count){
        this.name = name;
        this.count = count;
    }

    public String getName(){
        return this.name;
    }

    public int getCount(){
        return this.count;
    }
}

class Order {
    private final List<OrderItem> items = new ArrayList<>();
    public void addItem(String name, int count){
        items.add(new OrderItem(name,count));
    }

    public void displayOrder(){
        System.out.println("Order Details are as follows : ");
        for(OrderItem item : items){
            System.out.println(item.getName()+" x "+item.getCount());
        }
    }

}

public class CompositionTest {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem("Mango",3);
        order.addItem("Orange",5);
        order.displayOrder();
    }
}

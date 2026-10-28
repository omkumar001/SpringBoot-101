import java.util.ArrayList;
import java.util.List;

class GenericBox<T>{
    private T value;

    GenericBox(T value){
        this.value = value;
    }

    public T getValue(){
        return this.value;
    }

    public void setValue(T value){
        this.value = value;
    }

    public static <T> void printValue(T value){
        System.out.println("Value is : "+value);
    }

    public static <T extends Number> double calculateSum(T first, T second) {
        return first.doubleValue() + second.doubleValue();
    }

    public static <T extends Comparable<T>> T compareValue(T first, T second){
        return first.compareTo(second) > 0 ? first : second;
    }
   
    //  This method uses an upper bounded wildcards in such a way that it can accept any type which extends the Number class
    public static double calculateTotal(List<? extends Number> numbers){
        double sum = 0;
        for( Number num : numbers){
            sum = sum + num.doubleValue();
        }
        return sum;
    }

    // This method uses a lower bounded wildcard which allows to perfrom the operation on the collection because we know the type is Integer
    public static void addIntegers(List<? super Integer> destination){
        destination.add(10);
        destination.add(30);
        destination.add(20);
    }

    // It allows us to read from 1 list and copy into the another following the PECS rule ...
    public static void copyNumbers(List<? extends Number> source, List<? super Number> destination){
         for(Number num : source){
            destination.add(num);
         }
    }

}

 class CollectionUtils {

    public static <T> void copy(List<? extends T> source, List<? super T> destination) {
        for(T item : source){
            destination.add(item);
        }
    }
 }

class Employee3 {
    private final int id;
    private final String name;
    private final String role;

    Employee3(int id, String name, String role){
        this.id = id;
        this.name = name;
        this.role = role;
    }

    @Override 
    public String toString(){
        return "Employee { id : "+this.id+", name : "+this.name+", role : "+this.role+" }"; 
    }
}

public class GenericsAndWildcards {

    public static void main(String[] args) {
        // Exercise 1 — Generic Class and Generic Method
        GenericBox<String> box1 = new GenericBox<>("Hello World !!");
        box1.setValue("Java");
        System.out.println("Box1 value is : "+box1.getValue());

        GenericBox<Integer> box2 = new GenericBox <>(100);
        System.out.println("Box2 value is : "+box2.getValue());
        // box2.setValue("Wrong Assisgnment"); // Compile Error

        Employee3 employee = new Employee3(101,"Rahul","Senior SWE");
        GenericBox<Employee3> employees = new GenericBox<>(employee);
        System.out.println("Employees Value is : "+employees.getValue());

        GenericBox.printValue(101);
        GenericBox.printValue("SpringBoot");
        GenericBox.printValue(employee);

        // Exercise 2 — Bounded Type Parameters
        System.out.println(GenericBox.calculateSum(1,2));
        System.out.println(GenericBox.calculateSum(1.20,2.30));
        System.out.println(GenericBox.calculateSum(1l,2l));
        // System.out.println(GenericBox.calculateSum("Hello","World")); // Complie Error
        // Explain why String cannot be passed to the method.
        // - Because Intger , Double and Long is the subclass of the Number which supports addition operation, whereas String is a type which doesn't supports addition operation , so it's type is restricted to be passed in the method.

        System.out.println("Larger of (4, 3) is : "+ GenericBox.compareValue(4,3));
        System.out.println("Larger of (ABC, DEF) is : "+  GenericBox.compareValue("ABC","DEF"));

        // Exercise 3 — Wildcards and PECS
        List<Number> itemsList = new ArrayList<>(List.of(7.1, 6L, 4));
        // A. Calculate a total
        System.out.println("Sum of numbers is : "+GenericBox.calculateTotal(List.of(1,2,4)));
        System.out.println("Sum of numbers is : "+GenericBox.calculateTotal(List.of(1.4,2.3,4.1)));
        System.out.println("Sum of numbers is : "+GenericBox.calculateTotal(List.of(1L,2L,5L)));
        System.out.println("Sum of numbers is : "+GenericBox.calculateTotal(itemsList));
        // B. Add integers
        List<Integer> list = new ArrayList<>(List.of(1,3,6));
        GenericBox.addIntegers(list);
        System.out.println("List of numbers are : "+list);

        List<Object> list2 = new ArrayList<>(List.of("Java",1.01,2, employee));
        GenericBox.addIntegers(list2);
        System.out.println("List of numbers are : "+list2);
        // C. Copy elements
        GenericBox.copyNumbers(List.of(100,300,600), list2);
        System.out.println("List of numbers post copy are : "+list2);

        // Exercise 4 — A Practical Generic Utility
        CollectionUtils.copy(List.of(1,2,3),itemsList);
        System.out.println("Final list after first copy : "+itemsList);

        CollectionUtils.copy(List.of("Genrics","Wildcards"), list2);
        System.out.println("Final List of objects post copy are : "+list2);

       // Explain why the method works for both combinations.
       // - It works becuase the generic type T is used in both the source as well as the destination list which means it can accept any type.
        
       // Explain why this method is more flexible than accepting List<T> for both parameters.
        // - Because it uses the wildcard in combination with T following the PECS rule, which makes it more flexible to use .
    }
}

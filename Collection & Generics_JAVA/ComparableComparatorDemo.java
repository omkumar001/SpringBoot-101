import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

class Employee2 implements Comparable<Employee2> {
    private final int id;
    private final String name;
    private final double salary;

    Employee2(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public double getSalary(){
        return this.salary;
    }

    @Override 
    public int compareTo(Employee2 obj){
        return Integer.compare(this.id, obj.id);
    }

    @Override 
    public String toString(){
        return "Employee{ id : "+ this.id + ", name : "+ this.name + ", salary : "+ this.salary +"}";
    }
}

public class ComparableComparatorDemo {
    public static void main(String[] args) {
        // Exercise 1 — Comparable: Natural Ordering
        List<Employee2> employees = new ArrayList<>();
        employees.add(new Employee2(101, "Rahul", 95000));
        employees.add(new Employee2(103, "Akash", 90000));
        employees.add(new Employee2(105, "Pratik", 75000));
        employees.add(new Employee2(104, "Rohan", 105000));
        employees.add(new Employee2(102, "Pranav", 90000));
        System.out.println("\nEmloyees Order Initially : ");
        employees.forEach(System.out::println);
        Collections.sort(employees);
        System.out.println("\nEmloyees Order after using Comparable : ");
        employees.forEach(System.out::println);
        // employees.sort(null); Can also use this for default order sorting ..

        // Exercise 2 — Comparator: Multiple Ordering Rules
        Comparator<Employee2> byIncreasingSalary = Comparator.comparingDouble(Employee2::getSalary);
        Comparator<Employee2> byDecreasingSalary = Comparator.comparingDouble(Employee2::getSalary).reversed();
        Comparator<Employee2> byName = Comparator.comparing(Employee2::getName);
        Comparator<Employee2> bySalaryDescendingAndThenAscendingName = byDecreasingSalary.thenComparing(Employee2::getName);
        employees.sort(byIncreasingSalary);
        System.out.println("\nEmloyees Order after sorting by Increasing Salary : ");
        employees.forEach(System.out::println);
        employees.sort(byDecreasingSalary);
        System.out.println("\nEmloyees Order after sorting by Decreasing Salary : ");
        employees.forEach(System.out::println);
        employees.sort(byName);
        System.out.println("\nEmloyees Order after sorting by names in ascending order : ");
        employees.forEach(System.out::println);
        employees.sort(bySalaryDescendingAndThenAscendingName);
        System.out.println("\nEmloyees Order after sorting by Decreasing Salary and if equal then by names in alpahbetical order : ");
        employees.forEach(System.out::println);

        // Exercise 3 — Custom Objects in a TreeSet
        Set<Employee2> employees1 = new TreeSet<>(Comparator.comparingDouble(Employee2::getSalary));
        employees1.add(new Employee2(101, "Amit", 80000));
        employees1.add(new Employee2(102, "Riya", 80000));
        employees1.add(new Employee2(103, "Rahul", 95000));

        System.out.println("\nSize of the set is : "+employees1.size());
        employees1.forEach(System.out::println);

        // Explain why the two employees with salary 80,000 may not both be retained.
        // - Because the TreeSet is based on the comparator using the salary which is same in both the Amit and Riya . So , the entry for Riya is skipped ..

        Set<Employee2> employees2 = new TreeSet<>(Comparator.comparingDouble(Employee2::getSalary).thenComparing(Employee2::getId));
        employees2.add(new Employee2(101, "Amit", 80000));
        employees2.add(new Employee2(102, "Riya", 80000));
        employees2.add(new Employee2(103, "Rahul", 95000));

        System.out.println("\nSize of the set is : "+employees2.size());
        employees2.forEach(System.out::println);


    }
}

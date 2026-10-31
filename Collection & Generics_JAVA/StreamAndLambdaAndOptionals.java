import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee4 {
    private final int id;
    private final String name;
    private final String department;
    private final double salary;

    public Employee4(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}

public class StreamAndLambdaAndOptionals {
    public static void main(String[] args) {
         List<Employee4> employees = List.of(new Employee4(1, "Aman", "Engineering", 1800000),
                                            new Employee4(2, "Priya", "HR", 1200000),
                                            new Employee4(3, "Rahul", "Engineering", 2200000),
                                            new Employee4(4, "Neha", "Engineering", 1600000),
                                            new Employee4(5, "Vikram", "Finance", 1400000));
        // Exercise 1 — Filtering, Transformation, and Optional
        List<Employee4> employeesList1 = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).filter(e -> e.getSalary() > 1500000).toList();
        System.out.println(employeesList1);

        List<String> employeesList2 = employees.stream().filter(e -> e.getSalary() > 1500000).map(Employee4::getName).toList();
        System.out.println(employeesList2);

        Optional<Employee4> employee3 = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).filter(e -> e.getSalary() > 2500000).findFirst();
        System.out.println(employee3);
        
        String employee4 = employee3.map(Employee4::getName).orElse("No matching employee found");
        System.out.println(employee4);

        // Exercise 2 — Sorting, Aggregation and Optional Transformations
        List<Employee4> employeesList3 = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary())).toList();
        System.out.println(employeesList3);

        double averageSalary = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).mapToDouble(Employee4::getSalary).average().orElse(0.0);
        System.out.println(averageSalary);

        Optional<Employee4> higestPaidEngineer = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).max(Comparator.comparingDouble(Employee4::getSalary));
        System.out.println(higestPaidEngineer);

        String higestPaidEngineerName = higestPaidEngineer.map(Employee4::getName).orElse("No Employee Found !!");
        System.out.println(higestPaidEngineerName);

        // Exercise 3 — Grouping, Collectors & flatMap()
        Map<String,List<Employee4>>  employeesByDepartment = employees.stream().collect(Collectors.groupingBy(Employee4::getDepartment));
        System.out.println(employeesByDepartment);

        Map<String,Double> avergaeSalaryPerDepartment = employees.stream().collect(Collectors.groupingBy(Employee4::getDepartment,Collectors.averagingDouble(Employee4::getSalary)));
        System.out.println(avergaeSalaryPerDepartment);

        Map<Integer,String> employeeIdNameMap = employees.stream().collect(Collectors.toMap(Employee4::getId, Employee4::getName,(existing, replacement) -> existing + "," +  replacement));
        System.out.println(employeeIdNameMap);

        List<List<String>> teams = List.of(List.of("Aman", "Priya"),List.of("Rahul", "Neha"),List.of("Vikram"));
        List<String> employeesList4 = teams.stream().flatMap(List::stream).toList();
        System.out.println(employeesList4);
        
    }
}

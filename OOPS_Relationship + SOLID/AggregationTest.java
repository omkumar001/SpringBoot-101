import java.util.ArrayList;
import java.util.List;

class Professor {
    private final String name;
    Professor(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }
}

class Department {
    private final String department;
    private final List<Professor> professors;
    Department(String department, List<Professor> professors){
        this.department = department;
        this.professors = new ArrayList<>(professors);
    }

    public void displayDetails(){
        System.out.println("Department : "+department);
        for(Professor p : professors){
            System.out.println(p.getName());
        }
    }
}

public class AggregationTest {
    public static void main(String[] args) {
        Professor professor1 = new Professor("Ravi");
        Professor professor2 = new Professor("Ramesh");
        Professor professor3 = new Professor("Reena");

        Department department = new Department("CSE", List.of(professor1,professor2,professor3));
        department.displayDetails();
    }
}

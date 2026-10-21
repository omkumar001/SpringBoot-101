import java.util.HashSet;
import java.util.Objects;

class Employees {
    private int employeeId;
    private String employeeName;
    private String department;

    Employees(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        return this.employeeId == ((Employees) obj).employeeId;
    }

    @Override 
    public int hashCode() {
        return Objects.hash(this.employeeId);
    }

    @Override
    public String toString() {
        return "Employee{employeeId=" + employeeId + ", employeeName=" + employeeName + ", department=" + department + "}";
    }
       
}

public class EqualsHashCodeToStringTest {
    public static void main(String[] args) {
        Employees e1 = new Employees(101, "Aarav", "Engineering");
        Employees e2 = new Employees(101, "Aarav", "Engineering");
        Employees e3 = new Employees(102, "Mira", "Engineering");
        Employees e4 = new Employees(101, "Aarav", "Finance");

        System.out.println("e1 == e2: " + (e1 == e2));
        System.out.println("e1.equals(e2): " + e1.equals(e2));
        System.out.println("e1.equals(e3): " + e1.equals(e3)); 
        System.out.println("e1.equals(e4): " + e1.equals(e4)); 

        System.out.println("e1.hashCode(): " + e1.hashCode());
        System.out.println("e2.hashCode(): " + e2.hashCode());
        System.out.println("e3.hashCode(): " + e3.hashCode());
        System.out.println("e4.hashCode(): " + e4.hashCode());

        System.out.println("e1 : " + e1);
        System.out.println("e2 : " + e2);

        HashSet<Employees> employeeSet = new HashSet<>();
        employeeSet.add(e1);
        employeeSet.add(e2);
        employeeSet.add(e3);
        employeeSet.add(e4);
        System.out.println("Size of employeeSet: " + employeeSet.size());
        
    }
}

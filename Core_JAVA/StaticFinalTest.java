import java.util.List;
import java.util.ArrayList;

class Employee{
    String employeeName;
    static int employeeCount;

    Employee (String employeeName){
        this.employeeName = employeeName;
        employeeCount++;
    }

    public void displayEmployeeName(){
        System.out.println("Employee Name : " + employeeName);
    }

    static void displayEmployeeCount(){
        System.out.println("Total Employees : " + employeeCount);
    } 
}

class StaticInitializersTest {
        static int value;
        static String message;
        static {
            message = "Hello, World!";
            value = 10;
            System.out.println("Static initializer executed. Value set to : " + value);
            System.out.println("Static initializer executed. Message set to : " + message);
        }
        static {
            message = "Hello, Universe!";
            value = 42;
            System.out.println("Static initializer executed. Message updated to : " + message);
            System.out.println("Static initializer executed. Value set to : " + value);
        }

        void displayStaticValues() {
            System.out.println("Static Value : " + value);
            System.out.println("Static Message : " + message);
        }
}

final class FinalClassTest {
    final int finalValue;

    FinalClassTest(int value) {
        this.finalValue = value;
    }

    public void displayFinalValue() {
        // this.finalValue = 23; // This will cause a compilation error because finalValue is declared as final and cannot be reassigned. 
        System.out.println("Final Value: " + finalValue);
    }
}

// class FinalChildClass extends FinalClassTest { }// This will cause a compilation error because FinalClassTest is declared as final and cannot be subclassed.}

class FinalMethodAndFieldTest {
    final int finalField;
    FinalMethodAndFieldTest(int value) {
        this.finalField = value;
    }

    final void displayFinalField() {
        System.out.println("Final Field: " + finalField);
    }
    
    final void displayFinalField(String message) {
        System.out.println("Final Field: " + finalField + ", Message: " + message);
    }
}

class FinalChildMethodAndFieldTest extends FinalMethodAndFieldTest {
    FinalChildMethodAndFieldTest(int value) {
        super(value);
    }

    // This will cause a compilation error because displayFinalField() is declared as final and cannot be overridden.
    // @Override
    // void displayFinalField() {
    //     System.out.println("Overridden Final Field: " + finalField);
    // }
}

class StaticMethodTest {
    static void staticMethod() {
        System.out.println("This is a static method in the parent class.");
    }
    static void staticMethod(String message) {
        System.out.println("This is an instance method in the parent class with message: " + message);
    }
}

class StaticMethodTestChild extends StaticMethodTest {
    // This is allowed, but it does not override the static method; it hides it.
    static void staticMethod() {
        System.out.println("This is a static method in the child class.");
    }
}

public class StaticFinalTest {
    public static void main(String[] args) {
        // Part 1 — Static vs. instance state
        Employee emp1 = new Employee("John Doe");
        emp1.displayEmployeeName();
        Employee.displayEmployeeCount();
        Employee emp2 = new Employee("Jane Smith");
        emp2.displayEmployeeName();
        Employee.displayEmployeeCount();
        Employee emp3 = new Employee("Alice Johnson");
        emp3.displayEmployeeName();
        Employee.displayEmployeeCount();
        // Part 2 — Static initialization
        StaticInitializersTest staticTestObj = new StaticInitializersTest();
        staticTestObj.displayStaticValues();
        // Part 3 — final
        System.out.println("Demonstrating final keyword usage:");
        FinalClassTest finalClassObj = new FinalClassTest(100);
        finalClassObj.displayFinalValue();
        System.out.println("Attempting to modify final field (will cause compilation error if uncommented):");
        FinalMethodAndFieldTest finalMethodFieldObj = new FinalChildMethodAndFieldTest(200);
        finalMethodFieldObj.displayFinalField();
        finalMethodFieldObj.displayFinalField("Hello from final method!");
        final List<String> finalList = new ArrayList<>();
        finalList.add("Item 1");
        finalList.forEach(item -> System.out.println("Final List Item : " + item));
        // finalList = new ArrayList<>(); // This will cause a compilation error because finalList is declared as final and cannot be reassigned.
        final String value = "Hello, Final!";
        System.out.println("Final String Value : " + value);
        // value = "New Value"; // This will cause a compilation error because value is declared as final and cannot be reassigned.
        // Part 4 — Interview edge cases
        System.out.println("Demonstrating edge cases with final and static:");
        StaticMethodTest.staticMethod();
        StaticMethodTestChild.staticMethod();
        // StaticMethodTest childObj = new StaticMethodTestChild();
        // childObj.staticMethod();
        // childObj.staticMethod("Hello from instance method!");
    }
}

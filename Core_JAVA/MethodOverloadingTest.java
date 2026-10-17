class ApplicationInfo {
    public void display(){
        System.out.println("Application Info");
    }
    public void display(String company){
        System.out.println("Company : " + company);
    }
    public void display(String company, String role){
        System.out.println("Company : " + company);
        System.out.println("Role : " + role);
    }
    public void display(int applicationCount){
        System.out.println("Application Count : " + applicationCount);
    }
    void notifyUser(String message){
        System.out.println("Notification : " + message);
    }
    void notifyUser(Integer code){
        System.out.println("Notification Code : " + code);
    }
}

class InspectTest {
    void inspect(Object value){
        System.out.println("Object");
    }
    void inspect(String value){
       System.out.println("String");
    }
    void inspect(Integer value){
        System.out.println("Integer");
    }
    void inspect(long value){
        System.out.println("long");
    }
}

class OverloadAndOverrideTest {
    void process(Object value){
        System.out.println("Object");
    }
    void display(){
        System.out.println("Display from OverloadAndOverrideTest");
    }
}

class OverloadAndOverrideChildTest extends OverloadAndOverrideTest {
    void process(String value){
        System.out.println("String");

    }
    @Override
    void display(){
        System.out.println("Display from OverloadAndOverrideChildTest");
    }
}

public class MethodOverloadingTest {
    public static void main(String[] args) {
        // Part 1 — Basic overloads
        ApplicationInfo appInfo = new ApplicationInfo();
        appInfo.display();
        appInfo.display("Google");
        appInfo.display("Google", "SDE-2");
        appInfo.display(5);
        // Part 2 — Compile-time selection
        String str = "Hello World !!";
        Object obj =  str;// assigned a String object
        Integer num = 10;
        int count = 100;
        InspectTest inspectTest = new InspectTest();
        System.out.println("Inspecting values:");
        inspectTest.inspect(str); // String
        inspectTest.inspect(obj); // Object
        inspectTest.inspect(num); // Integer
        inspectTest.inspect(count); // long
        inspectTest.inspect((String)null); // String
        // Part 3 — Ambiguity
        appInfo.notifyUser("Hello User !!");
        appInfo.notifyUser(100);
        appInfo.notifyUser((Integer)null); // Ambiguous call, will cause compile-time error
        appInfo.notifyUser((String)null); // Ambiguous call, will cause compile-time error
        // Part 4 — Overloading vs. overriding
        OverloadAndOverrideChildTest childTest = new OverloadAndOverrideChildTest();
        OverloadAndOverrideTest parentTest = childTest; // Upcasting
        System.out.println("Calling process() method:");
        parentTest.process("Hello World !!"); // Calls process(Object) from parent class
        parentTest.display(); // Calls overridden display() from child class
    }
}

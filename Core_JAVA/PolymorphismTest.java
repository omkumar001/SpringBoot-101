import java.util.List;
import java.util.ArrayList;

class Application1 {
    public void displayDetails(){
        System.out.println("Generic Application");
    }
} 

class SWEApplication2 extends Application1 {
    @Override
    public void displayDetails() {
        System.out.println("Software Engineer Application");
    }
}

class DataScienceApplication extends Application1 {
    @Override
    public void displayDetails() {
        System.out.println("Data Science Application");
    }
}

public class PolymorphismTest {
    public static void main(String[] args) {
        Application1 app1 = new SWEApplication2();
        Application1 app2 = new DataScienceApplication();
        Application1 app3 = new Application1();
        app1.displayDetails();
        app2.displayDetails();
        app3.displayDetails();

        // One improvement: declare against the interface. We currently have:
        // Because ArrayList is the implementation, while List is the abstraction. List <- ArrayList
        // This is actually a small preview of something we're going to use heavily later:
        // Program to an interface, not an implementation.
        // It will become extremely important when we reach interfaces, SOLID, design patterns, and Spring dependency injection.
        //  ArrayList<Application1> application1 = new ArrayList<>();
        List<Application1> application1 = new ArrayList<>();
        application1.add(app1);
        application1.add(app2);
        application1.add(app3);

        System.out.println("\nUsing ArrayList to store applications and display details : ");
        for(Application1 app : application1){
            app.displayDetails();
        }
    
    }
    
}

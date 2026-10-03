// Class
class SDE3Application {
    // Instance variables
    String company; 
    String role;
    String status;

    // Instance method
    void apply() {
            System.out.println("Application submitted");
    }
}

public class Application {
    public static void main(String[] args){
        SDE3Application application1 = new SDE3Application(); // new JobApplication() creates the object && application1 is a reference variable that refers to that object.
        System.out.println("Application1" + "\nCompany: " + application1.company + "\nRole: " + application1.role+ "\nStatus: " + application1.status);
        application1.apply();
        application1.company = "Google";
        application1.role = "SDE-2";
        application1.status = "DRAFT";
        System.out.println();
        SDE3Application application2 = new SDE3Application();
        System.out.println("Application1" + "\nCompany: " + application1.company + "\nRole: " + application1.role+ "\nStatus: " + application1.status);
        application1.apply();
        System.out.println();
        System.out.println("Application2" + "\nCompany: " + application2.company + "\nRole: " + application2.role+ "\nStatus: " + application2.status);
        application2.apply();
        // Two references can point to the same object
        System.out.println("\nAssigning Application 3 to the Application 1 :");
        SDE3Application application3 = application1;
        application3.company = "Microsoft";
        System.out.println("Application 1 (Company) : " + application1.company);

        //Follow ups for the understanding of the reference variable and object relationship
        application3.company = "Tesla";
        application3 = application2;
        application3.company = "Netflix";

        System.out.println("Application1 Company : "+application1.company);
        System.out.println("Application2 Company : "+application2.company);
        System.out.println("Application3 Company : "+application3.company);
    }
}
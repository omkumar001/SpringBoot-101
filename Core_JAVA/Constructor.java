class SDE2Application{
    // Instance variables
    String company; 
    String role;
    String status;

    SDE2Application() {
        this("Unknown","Unassigned");
    }

    SDE2Application(String company, String role) {
        this.company = company;
        this.role = role;
        this.status = "DRAFT";
    }

    SDE2Application(String company, String role, String status) {
        this.company = company;
        this.role = role;
        this.status = status;
    }
}

public class Constructor {
    public static void main(String[] args) {
        SDE2Application application1 = new SDE2Application();
        System.out.println("Application1" + "\nCompany: " + application1.company + "\nRole: " + application1.role+ "\nStatus: " + application1.status);
        SDE2Application application2 = new SDE2Application("Google", "SDE-2");
        System.out.println("Application2" + "\nCompany: " + application2.company + "\nRole: " + application2.role+ "\nStatus: " + application2.status);
        SDE2Application application3 = new SDE2Application("Microsoft", "SDE-2", "SUBMITTED");
        System.out.println("Application3" + "\nCompany: " + application3.company + "\nRole: " + application3.role+ "\nStatus: " + application3.status);
    }
}

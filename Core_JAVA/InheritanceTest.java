enum ApplicationsStatus {
    DRAFT,
    SUBMITTED,
    INTERVIEW,
    HIRED,
    REJECTED
};

class ParentApplication {
    private String company;
    private String role;
    private ApplicationsStatus status;

    ParentApplication(String company, String role){
        this.company = company;
        this.role = role;
        this.status = ApplicationsStatus.DRAFT;
    }

    public String getCompany(){
        return this.company;
    }
    public String getRole(){
        return this.role;
    }
    public void changeStatus(ApplicationsStatus newStatus){
        if(newStatus != null)
         this.status = newStatus;
    }
    public void displayDetails(){
        System.out.println("Company : " + this.company);
        System.out.println("Role : " + this.role);
        System.out.println("Status : " + this.status);
    }
}

class SWEApplication extends ParentApplication {
    private String programmingLanguage;
    SWEApplication(String company, String role, String programmingLanguage) {
        // ParentApplication declares a parameterized constructor, so Java does not automatically provide a no-argument constructor.
        // Every subclass constructor must invoke a superclass constructor.
        // If we don't explicitly write super(company, role).
        // Java attempts to insert super(), which doesn't exist in ParentApplication, resulting in a compile-time error.
        super(company, role); // Constructors are not inherited. ***
        this.programmingLanguage = programmingLanguage;
    }
    @Override 
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Programming Language : " + this.programmingLanguage);
    }
}

public class InheritanceTest {
    public static void main(String[] args) {
        SWEApplication application1 = new SWEApplication("Google", "SDE-2", "Java");
        application1.changeStatus(ApplicationsStatus.INTERVIEW);
        application1.displayDetails();
    }
}

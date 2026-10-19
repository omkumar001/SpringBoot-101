class JobApplication5 {
    private String company;
    String role;
    protected String status;
    public String applicationId;

    JobApplication5(String company, String role, String status, String applicationId) {
        this.company = company;
        this.role = role;
        this.status = status;
        this.applicationId = applicationId;
    }

    public void updateCompany(String company) {
        this.company = company;
    }

    public void displayApplicationDetails() {
        System.out.println("Company: " + company);
        System.out.println("Role: " + role);
        System.out.println("Status: " + status);
        System.out.println("Application ID: " + applicationId);
    } 
}

class SeniorJobApplication extends JobApplication5 {
    SeniorJobApplication(String company, String role, String status, String applicationId) {
        super(company, role, status, applicationId);
    }
    public void updateAppplication(){
        // Accessing protected field from superclass
        this.status = "Reviewed";
        this.applicationId = "APP99999"; // Accessing public field from superclass
        this.role = "Lead Software Engineer"; // Accessing package-private field from superclass
        this.updateCompany("Google"); // Accessing private field via public getter method
        // this.company = "NewTechCorp"; // Accessing private field from superclass (will cause a compile-time error)
    }
}

public class AccessModifierTest {
    public static void main(String[] args) {
        // Part 1: Same-class and same-package access
        JobApplication5 application = new JobApplication5("TechCorp", "Software Engineer", "Draft", "APP12345");
        application.displayApplicationDetails(); // Accessing public method
        application.role = "Senior Software Engineer"; // Accessing package-private field
        System.out.println("Role: " + application.role); // Accessing package-private field
        application.status = "In-Progress"; // Accessing protected field
        System.out.println("Status: " + application.status); // Accessing protected field
        application.applicationId = "APP67890"; // Accessing public field
        System.out.println("Application ID: " + application.applicationId); // Accessing public field
        // application.company = "Google"; // Accessing private field (will cause a compile-time error)
        // System.out.println("Company: " + application.company); // Accessing private field (will cause a compile-time error)

        // Part 2: Inheritance :
        System.out.println("\n--- Inheritance Test ---");
        SeniorJobApplication seniorApplication = new SeniorJobApplication("TechCorp", "Software Engineer", "Draft", "APP12345");
        seniorApplication.updateAppplication();
        seniorApplication.displayApplicationDetails(); // Accessing public method
    }
}

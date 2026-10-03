enum ApplicationStatus {
    DRAFT("Application is in draft state."),
    SUBMITTED("Application has been submitted."),
    INTERVIEW("Application is in the interview process."),
    HIRED("Application has been hired."),
    REJECTED("Application has been rejected.");

    private final String description;
    ApplicationStatus(String description){
        this.description = description;
    }
    public String getDescription() {
        return this.description;
    }
};

class SDEApplication {
    // Instance variables
    private String company;
    private String role;
    private ApplicationStatus status;

    SDEApplication(String company, String role){
        this.company = company;
        this.role = role;
        this.status = ApplicationStatus.DRAFT;
    }
    public String getCompany() {
        return this.company;
    }
    public String getRole() {
        return this.role;
    }
    public ApplicationStatus getStatus() {
        return this.status;
    }
    public void changeStatus(ApplicationStatus newStatus) {
        // NullPointerException can occur if newStatus is null, so we check for null before changing the status
        if(newStatus != null){
            this.status = newStatus;
        }
    }
}

public class EncapsulationTest {
    public static void main(String[] args) {
        SDEApplication application1 = new SDEApplication("Google", "SDE-2");
        System.out.println("Status : "+application1.getStatus());
        application1.changeStatus(ApplicationStatus.INTERVIEW);
        System.out.println("Status : "+application1.getStatus());
        application1.changeStatus(null);
        System.out.println("Status : "+application1.getStatus());

        // Demonstrating the use of enum values() and valueOf() methods
        System.out.println("All possible application statuses are : ");
        for(ApplicationStatus status : ApplicationStatus.values()){
            System.out.println("Status : "+status);
        }

        // Utilizing valueOf() method to get the enum constant from a string
        System.out.println(ApplicationStatus.valueOf("INTERVIEW"));

        // Demonstrating the use of valueOf() method with an invalid string, which will throw an IllegalArgumentException
        // System.out.println(ApplicationStatus.valueOf("INVALID"));
        
        // Switch statement with enum
        ApplicationStatus status = ApplicationStatus.HIRED;
        System.out.println("Status Description : "+status.getDescription());
        switch(status){
            case DRAFT : 
                System.out.println("Application is in draft state.");
                break;
            case SUBMITTED :
                System.out.println("Application has been submitted.");
                break;
            case INTERVIEW :
                System.out.println("Application is in interview state.");
                break;
            case HIRED :
                System.out.println("Application has been hired.");
                break;
            case REJECTED :
                System.out.println("Application has been rejected.");
                break;
        }
    }
}
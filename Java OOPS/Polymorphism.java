/**
JobApplication application
│
│ reference
▼
┌──────────────────────┐
│ FullTimeApplication  │
│                      │
│ inherited apply()    │
│ fullTimeOnlyMethod() │
└──────────────────────┘

                    REFERENCE
                       │
                       ▼
              JobApplication
                       │
                       │ points to
                       ▼
                ACTUAL OBJECT
                       │
                       ▼
             FullTimeApplication


** Reference type determines what the compiler lets me call; actual object type determines which overridden implementation runs.

The compiler looks at the reference type when determining what methods you can directly call.
Actual object type controls which overridden implementation actually runs.

Question 1

Does the compiler allow me to call this method?

Question 2

If the method is overridden, which implementation actually executes?
**/
// ---------------------------------------------------------------------------

class JobApplication{
    String company;
    String role;

    void apply(){
        System.out.println("Submitting generic job application");
    }
}

class FullTimeApplication extends JobApplication{
    int expectedSalary;
    @Override
    void apply(){
        super.apply();
        System.out.println("Processing full-time application");
    }
    void calculateAnnualBonus(){
        System.out.println("Calculating full-time bonus");
    }
}

 class InternshipApplication extends JobApplication{
    @Override
    void apply(){
        super.apply();
        System.out.println("Processing internship application");
    }
    void calculateStipend(){
        System.out.println("Calculating internship stipend");
    }
 }

public class Polymorphism {
    public static void main(String[] args){
        JobApplication application;
        application = new FullTimeApplication();
        application.company = "Google";
        application.role = "SDE-2";
        System.out.println("Application1" + "\nCompany: " + application.company + "\nRole: " + application.role);
        application.apply();
        // Now it references to the actual object type ..
        application = new InternshipApplication();
        application.company = "Meta";
        application.role = "Intern";
        System.out.println("Application2" + "\nCompany: " + application.company + "\nRole: " + application.role);
        application.apply();
        // application.calculateStipend(); // This will cause a compile-time error because the reference type is JobApplication, which does not have the method calculateStipend().
       // application.calculateAnnualBonus(); // This will cause a compile-time error because the reference type is JobApplication, which does not have the method calculateAnnualBonus().
    }
}

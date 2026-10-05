class JobApplication1{
    String company;
    String role;
    String status;
}

class FullTimeApplication extends JobApplication1{
    int expectedSalary;
}

public class Inheritance {
    public static void main(String[] args){
        FullTimeApplication application1 = new FullTimeApplication();
        application1.company = "Google";
        application1.role = "SDE-2";
        application1.status = "APPLIED";
        application1.expectedSalary = 40;
        System.out.println("Application1" + "\nCompany: " + application1.company + "\nRole: " + application1.role+ "\nStatus: " + application1.status + "\nExpected Salary: " + application1.expectedSalary);
    }
}

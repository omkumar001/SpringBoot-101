class JobApplication2 {
    String company;
    String role;
    String status;
}

public class Main {
    public static void main(String[] args){
        JobApplication2 application1 = new JobApplication2();
        application1.company = "Google";
        application1.role = "SDE-2";
        application1.status = "INTERVIEW";
        JobApplication2 application2 = new JobApplication2();
        application2.company = "Amazon";
        application2.role = "SDE-2";
        application2.status = "APPLIED";
        System.out.println("Application1" + "\nCompany: " + application1.company + "\nRole: " + application1.role + "\nStatus: " + application1.status+ "\n");
        System.out.println("Application2" + "\nCompany: " + application2.company + "\nRole: " + application2.role + "\nStatus: " + application2.status);
    }
}

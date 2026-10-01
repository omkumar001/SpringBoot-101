class JobApplication{
    String company;
    String role;
    private String status = "APPLIED";
    private String[] validStatuses = {"APPLIED", "INTERVIEW", "HIRED", "REJECTED"};

    public void changeStatus(String newStatus){
        for(String validStatus : validStatuses){
            if(validStatus.equals(newStatus)){
                this.status = newStatus;
                break;
            }
        }
    }

    public String getStatus(){
        return this.status;
    }
}

public class Encapsulation {
    public static void main(String[] args){
        JobApplication application1 = new JobApplication();
        application1.company = "Google";
        application1.role = "SDE-2";
        JobApplication application2 = new JobApplication();
        application2.company = "Amazon";
        application2.role = "SDE-2";
        System.out.println("Application1" + "\nCompany: " + application1.company + "\nRole: " + application1.role+ "\nStatus: " + application1.getStatus());
        application1.changeStatus("INTERVIEW");
        System.out.println("Status: " + application1.getStatus());
        System.out.println("Application2" + "\nCompany: " + application2.company + "\nRole: " + application2.role+ "\nStatus: " + application2.getStatus());
        application2.changeStatus("PEOPLE");
        System.out.println("Status: " + application2.getStatus());
    }
}

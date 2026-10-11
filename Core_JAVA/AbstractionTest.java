
interface NotificationSender {
    void sendNotification(String message);
}

abstract class Application4 {
    private String company;
    private String role;

    Application4(String company, String role){
        this.company = company;
        this.role = role;
    }

    public void displayCommonDetails(){
        System.out.println("Company : " + this.company);
        System.out.println("Role : " + this.role);
    }
    abstract void displayDetails();
}

class SWEApplication4 extends Application4 {
    private String programmingLanguage;
    SWEApplication4(String company, String role, String programmingLanguage) {
        super(company, role);
        this.programmingLanguage = programmingLanguage;
    }
    @Override 
    public void displayDetails(){
        System.out.println("Programming Language : " + this.programmingLanguage);
    }

}

class DataScienceApplication1 extends Application4 {
    private String machineLearningDomain;
    DataScienceApplication1(String company, String role, String domain) {
        super(company, role);
        this.machineLearningDomain = domain;
    }
    @Override 
    public void displayDetails(){
        System.out.println("Machine Learning Domain : " + this.machineLearningDomain);
    }
}

class EmailNotification implements NotificationSender {
    public void sendNotification(String message) {
        System.out.println("Email : "+ message);
    }
}

class SmsNotification implements NotificationSender {
    public void sendNotification(String message) {
        System.out.println("SMS : "+message);
    }
}

public class AbstractionTest {
    public static void main(String[] args){
        Application4 app1 = new SWEApplication4("Google", "SDE-2", "Java");
        Application4 app2 = new DataScienceApplication1("Amazon", "Data Scientist", "NLP");
        app1.displayDetails();
        app2.displayDetails();
        app1.displayCommonDetails();
        app2.displayCommonDetails();
        NotificationSender sender1 = new EmailNotification();
        NotificationSender sender2 = new SmsNotification();
        sender1.sendNotification("Application submitted");
        sender2.sendNotification("Interview scheduled");
    }
}

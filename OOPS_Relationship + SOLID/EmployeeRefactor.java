class Employee101 {
    private final String username;
    private final double basicSalary;

    Employee101(String username, double salary) {
        this.username = username;
        this.basicSalary = salary;
    }

    public String getUsername() {
        return username;
    }

    public double getBasicSalary() {
        return basicSalary;
    } 
}

class EmployeeValidator {
    public void validateEmployee(Employee101 employee) {
        System.out.println("Validating employee...");
        String username = employee.getUsername();
        if(username == null || username.isBlank()){
            throw new IllegalArgumentException("Invalid employee username");
        } else {
            System.out.println("Employee username is valid");
        }
    }
}

class SalaryCalculator {
    public double calculateSalary(Employee101 employee) {
        return employee.getBasicSalary() + 10000;
    }
} 

class EmployeeRepository {
    public void saveEmployee(Employee101 employee) {
        System.out.println("Saving employee to database : " + employee.getUsername());
    }
}

class PayslipGenerator {
    public void generatePayslip(Employee101 employee, double totalSalary) {
        System.out.println("Generating payslip for employee : " + employee.getUsername() + " with Total salary : " + totalSalary);
    }
}

class EmployeeEmailSender {
    public void sendWelcomeEmail(Employee101 employee) {
        System.out.println("Sending welcome email to employee : "+ employee.getUsername());
    }

    public void sendEmail(Employee101 employee) {
        System.out.println("Sending email to employee : " + employee.getUsername());
    }
}

class EmployeeService {

    private final EmployeeValidator employeeValidater;
    private final SalaryCalculator employeeSalaryCalculator;
    private final EmployeeRepository employeeRepository;
    private final PayslipGenerator employeePaySlipGenerator;
    private final EmployeeEmailSender employeeEmailSender;

    EmployeeService(EmployeeValidator employeeValidater, SalaryCalculator employeeSalaryCalculator,
                    EmployeeRepository employeeRepository, PayslipGenerator employeePaySlipGenerator,
                    EmployeeEmailSender employeeEmailSender) {
        this.employeeValidater = employeeValidater;
        this.employeeSalaryCalculator = employeeSalaryCalculator;
        this.employeeRepository = employeeRepository;
        this.employeePaySlipGenerator = employeePaySlipGenerator;
        this.employeeEmailSender = employeeEmailSender;
    }

    public void createEmployee(Employee101 employee, String password) {
        employeeValidater.validateEmployee(employee);
        employeeRepository.saveEmployee(employee);
        employeeEmailSender.sendWelcomeEmail(employee);
    }
    
    public void generatePayslip(Employee101 employee) {
        double totalSalary = employeeSalaryCalculator.calculateSalary(employee);
        employeePaySlipGenerator.generatePayslip(employee, totalSalary);
    }

    public void sendEmail(Employee101 employee) {
        employeeEmailSender.sendEmail(employee);
    }
}

public class EmployeeRefactor {
    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeService(
                new EmployeeValidator(),
                new SalaryCalculator(),
                new EmployeeRepository(),
                new PayslipGenerator(),
                new EmployeeEmailSender()
        );
        Employee101 employee = new Employee101("John Doe", 50000.00);
        employeeService.createEmployee(employee, "password123");
        employeeService.generatePayslip(employee);
        employeeService.sendEmail(employee);
    }
}

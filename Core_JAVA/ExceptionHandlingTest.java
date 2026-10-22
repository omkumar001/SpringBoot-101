import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class MyException {
    public void division(int a, int b){
        try {
            if(a < 0){
                throw new IllegalArgumentException("Error : a should be non-negative.");
            }
            int result = a/b;
            System.out.println("Result: " + result);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        finally {
            System.out.println("Execution completed.");
        }
    }

    public void readFile() throws IOException {
       try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
            String line = reader.readLine();
            System.out.println("First line of the file: " + line);
        }
    }

    public void displayStringLength(String str) {
        if(str == null){
            throw new NullPointerException("Error : String cannot be null.");
        }
        System.out.println("Length of the string: " + str.length());
    }
}

// Our custom exceptions extend Exception, making them checked exceptions. This is valid and useful for learning.
// In real applications, domain exceptions such as insufficient balance are often implemented as unchecked exceptions extending RuntimeException,
// depending on the API's exception-handling contract.

class InvalidWithdrawalException extends Exception {
        public InvalidWithdrawalException(String message){
            super(message);
        }
} 

class InvalidDepositException extends Exception {
    public InvalidDepositException(String message){
        super(message);
    }
} 

class BankAccount {
    private double balance;

    public BankAccount(double balance) throws InvalidDepositException{
        if(balance < 0){
            throw new InvalidDepositException("Error : Account can't be opened with a negative balance");
        }
        this.balance = balance;
        System.out.println("Account successfully opened !!");
    }

    public void withdraw(double amount) throws InvalidWithdrawalException {
        if(amount <= 0){
        throw new InvalidWithdrawalException("Error : Withdrawl amount should be greater than 0");
        }
        if(amount > balance){
            throw new InvalidWithdrawalException("Error: Insufficient balance.");
        }
        balance = balance - amount;
        System.out.println("Success : Widthdrawl Completed");
    }

    public void deposit(double amount) throws InvalidDepositException{
        if(amount <= 0){
            throw new InvalidDepositException("Error : Deposit amount should be greater than 0");
        }
        balance = balance + amount;
        System.out.println("Success : Deposit Completed");
    }

    public void displayBalance(){
        System.out.println("Remaining Balance : "+balance);
    }

}

public class ExceptionHandlingTest {
    public static void main(String[] args) {
        MyException obj = new MyException();
        obj.division(-10, 0);
        obj.division(10, 0);
        try{
            obj.readFile();
        } catch (IOException e) {
            System.out.println("Error: Unable to read the file.");
        }
        try{
            obj.displayStringLength(null);
        }
        catch(NullPointerException e){
            System.out.println(e.getMessage());
        }

        try{
            BankAccount account = new BankAccount(1000);
            account.withdraw(999);
            account.displayBalance();
            account.deposit(1);
            account.displayBalance();
            account.withdraw(999);
            account.displayBalance();
        }
        catch(InvalidDepositException e){
            System.out.println(e.getMessage());
        }
        catch(InvalidWithdrawalException e){
                System.out.println(e.getMessage());
        }

    }
}

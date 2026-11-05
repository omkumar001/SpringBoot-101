
// MySQLDatabase
// MongoDBDatabase

interface UserRepository {
    public void saveData(String data);
}

class MySQLDatabase implements UserRepository {
    @Override 
    public void saveData(String data) {
        System.out.println("Saving data to MySQL: " + data);
    }
}

class MongoDBDatabase implements UserRepository {
    @Override 
    public void saveData(String data) {
        System.out.println("Saving data to MongoDB: " + data);
    }
}

class UserService {
    private final UserRepository database;

    UserService(UserRepository database){
        this.database = database;
    }

    public void registerUser(String user) {
        database.saveData(user);
    }
}

class EmailService1 {
    public void sendEmail() {
        System.out.println("Sending email...");
    }
}

class PasswordService {
    public void hashPassword() {
        System.out.println("Hashing password...");
    }
}


class TokenService {
    public void generateToken() {
        System.out.println("Generating JWT token...");
    }
}

class UserService1 {
    private final PasswordService passwordService;
    private final TokenService tokenService;
    private final EmailService1 emailService;
    private final UserRepository userRepository;

    UserService1(PasswordService passwordService, TokenService tokenService, EmailService1 emailService, UserRepository userRepository){
        this.passwordService = passwordService;
        this.tokenService = tokenService;
        this.emailService = emailService;
        this.userRepository = userRepository;
    }

    public void registerUser(String data) {
        passwordService.hashPassword();
        tokenService.generateToken();
        userRepository.saveData(data);
        emailService.sendEmail();
        System.out.println("Registering user...");
    }

}

public class CohesionAndCouplingExercise {
    public static void main(String[] args) {
        UserService userService = new UserService(new MySQLDatabase());
        userService.registerUser("Name : John Doe");

        System.out.println("Starting the User Service : ");
        UserService1 userService1 = new UserService1(new PasswordService(), new TokenService(), new EmailService1(), new MongoDBDatabase());
        userService1.registerUser("Name : John Rohn");
    }
}

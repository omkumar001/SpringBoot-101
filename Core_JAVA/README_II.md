# To be continued ...
------------------------------------------------------------------------------------------------------
# Topic 08 — Interfaces Deep Dive
------------------------------------------------------------------------------------------------------
##  8.1 Scope of Topic :
    - Goal is to understand what interfaces can actually do in modern Java, why Java designed them this way, and how they support loose coupling, polymorphism, and Spring dependency injection.

##  8.2 Interface : the core mental model
    - An interface defines a contract/capability.
    - Example : 
                interface PaymentService {
                    void processPayment();
                }

    - It says : Any class implementing PaymentService must provide processPayment().
    - Implementation : 
                        class StripePaymentService implements PaymentService {
                            @Override
                            public void processPayment() {
                                System.out.println("Processing Stripe payment");
                            }
                        }
    
    -  The important separation is :
                                      PaymentService
                                            │
                                            │ contract
                                            ▼
                                    StripePaymentService
                                            │
                                            │ implementation
                                            ▼
                                    Actual payment logic

    - A consumer can depend on : PaymentService rather than : StripePaymentService. That is the foundation of loose coupling. ***

##  8.3 A class can implement multiple interfaces :
    - Java does not support multiple class inheritance : class C extends A, B { } // ❌
    - But a class can implement multiple interfaces.
    - Example :
                interface Payable {
                    void pay();
                }

                interface Refundable {
                    void refund();
                }

                class PaymentService implements Payable, Refundable {

                    @Override
                    public void pay() {
                        System.out.println("Payment processed");
                    }

                    @Override
                    public void refund() {
                        System.out.println("Refund processed");
                    }
                }

    -          Payable
                 ↑
                 │
          PaymentService
                 │
                 ↑
             Refundable
    
    - More accurately, the class has two capabilities : 
                                                        PaymentService
                                                                ├── Payable
                                                                └── Refundable
    - This is one of the major advantages of interfaces.

##  8.4 Class can extend one class AND implement multiple interfaces : 
    - This is extremely common in Java. extends → one class maximum & implements → multiple interfaces.
    - Example : class PaymentService extends BasePaymentService implements Payable, Refundable {}
    - Example : class SWEApplication extends Application implements Trackable, Notifiable {}
    - This means:
                    - Application → shared class hierarchy
                    - Trackable → capability
                    - Notifiable → capability

    - This distinction becomes useful in LLD.

##  8.5 Interface inheritance :
    - Interfaces can themselves extend other interfaces.
    - Example : interface NotificationSender { void sendNotification(); } 
      interface EmailNotificationSender extends NotificationSender { void sendEmail(); }
    - Implementation : 
                        class EmailService implements EmailNotificationSender {
                            @Override
                            public void sendNotification() {
                                System.out.println("Notification sent");
                            }
                            @Override
                            public void sendEmail() {
                                System.out.println("Email sent");
                            }
                        }
    
    - Because : EmailNotificationSender extends NotificationSender, the class implementing EmailNotificationSender must satisfy both contracts.
    - Conceptually :
                        NotificationSender
                                ↑
                                │ extends
                                │
                        EmailNotificationSender
                                ↑
                                │ implements
                                │
                            EmailService

##  8.6 Multiple interface inheritance :
    - An interface can extend multiple interfaces.
    - Example : 
                        interface Payable {
                            void pay();
                        }

                        interface Refundable {
                            void refund();
                        }

                        interface TransactionService extends Payable, Refundable {
                        }

    - Implementation : 
                        class PaymentService implements TransactionService {
                            @Override
                            public void pay() {
                            }
                            @Override
                            public void refund() {
                            }
                        }

    - This is another reason interfaces are powerful : interfaces can compose contracts.

##  8.7 Interface methods are not limited to abstract methods : 
    - This is a major modern Java point.
    - Older Java was essentially a contract of abstract methods. Example : interface PaymentService { void processPayment();}
    - Modern Java interfaces can contain : abstract methods, default methods, static methods, private methods.
    
##  8.8 default methods :
    - A default method provides an implementation inside an interface.
    - Example :
                interface NotificationSender {
                    void sendNotification(String message);
                    default void logNotification() {
                        System.out.println("Notification logged");
                    }
                }

    - A class implementing the interface automatically gets the default implementation :
                                class EmailNotification implements NotificationSender {
                                    @Override
                                    public void sendNotification(String message) {
                                        System.out.println("Email: " + message);
                                    }
                                }
                                EmailNotification email = new EmailNotification();
                                email.sendNotification("Application submitted");
                                email.logNotification();

    - The class didn't implement logNotification() because the interface already supplied a default implementation.

##  8.9 Why were default methods introduced ?
    - This is an important design reason.
    - Imagine an existing interface :
                                        interface PaymentService {
                                            void processPayment();
                                        }

    - And hundreds of classes already implement it. Now we want to add : void logPayment();
    - If it is abstract : 
                            interface PaymentService {
                                void processPayment();
                                void logPayment();
                            }
    
    - Every existing implementation breaks because every class must implement logPayment().
    - A default method allows : 
                                    interface PaymentService {
                                        void processPayment();
                                        default void logPayment() {
                                            System.out.println("Payment logged");
                                        }
                                    }
    - Existing implementations continue to work. This helped Java evolve interfaces without immediately breaking existing implementations.

##  8.10 Can a class override a default method ?
    - Yes, 
            interface NotificationSender {
                default void logNotification() {
                    System.out.println("Generic notification log");
                }
            }
    
    - Implementation : 
                        class EmailNotification implements NotificationSender {
                                @Override
                                public void logNotification() {
                                    System.out.println("Email notification log");
                                }
                        }
    
    - The class-specific implementation wins. This is similar to normal method overriding.

##  8.11 Calling the interface's default implementation : 
    -  A class can explicitly invoke the interface's default implementation.
    - Example : 
                interface NotificationSender {
                    default void logNotification() {
                        System.out.println("Generic notification log");
                    }
                }

    - Implementation :
                        class EmailNotification implements NotificationSender {
                            @Override
                            public void logNotification() {
                                NotificationSender.super.logNotification();
                                System.out.println("Email-specific log");
                            }
                        }

    - Notice : NotificationSender.super.logNotification(); This is different from : super.logNotification(); because NotificationSender is an interface, not the superclass.

##  8.12 What if two interfaces have the same default method ?
    - This is an important interview scenario.
    - Example : 
                interface A {
                    default void execute() {
                        System.out.println("A");
                    }
                }
                interface B {
                    default void execute() {
                        System.out.println("B");
                    }
                }
                class C implements A, B {
                }
    
    - This creates an ambiguity. Which execute() should C inherit ? Java doesn't guess. We must resolve it :
    - Implementation :
                        class C implements A, B {
                            @Override
                            public void execute() {
                                A.super.execute();
                            }
                        }

    - Now : new C().execute(); prints : A
    - We could alternatively call : B.super.execute();
    - This is an important example of how Java handles multiple interface inheritance safely.

##  8.13 static methods in interfaces :
    - Interfaces can also have static methods.
    - Example :
                interface PaymentService {
                    static void validateAmount(double amount) {
                        if (amount <= 0) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
    
    - Call it using the interface name : PaymentService.validateAmount(100);
    - Not : PaymentService service = new StripePaymentService(); service.validateAmount(100); // ❌
    - Interface static methods belong to the interface itself. They are not inherited as instance methods by implementing classes.
    - Think :
                PaymentService.validateAmount()
                        ↑
                    interface
    
    - Not : StripePaymentService.validateAmount()

##  8.14 private methods in interfaces :
    - Modern Java also allows private methods inside interfaces.
    - Example : 
                interface PaymentService {
                    default void process() {
                        validate();
                        System.out.println("Processing");
                    }
                    private void validate() {
                        System.out.println("Validating");
                    }
                }

    - The private method is an internal helper for the interface's own default/static methods.
    - An implementing class cannot call : service.validate(); // ❌
    - Because validate() is private to the interface. Why is this useful ? -> It prevents duplication between multiple default methods.
    - Example :
                interface PaymentService {
                    default void processPayment() {
                        validate();
                        System.out.println("Processing payment");
                    }
                    default void retryPayment() {
                        validate();
                        System.out.println("Retrying payment");
                    }
                    private void validate() {
                        System.out.println("Validating payment");
                    }
                }

    - Both default methods reuse the same internal helper.

##  8.15 Interface fields :
    - Interface fields are implicitly : public, static, final
    - So : 
            interface PaymentConstants {

                int MAX_RETRIES = 3;
            }
    
    - Is effectively : public static final int MAX_RETRIES = 3;
    - Therefore : PaymentConstants.MAX_RETRIES works.
    - We cannot modify it : PaymentConstants.MAX_RETRIES = 5; // ❌ because it is final.
    - Important design note : Although interface constants are legal, don't use interfaces as a dumping ground for arbitrary application constants. Use them when the constant logically belongs to the interface's contract.

##  8.16 Functional Interfaces :
    - Now we reach an important bridge towards Lambdas and Streams.
    - A functional interface is an interface with exactly one abstract method.
    - Example : 
                @FunctionalInterface
                interface Calculator {
                    int calculate(int a, int b);
                }
    
    - Then Java allows : Calculator addition = (a, b) -> a + b;
    - And : System.out.println(addition.calculate(10, 20));
    - Output : 30
    - This is the basis of lambda expressions.

##  8.17 @FunctionalInterface :
    - We can explicitly mark it :
                                    @FunctionalInterface
                                    interface Calculator {
                                        int calculate(int a, int b);
                                    }
    - The compiler then verifies that the interface contains exactly one abstract method.
    - For example, this fails : 
                                @FunctionalInterface
                                interface Calculator {
                                    int calculate(int a, int b);
                                    int multiply(int a, int b); // ❌ because there are two abstract methods.
                                }
    
    - Important nuance. A functional interface can still have:
                                                                - default methods
                                                                - static methods
                                                                - private methods
    - It just must have one abstract method.

##  8.18 Built-in functional interfaces : 
    - Java provides common ones: Predicate<T>, Function<T, R>, Consumer<T>, Supplier<T>.
    - We'll study these properly when we reach Lambdas + Streams.
    - For now, understand the relationship : 
                                                Functional Interface
                                                        ↓
                                                Lambda Expression
                                                        ↓
                                              Streams / Functional Java

##  8.19 Interface vs Abstract Class — deeper decision : 
    - This is the part we want to be able to explain in an interview.
    - Use an abstract class when:
    - You have a genuine shared base and want to share:
                                                        - state
                                                        - constructor logic
                                                        - implementation
                                                        - protected helpers
    - Example :
                Application
                    ├── SWEApplication
                    ├── DataScienceApplication
                    └── ProductApplication
    
    - They are all Applications.
    - Use an interface when : We're describing a capability or contract.
    - Example :
                NotificationSender
                        ├── Email
                        ├── SMS
                        └── Push
    - Or :
            Payable
            Refundable
            Trackable
            Cacheable
    
    - A class can have multiple capabilities. 
    - For example : class OrderService implements Payable, Trackable, Refundable {}
    - This is often much more flexible than forcing everything into a class hierarchy.

##  8.20 The Spring Boot connection :
    - This is the most important practical reason we're learning interfaces deeply.
    - Suppose :
                interface PaymentService {
                    void processPayment();
                }
    
    - Implementation :
                        class StripePaymentService implements PaymentService {
                            @Override
                            public void processPayment() {
                                // Stripe implementation
                            }
                        }
    
    - Your controller/service doesn't need : StripePaymentService
    - It can depend on : PaymentService
    - Conceptually:
                                   PaymentService
                                        ↑
                                        │
                                    abstraction
                                        │
                            ┌───────────┴──────────┐
                            │                      │
                    StripePaymentService    RazorpayPaymentService
    
    - Then Spring can inject an implementation.
    - This is where:
                        Interface
                            ↓
                        Abstraction
                            ↓
                       Loose coupling
                            ↓
                     Dependency Inversion
                            ↓
                      Dependency Injection
                            ↓
                          Spring

    - Comes together. We don't need to implement Spring DI yet. Just understand why interfaces make that architecture possible.

##  📝 Revision Notes
    - Interface : Defines a contract/capability that implementing classes agree to provide.
    - Class relationships : class C extends A / class C implements X, Y / interface Z extends X, Y
    - Interface methods : Modern Java interfaces can contain : abstract, default, static, private methods.
    - default : Provides a default implementation that implementing classes may override. default void log() {}
    - static : Belongs to the interface. PaymentService.validate();
    - private : Internal helper for interface methods.
    - Interface fields : Implicitly : public static final
    - Multiple interfaces : class PaymentService implements Payable, Refundable {}
    - Functional interface : Exactly one abstract method.
    - Example : 
                @FunctionalInterface
                interface Calculator {
                    int calculate(int a, int b);
                }
    - Allows : Calculator c = (a, b) -> a + b;
    - Abstract class vs Interface : 
                                        a. Abstract class
                                            → shared base
                                            → state possible
                                            → constructor possible
                                            → shared implementation
                                            → one superclass

                                        b. Interface
                                            → contract/capability
                                            → multiple interfaces
                                            → supports loose coupling
                                            → no instance state/constructor
                                            → can have default/static/private methods
    
------------------------------------------------------------------------------------------------------
# Topic 09 — Method Overloading
------------------------------------------------------------------------------------------------------
##  About :
    - We’ll cover this in prerequisite order: first the method-signature rules, then how the compiler selects an overload, then overloading vs. overriding, and finally ambiguous calls and interview edge cases. After the theory and revision notes, we’ll implement examples and answer checkpoints before moving to static and final.

##  9.1 What method overloading means : 
    - Method overloading means defining multiple methods with the same name but different parameter lists, usually to offer related operations for different inputs.
    - Examples : 
                    class Calculator {
                        int add(int a, int b) {
                            return a + b;
                        }

                        int add(int a, int b, int c) {
                            return a + b + c;
                        }

                        double add(double a, double b) {
                            return a + b;
                        }
                    }

                    Calculator calculator = new Calculator();
                    calculator.add(2, 3);       // add(int, int)
                    calculator.add(2, 3, 4);    // add(int, int, int)
                    calculator.add(2.5, 3.5);   // add(double, double)

##  9.2 Prerequisite: what makes a method signature different ?
    - For overload selection, focus on the method name and its parameter types/order/count.
    - These are valid overloads :
                                    void display(int value) { }
                                    void display(String value) { }
                                    void display(int value, String label) { }
                                    void display(String label, int value) { }
    
    - They differ by parameter type, number, or order.
    - These are not valid overloads :
                                        int calculate(int value) { return value; }
                                        // Invalid: return type alone does not distinguish an overload
                                        double calculate(int value) { return value; }
    
    - Changing only parameter names also does not overload a method :
                                                                        void show(int age) { }
                                                                        void show(int score) { } // Invalid duplicate signature

    - The return type may differ between valid overloads, but it cannot be the only difference.

##  9.3 How the compiler chooses an overload :
    - The compiler considers the compile-time types of the arguments and finds the most specific applicable method. It does not wait to inspect the object's runtime type to choose between overloads.
    - A useful simplified order for understanding common examples :
            1. Exact type match
            2. Widening primitive conversion, such as int → long
            3. Boxing/unboxing, such as int → Integer
            4. Widening reference conversion, such as String → Object
    
    - This is a teaching shortcut, not the complete Java overload-resolution specification. When multiple candidates are applicable, Java uses more detailed rules to select the most specific one—or reports ambiguity.
    - Example : 
                class Printer {
                    void print(int value) {
                        System.out.println("int");
                    }

                    void print(long value) {
                        System.out.println("long");
                    }
                }
    
                Printer p = new Printer();
                p.print(5);    // int: exact match
                p.print(5L);   // long: exact match

    - 5 is an int literal, so print(int) wins. The compiler does not choose print(long) merely because an int can widen to long.
    - Compile-time types matter.
    - Example : 
                class Animal { }
                class Dog extends Animal { }

                class Handler {
                    void handle(Animal animal) {
                        System.out.println("Animal");
                    }

                    void handle(Dog dog) {
                        System.out.println("Dog");
                    }
                }

                Dog dog = new Dog();
                Animal animal = dog;

                Handler handler = new Handler();
                handler.handle(dog);     // Dog
                handler.handle(animal);  // Animal
    
    - Both variables refer to a Dog object. But the overload is selected from the argument's declared type at the call site: Dog for the first call, Animal for the second.
    - This is a key contrast with overriding, where the runtime object determines which overridden instance method executes.

##  9.4 Overloading vs. overriding :
    - We’ve already practiced overriding in inheritance and polymorphism. Here is the distinction to keep clear :

| Feature              | Overloading                                      | Overriding                                                  |
|----------------------|--------------------------------------------------|-------------------------------------------------------------|
| Meaning              | Same method name, different parameter lists      | Subclass overrides inherited method with matching signature |
| Relationship         | Occur in one class; inheritance is not required  | Requires inheritance or interface implementation            |
| Parameters           | Must differ                                      | Must match                                                  |
| Polymorphism         | Compile-time                                     | Runtime                                                     |
| Method selection     | Compiler chooses overload from argument types    | Runtime dispatch chooses overridden instance method         |
| Return type          | Cannot be the only difference                    | Must be compatible; covariant return types are allowed      |
| `static` methods     | Can be overloaded                                | Static methods are hidden, not overridden                   |
| `final` methods      | Can be overloaded under different signatures     | Cannot be overridden                                        |

    - One example combining both : 
                                    class Parent {
                                        void show(Object value) {
                                            System.out.println("Parent Object");
                                        }

                                        void describe() {
                                            System.out.println("Parent describe");
                                        }
                                    }

                                    class Child extends Parent {
                                        // Overload
                                        void show(String value) {
                                            System.out.println("Child String");
                                        }

                                        // Override
                                        @Override
                                        void describe() {
                                            System.out.println("Child describe");
                                        }
                                    }

                                    Parent reference = new Child();
                                    reference.show("hello"); // Parent.show(Object)
                                    reference.describe();    // Child.describe()

    - Why ?
            - reference has compile-time type Parent. The compiler sees Parent.show(Object) but does not see Child.show(String) as an overload available through that reference.
            - describe() is overridden. Runtime dispatch invokes Child.describe() because the actual object is a Child.
    - Interview takeaway: overload resolution is based on compile-time-visible method signatures and argument types; overriding dispatch is based on the runtime object's class

##  9.5 Ambiguous overloads and interview edge cases : 
    - Edge case A : null with related reference types.
    - Example : 
                    void send(Object value) { }
                    void send(String value) { }
                    send(null); // Chooses send(String)

    - String is more specific than Object, so Java chooses send(String).

    - But :
            void send(String value) { }
            void send(Integer value) { }
            send(null); // Compile-time error: ambiguous

    - Neither String nor Integer is more specific than the other. Both can accept null, so the compiler cannot choose.
    - We can disambiguate with a cast :
                                        send((String) null);  // Chooses send(String)
                                        send((Integer) null); // Chooses send(Integer)
    
    - Edge case B: primitive widening vs. boxing : 
    - Example : 
                void process(long value) {
                    System.out.println("long");
                }
                void process(Integer value) {
                    System.out.println("Integer");
                }
                process(10); // Chooses long

    - For this call, Java can widen the int argument to long during the strict invocation phase. Boxing it into Integer is considered in a later phase, so the widening overload wins.

    - Edge case C: fixed-arity method vs. varargs
    - Example : 
                void print(int value) {
                    System.out.println("single int");
                }
                void print(int... values) {
                    System.out.println("varargs");
                }
                print(7);       // single int
                print(7, 8);    // varargs

    - Java prefers an applicable fixed-arity overload over the variable-arity form.

    - Edge case D: char can widen to int : 
    - Example : 
                    void inspect(int value) {
                        System.out.println("int");
                    }

                    void inspect(char value) {
                        System.out.println("char");
                    }

                    inspect('A'); // char: exact match
    
    - If only inspect(int) existed, a char argument could widen to int. ***

    - Edge case E: overloads and generics can collide after type erasure :
    - Example : 
                void process(List<String> values) { }
                // Invalid: same erased parameter type, List
                void process(List<Integer> values) { }
    
    - Java generics use type erasure, so these declarations have the same erased method signature. We cannot overload them solely by changing a generic type argument.

##  9.6 Revision notes :
    - Overloading: same name, different parameter lists.
    - Parameters can differ in count, type, or order.
    - Return type alone does not create an overload.
    - Compiler selects an overload using compile-time argument types and applicable conversion rules.
    - Overloading = compile-time polymorphism.
    - Overriding = runtime polymorphism.
    - Overloads visible through a reference are constrained by its compile-time type.
    - null may select the most specific reference-type overload—or cause ambiguity.
    - Fixed-arity methods are preferred over varargs when applicable.
    - Static methods can be overloaded; static methods are hidden, not overridden.
    - @Override helps the compiler catch accidental signature mismatches.

##  9.7 Important conceptual refinements : 
    A.  What decides which overload is called ?
        Answer: “The reference type decides the overloading at compile time.”
        More precise: the compiler selects an overload using the methods visible at the call site, the compile-time types of the arguments, and Java's overload-resolution rules.
    - The reference's compile-time type constrains which methods are visible, but argument types and applicable conversions also determine the chosen overload.

    B. Overloading vs. overriding : 
        - Understanding is strong. Keep this distinction precise:
        - Overloading: the compiler chooses a method signature based on compile-time information.
        - Overriding: runtime dispatch selects the implementation for the actual object's class.

    C. Fixed-arity and varargs :
        - A fixed-arity method is preferred when applicable in the earlier overload-resolution phases. Varargs are considered in a later phase, so they are not simply selected whenever multiple arguments are supplied.

------------------------------------------------------------------------------------------------------
# Topic 10 — Access Modifiers, static and final :
------------------------------------------------------------------------------------------------------
##  About :
    1. Access modifiers — private, package-private, protected, public : fields, methods, constructors, classes : package and inheritance rules.
    2. static - Static variables, methods, initialization blocks, class-level vs. instance-level state and restrictions.
    3. final - Final variables, methods, classes, final references vs. immutable objects and static final constants.
    4. Combined interview practice - Access control with inheritance, static method hiding vs. overriding, initialization order and common edge cases.

##  10.1 — Access modifiers : 
    1. What problem do access modifiers solve ?
    - Access modifiers control where a class, field, method, or constructor can be accessed from.
    - Example : Consider an application status :
                                                class JobApplication {
                                                    private String status = "APPLIED";

                                                    public String getStatus() {
                                                        return status;
                                                    }

                                                    public void updateStatus(String newStatus) {
                                                        status = newStatus;
                                                    }
                                                }
    
    - A caller can read the status using getStatus() and update it through updateStatus(). It cannot directly access status from outside the class because the field is private.
    - This supports encapsulation : the class controls how its internal state is accessed and modified.

    2. The four access levels :

    | Modifier              | Same Class  | Same Package | Subclass in Another Package       | Unrelated Class in Another Package        |
    |-----------------------|-------------|--------------|-----------------------------------|-------------------------------------------|
    | `private`             | Yes         | No           | No direct access                  | No                                        |
    | No Modif. (Pack. pri.)| Yes         | Yes          | No, unless same package           | No                                        |
    | `protected`           | Yes         | Yes          | Yes, subject to access rules      | No                                        |
    | `public`              | Yes         | Yes          | Yes                               | Yes, subject to type/module accessibility |

    - Package-private means you write no access modifier. It is not a keyword.
    - The important distinction is protected : a subclass in a different package can access the inherited protected member through inheritance, but Java applies additional restrictions to access through object references. We’ll practise that separately.

    3. Example : private and public :
                                        class JobApplication {
                                            private String company;
                                            public String role;

                                            public JobApplication(String company, String role) {
                                                this.company = company;
                                                this.role = role;
                                            }

                                            public String getCompany() {
                                                return company;
                                            }
                                        }
                                        JobApplication app = new JobApplication("Google", "SDE-2");
                                        System.out.println(app.role);         // Accessible
                                        System.out.println(app.getCompany()); // Accessible
                                        // System.out.println(app.company);   // Compile-time error
    
    - company is accessible within JobApplication, including its constructor and getter. It is not directly accessible from unrelated external code.
    - One design point : public does not automatically mean better. In backend code, fields are commonly kept private, and public methods expose the operations the class intends callers to use.

    4. Access modifiers on different declarations :
    - Fields : control who can directly access an object's or class's data.
    - Methods : control who can invoke an operation.
    - Constructors : control who can create instances using that constructor.
    - Top-level classes : can be public or package-private. They cannot be declared private or protected.
    - Nested classes : can use all four access levels.
    - Example :
                public class PaymentService {
                    private String provider = "Stripe";

                    protected void validatePayment() {
                        System.out.println("Payment validated");
                    }

                    public void processPayment() {
                        validatePayment();
                        System.out.println("Processing payment");
                    }
                }
    
    - Here, provider is private, validatePayment() is protected, and processPayment() is public. These access levels are independent : making a class public does not make all its members public.

    5. Important inheritance rule :
    - A subclass does not gain direct access to a superclass's private members.
    - Example : 
                class Parent {
                    private int value = 10;

                    public int getValue() {
                        return value;
                    }
                }

                class Child extends Parent {
                    void display() {
                        // System.out.println(value); // Compile-time error
                        System.out.println(getValue()); // Valid
                    }
                }
    
    - The private field still exists as part of the parent portion of the child object. The child simply cannot access it directly. It can use an accessible method provided by the parent.

##  Revision notes
    - private → only within the declaring top-level class's enclosing access scope. Private members are not directly accessible to unrelated classes or subclasses.
    - Package-private → accessible within the same package.
    - protected → same package + qualifying subclass access across packages.
    - public → broadly accessible, subject to class and module accessibility.
    - No modifier means package-private.
    - Top-level classes can only be public or package-private.
    - Access modifiers support encapsulation and API design.
    - A subclass cannot directly access a superclass's private fields.
    - A public class can still contain private fields and methods.
    
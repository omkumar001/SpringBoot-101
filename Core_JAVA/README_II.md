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

##  10.2 static :
    - static - class-level members : Static variables, static methods, shared state, class vs. instance members and access restrictions.
    - Static initialization : Static blocks, initialization order and when static members are initialized.
    - final : Final variables, methods, classes, references vs. immutable objects, and static final constants.
    - Combined interview edge cases : Static method hiding, overriding restrictions, initialization order, and tricky compile-time questions.

##  10.2.1 — static variables and methods :
    1. First, understand the difference : class vs. object :
    - A class defines the structure and behavior of objects. Each object has its own instance state, while a static field belongs to the class and is shared among its instances.
    - Example :
                    class JobApplication {
                        String company;
                        static int totalApplications = 0;

                        JobApplication(String company) {
                            this.company = company;
                            totalApplications++;
                        }
                    }

    - Now create multiple objects :
                                    JobApplication app1 = new JobApplication("Google");
                                    JobApplication app2 = new JobApplication("Amazon");
    
    - The state is conceptually :

| Component            | Field               | Value                  | Notes                                    |
|----------------------|---------------------|------------------------|------------------------------------------|
| **Shared**           | `totalApplications` | 2                      | One static field shared by all instances.|
| **Object: app1**     | `company`           | "Google"               | Each object has its own `company` field. |
| **Object: app2**     | `company`           | "Amazon"               | Each object has its own `company` field. |

    - Each object has its own company field. Both contribute to the shared application counter.
    - The key distinction:
                            - company is an instance variable : each object has its own value.
                            - totalApplications is a static variable : one class-level field is shared by all instances of that class.

    2. Static variables :
    - A static variable is declared with the static keyword.
    - Example : 
                class Employee {
                    String name;
                    static String company = "GEP";
                }

    - Implementation :
                        Employee e1 = new Employee();
                        Employee e2 = new Employee();
                        e1.name = "A";
                        e2.name = "B";
                        System.out.println(Employee.company);
    
    - Prefer accessing static members through the class name: Employee.company. This makes it clear that the field belongs to the class rather than to an individual object.
    - A static field is not copied into each object. However, if it refers to a mutable object, that referenced object can still be changed.
    
    3. Static methods :
    - A static method belongs to the class and can be called without creating an instance.
    - Example :
                class ApplicationUtils {
                    static void printPlatform() {
                        System.out.println("Application Platform");
                    }
                }
    
    - Call it like this : ApplicationUtils.printPlatform();
    - We do not need :
                        ApplicationUtils utils = new ApplicationUtils();
                        utils.printPlatform();

    - Although Java allows some static members to be accessed through an instance reference, doing so is discouraged because it obscures their class-level nature.

    4. What can a static method access ?
    - A static method has no this reference because it is not invoked on a particular object.
    - Example :
                class Employee {
                    String name;
                    static int employeeCount;

                    static void printCount() {
                        System.out.println(employeeCount);   // Valid
                        // System.out.println(name);        // Compile-time error
                    }

                    void printName() {
                        System.out.println(name);           // Valid
                        System.out.println(employeeCount); // Valid
                    }
                }

    - Why ?
            - A static method can directly access static members.
            - An instance method can access both static and instance members.
            - A static method cannot directly access an instance field because there is no particular object associated with the call.
            - A static method can still access an instance field through an explicitly supplied object, such as employee.name.

    5. Static initialization blocks :
    - A static initialization block executes when the JVM initializes the class, before normal use of the class's static members. It is useful for more involved class-level initialization.
    - Example :
                class Configuration {
                    static String environment;

                    static {
                        environment = "PRODUCTION";
                        System.out.println("Static block executed");
                    }
                }
    
    - A static block :
                        - Runs when the class is initialized, not once per object.
                        - Runs before the class's static initialization is complete.
                        - Can initialize static fields using more complex logic.
                        - Executes in source order relative to other static field initializers and static blocks.

    - Example :
                class InitializationDemo {
                    static int value = 10;
                    static {
                        value = value + 5;
                    }
                    static {
                        value = value * 2;
                    }
                }

    - After class initialization, value is 30 : the field initializer runs first, followed by the two blocks in order.

    6. Static vs. instance members :

| Property                        | Static Member                              | Instance Member                         |
|---------------------------------|-------------------------------------------|------------------------------------------|
| **Belongs to**                  | Class                                     | Individual object                        |
| **Number of copies**            | class-level field/class and class loader  | One field per object                     |
| **Access style**                | Prefer `ClassName.member`                 | `object.member`                          |
| **Call/Access by Object ?**     | No                                        | Yes                                      |
| **Access of instance fields ?** | No                                        | Yes                                      |
| **Typical use**                 | Counters/constants, stateless util. meth. | Object-specific state and behavior       |

    - Backend connection : static methods are useful for operations that do not need per-object state. Static mutable fields require care in multi-threaded backend applications because all threads may share that state. ***

##  Topic 02 — final :
    - The final keyword restricts reassignment, overriding or inheritance depending on where it is applied.
    
    1. Final variables :
    - A final variable can be assigned only once.
    - Example : final int maxRetries = 3;  &  // maxRetries = 5; // Compile-time error
    - A final field can be initialized at its declaration or in a constructor, provided it is definitely assigned exactly once along every constructor path.
    - Example :
                class JobApplication {
                    private final String applicationId;

                    JobApplication(String applicationId) {
                        this.applicationId = applicationId;
                    }
                }
    
    - Each object can have a different applicationId, but it cannot be reassigned after construction.

    2. Final references vs. immutable objects :
    - This distinction is frequently tested in interviews.
    - Example :
                final List<String> skills = new ArrayList<>();
                skills.add("Java");              // Allowed
                // skills = new ArrayList<>();   // Compile-time error
    
    - The reference skills cannot point to a different list. But the list itself remains mutable, so adding or removing elements is allowed.
    - final reference does not mean immutable object.
    - An immutable object is one whose observable state cannot be changed after construction. String is an example of an immutable class.
    
    3. Final methods :
    - A final method cannot be overridden by a subclass.
    - Example :
                class Parent {
                    final void validate() {
                        System.out.println("Validating");
                    }
                }

                class Child extends Parent {
                    // void validate() { } // Compile-time error
                }
    
    - A final method is still inherited and can be called by a subclass if it is accessible. final prevents overriding; it does not prevent use.

    4. Final classes : 
    - A final class cannot be extended.
    - Example :
                final class PaymentConfiguration {
                }

                // class CustomConfiguration extends PaymentConfiguration { }
                // Compile-time error
    
    - This can prevent subclasses from changing class behavior through inheritance. It does not by itself, make every object held by the class immutable.

    5. static final constants :
    - static final is commonly used for class-level constants.
    - Example :
                class PaymentLimits {
                    static final int MAX_RETRIES = 3;
                }

    - Access it using : System.out.println(PaymentLimits.MAX_RETRIES);
    - The field belongs to the class and its reference/value cannot be reassigned after initialization. For primitive values and immutable objects, this is a common constant pattern.

##  Topic 03 — Interview edge cases :

    Edge case 1 : Can a static method access an instance variable ?
    - Not directly. It needs an object reference to access instance state.

    Edge case 2 : Can a static method be overridden ?
    - No. Static methods are hidden, not overridden. If a subclass declares a static method with a matching signature, the selected method depends on the compile-time type used to access it.
    - Example :
                class Parent {
                    static void show() {
                        System.out.println("Parent");
                    }
                }

                class Child extends Parent {
                    static void show() {
                        System.out.println("Child");
                    }
                }

    - If Parent ref = new Child();, then ref.show() invokes Parent.show(). Prefer Parent.show() or Child.show() to avoid this confusion.

    Edge case 3 : Can a final method be overloaded ?
    - Yes. final prevents overriding, not overloading. A class can have multiple methods with the same name and different parameter lists, even if one of those methods is final.

    Edge case 4 : Can a final reference point to a mutable object ?
    - Yes. The reference cannot be reassigned, but the referenced object's state may change.

    Edge case 5 : What runs first : static initialization or constructors ?
    - Class initialization occurs before instances of that class are constructed. Static field initializers and static blocks run in source order during class initialization. Instance field initializers and instance initialization blocks then participate in object construction, followed by the constructor body.

    Edge case 6 : Is every static final field a compile-time constant ?
    - No. A compile-time constant requires a constant variable—for example, a final primitive or String initialized with a constant expression. A static final field initialized using new, a method call or other non-constant expression is not necessarily a compile-time constant.

##  Revision notes
    - static members belong to the class whereas instance members belong to individual objects.
    - Prefer accessing static members through ClassName.member.
    - Static methods have no this reference and cannot directly access instance fields.
    - Static blocks execute during class initialization, in source order.
    - final variables can be assigned only once.
    - final references can still refer to mutable objects.
    - final methods cannot be overridden.
    - final classes cannot be extended.
    - Static methods are hidden not overridden.
    - static final is a common pattern for constants but not every such field is a compile-time constant.

##  3. Corrections to remember : 
    A. Initialization order
    - Answer says static initialization is followed by instance fields and methods, then the constructor.
    The precise order is :
    1. Static field initializers and static initialization blocks execute in textual order during class initialization.
    2. When an object is created, superclass construction and instance initialization occur according to Java's constructor rules.
    3. Instance field initializers and instance initialization blocks execute in textual order as part of instance initialization.
    4. The constructor body executes.
    - Instance methods are not automatically executed as part of initialization. They run when called. ***
    
    B. Compile-time constants : 
    - Not every static final field is a compile-time constant.
    - For example: static final int MAX_RETRIES = 3; & static final List<String> ITEMS = new ArrayList<>();
    - MAX_RETRIES is a compile-time constant. ITEMS is not: it is a final reference initialized with a new expression, and the list remains mutable.

    C. Shared mutable state in a backend service :
    - Answer is right. For interview precision, add that simultaneous access and mutation can cause race conditions and visibility problems unless appropriately coordinated. A static field is not automatically thread-safe.

------------------------------------------------------------------------------------------------------
# Topic 10 — equals(), hashCode() and toString() :
------------------------------------------------------------------------------------------------------

##  10.1 Theory — Understand the three methods :
    - All three methods are declared in Java’s Object class, which is the root superclass of ordinary Java classes. Your own classes inherit them, even if you do not explicitly extend Object.

    A. equals() — Logical equality :
    - Question it answers: Are these two objects considered equal according to the meaning of their data ?
    - Consider two employee objects :
                                        Employee e1 = new Employee(101, "Aarav");
                                        Employee e2 = new Employee(101, "Aarav");
    
    - They are two separate objects in memory. But if employee ID defines employee identity in your application, you may want e1 and e2 to be considered equal.
    - By default, Object.equals() behaves like reference identity : two different objects are not equal. You override it when your class needs a different definition of equality.
    - Example : e1.equals(e2);
    - Without an override : normally false for these two separate instances.
    - With a suitable override : potentially true, based on the fields your class defines as significant.
    - Important distinction :
                                - == compares object references when used with objects.
                                - equals() checks the equality definition implemented by the class.

    - Strings are a familiar example :
                                        String s1 = new String("Java");
                                        String s2 = new String("Java");
                                        System.out.println(s1 == s2);      // false
                                        System.out.println(s1.equals(s2)); // true
    
    - String overrides equals() to compare character content.

    B. hashCode() — Hash-based lookup : 
    - Question it answers : What integer hash value should be used to help organize and find this object in hash-based data structures ?
    - Example : e1.hashCode();
    - The method returns an int. Collections such as HashMap and HashSet use hash codes to help locate candidate entries efficiently, then use equality checks to distinguish objects when necessary.
    - The critical contract is :
                                    1. If two objects are equal according to equals(), they must return the same hashCode().
                                    2. If two objects have the same hash code, they are not necessarily equal. This is called a hash collision.
                                    3. A hash code does not need to be unique, and it is not a memory address guarantee.
    
    - For example, if e1.equals(e2) returns true, then e1.hashCode() and e2.hashCode() must match.
    - If we override equals() but leave an inconsistent hashCode(), a HashSet may store what our application considers duplicate objects, or a HashMap lookup may fail to find an equivalent key.
    
    C. toString() — Human-readable representation
    - Question it answers : How should this object be represented as text ?
    - Example : System.out.println(e1);
    - When an object is passed to System.out.println(), Java uses its string representation. For an ordinary object, the inherited implementation typically produces a class name followed by @ and a hexadecimal representation of its hash code.
    - That output is usually not useful for debugging business objects.
    - We can override toString() to produce meaningful information, for example : Employee{id=101, name='Aarav'}
    - This is useful for :
                            - Debugging application state.
                            - Reading logs.
                            - Inspecting objects during development.
                            - Understanding test failures.
    
    - Important : toString() is for representation, not equality. Do not use matching toString() output as a substitute for equals().

##  10.2 How the three methods work together :
    - equals() : Defines logical equality between objects. “Do these objects represent the same employee ?”
    - hashCode() : Supports efficient lookup in hash-based collections. “Which hash-based lookup area should be searched ?”
    - toString() : Provides a readable textual representation. “What information should I see when I print this employee ?”
    - Why equals() and hashCode() must be consistent : Imagine adding two logically equal employees to a HashSet.
    - Example :
                Employee e1 = new Employee(101, "Aarav");
                Employee e2 = new Employee(101, "Aarav");
    
    - Suppose equals() considers them equal.

    | Implementation                        | Possible Outcome in HashSet                                                             |
    |---------------------------------------|-----------------------------------------------------------------------------------------|
    | Neither method overridden             | Both may be stored because the objects have distinct identities                         |
    | `equals()` overridden correctly       | Because `hashCode()` left inconsistent. So, both may be stored despite logical equality |
    | Both overridden consistently          | The second equal employee is rejected as a duplicate                                    |

    - The final outcome assumes the equality fields remain unchanged while the objects are in the set.
    - Backend relevance : This matters when objects become HashMap keys, are deduplicated in HashSet, or are compared in application logic. It also matters for entity design, where we must choose carefully which fields define identity.

##  10.3 The equals() contract :
    - Our implementation must obey these rules :

| Property   | Meaning                                                                 |
|------------|-------------------------------------------------------------------------|
| Reflexive  | `x.equals(x)` must be true.                                             |
| Symmetric  | If `x.equals(y)` is true, `y.equals(x)` must also be true.              |
| Transitive | If `x.equals(y)` and `y.equals(z)` are true, `x.equals(z)` must be true.|
| Consistent | Repeated calls return same results if relevant info. remains unchanged. |
| Non-null   | `x.equals(null)` must be false.                                         |

    - For hashCode(), the central contract is that equal objects must have equal hash codes. Unequal objects are allowed to share a hash code.
    - One additional rule for both methods : If fields used to calculate equality or hashing, change while an object is stored as a hash-based key, collection lookups can stop behaving as expected. Prefer immutable equality fields for hash keys.

##  10.4 Quick reference

| Method    | Exact Signature          | Return Type |
|-----------|--------------------------|-------------|
| `equals`  | `equals(Object obj)`     | `boolean`   |
| `hashCode`| `hashCode()`             | `int`       |
| `toString`| `toString()`             | `String`    |

## JAVA Example :
- Each section has a distinct responsibility:
- The method follows a pattern: handle obvious cases, establish that the comparison is valid, then compare the data that defines equality.
- We are not missing another Java syntax feature here. The missing conceptual connection was between reference identity, runtime types, casting and the business definition of equality.

| Code Section                   | Responsibility                                  |
|--------------------------------|-------------------------------------------------|
| `this == obj`                  | Recognize the same object immediately.          |
| `obj == null`                  | Reject a null comparison safely.                |
| `getClass() != obj.getClass()` | Enforce exact runtime-class equality.           |
| `(Product) obj`                | Obtain a `Product` reference for field access.  |
| `productId == other.productId` | Apply the class's logical equality rule.        |

##  10.5 Revision notes :
    A. equals() : 
    - Defined in Object.
    - Default behavior compares object identity.
    - Override it to define logical equality.
    - Must satisfy the equality contract.

    B. hashCode() : 
    - Returns an integer.
    - Used by HashMap, HashSet, and other hash-based structures.
    - Equal objects must have equal hash codes.
    - Hash collisions are valid.

    C. toString() : 
    - Returns a string representation.
    - Useful for debugging and logging.
    - Override it to make object output meaningful.
    - Do not use it to implement equality.

##  10.6 Minor corrections before we move on :
    Q1 — Why are e1 and e4 equal ?
    - Correct. Both have employeeId = 101, and our equality definition uses only that field. The different departments do not affect equality.

    Q2 — Why must e1 and e2 have the same hash code ?
    - Correct. Equal objects must have equal hash codes. Our implementation calculates the hash using employeeId, which is the same for both objects.

    Q3 — Can unequal objects have the same hash code ?
    - Correct conclusion, with one clarification: unequal objects can share a hash code due to collisions. Different employee IDs in our implementation will often produce different hash codes, but we must not rely on hash codes being unique.

    Q4 — Why does the HashSet contain that number of elements ?
    - Our explanation needs refinement. A HashSet does not simply store unique hash codes. It uses hash codes to locate candidates and equals() to determine whether an equivalent element already exists. For our test data, the expected size is 2: the three objects with ID 101 are considered equal, while the object with ID 102 is distinct.

    Q5 — Why use only employeeId in hashCode() ?
    - The reasoning is incorrect: hashCode() returning an int does not mean we should use only int fields. Hash codes can be calculated from strings, multiple fields, and other values. Our implementation is valid because employeeId alone defines equality. The hash calculation must be consistent with that equality definition, not with the field types.

    Q6 - Why can mutating a field used by hashCode() break a HashMap lookup ?
    - Our answer needs correction. The problem is not deduplication. A key is inserted using its hash code at insertion time. If a field contributing to that hash code changes, a later lookup may calculate a different hash code and search a different bucket.
    - The entry can remain stored in its original bucket, so the lookup may fail—even when you search using the same object reference.
    - Practical rule : Avoid changing fields that determine equality and hashing while an object is being used as a hash-based key.

    Q7 - Should every field be included in equals() and hashCode() ?
    - Our first point is correct : it depends on the equality definition. However, it is not generally true that only one field should be used.
    - Include the fields that define logical equality.
    - hashCode() must use information consistent with equals().
    - It is valid to use fewer fields in hashCode() than in equals(), although this may increase collisions.
    - We can use multiple fields in both methods. For your Employees class, using only employeeId is valid because we deliberately defined equality using that ID.

    Q8 - What happens if you override equals() but not hashCode() ?
    - Our answer identifies inconsistency, but the mechanism is important.
    - Suppose two separate Employee objects have the same employeeId, and our overridden equals() considers them equal. If we inherit Object.hashCode(), they can still produce different hash codes. 
    - A HashSet or HashMap uses the hash code to determine where to look first. If the objects produce different hash codes, the collection may look in different locations and never compare the objects using equals().
    - Result : A HashSet may contain both logically equal employees, and a HashMap lookup using an equal-but-distinct key may fail.

##  Key points to remember :
    1. hashCode() helps HashMap and HashSet find the bucket where an object should be stored or searched for.
    2. Different objects can have the same hash code, so a hash code alone cannot establish equality.
    3. equals() checks whether an object in that bucket is logically equal to the object being added or searched for.
    4. Without equals(), logically equal objects could be stored as duplicates or equivalent-key lookups could fail.
    5. In short : hashCode() finds where to look; equals() determines whether the matching object is actually equal.

------------------------------------------------------------------------------------------------------
# Topic 11 — Exception Handling Deep Dive
------------------------------------------------------------------------------------------------------
##  11.1 What is an exception ?
    - An exception is an event that interrupts the normal flow of program execution.
    - Example :
                public class ExceptionDemo {
                    public static void main(String[] args) {
                        int result = 10 / 0;
                        System.out.println(result);
                        System.out.println("Program completed");
                    }
                }

    - Integer division by zero throws an ArithmeticException. Execution of the current flow stops at that statement, and the remaining statements in the block are skipped unless the exception is handled.
    - The purpose of exception handling is to detect, handle or propagate failures in a controlled way rather than letting unexpected failures terminate execution without appropriate handling.

##  11.2 Java's exception hierarchy :

    - Object  
        └── Throwable : Root of Java's throwable types
            ├── Error  
            │   └── Serious JVM or environment problems, such as `OutOfMemoryError`.  
            └── Exception  
                ├── Failures that applications may handle or propagate.  
                └── RuntimeException (a subclass of Exception)  
                    └── Examples: `NullPointerException`, `ArithmeticException`.  
    
##  11.3 Checked vs unchecked exceptions :
    - There are two major categories we need to understand for interviews : checked exceptions and unchecked exceptions.

    - Checked exceptions : The compiler checks whether our code handles or declares these exceptions. Examples: IOException, SQLException. We generally need to catch the exception or declare it using throws, subject to Java's exception rules.
    - Example :
                import java.io.IOException;

                void readFile() throws IOException {
                    // File-reading operation
                }

    - Unchecked exceptions : These include RuntimeException and its subclasses. The compiler does not require us to catch or declare them. Examples: NullPointerException, IllegalArgumentException, ArithmeticException.
    - Example : int result = 10 / 0; // This compiles but throws an ArithmeticException at runtime.
    - Error and its subclasses are also unchecked in the Java language's exception-handling classification, but they are not ordinary application exceptions and generally should not be caught indiscriminately.

##  11.4 try, catch, and finally :
    - These keywords control how exceptions are handled.
    - Example : 
                try {
                    int result = 10 / 0;
                } catch (ArithmeticException exception) {
                    System.out.println("Division by zero is not allowed.");
                } finally {
                    System.out.println("Execution reached the cleanup section.");
                }

    - try contains code that may throw an exception.
    - catch handles a matching exception.
    - finally normally executes whether the try block completes normally or an exception is handled or propagated.
    - finally is commonly used for cleanup, although try-with-resources is preferred for many resources such as files and streams. finally is not an absolute guarantee that code will run under every possible JVM termination scenario.

##  11.5 throw vs throws :
    - These are different concepts and commonly tested together.
    - Think of it this way: throw performs the action; throws declares a method's exception contract.

| Keyword | Purpose                                                   | Example                                             |
|---------|-----------------------------------------------------------|-----------------------------------------------------|
| `throw` | Actually throws an exception object.                      | `throw new IllegalArgumentException("Invalid ID");` |
| `throws`| Declares exceptions a method may propagate to its caller. | `void readFile() throws IOException`                |

##  11.6 Exception propagation :
    - Suppose method A() calls B(), and B() throws an exception.
            - If B() handles it, execution can continue according to the handler.
            - If B() does not handle it, the exception propagates to its caller.
            - The caller can handle it or allow it to propagate further.
            - If it remains unhandled up to the relevant thread boundary, the thread's uncaught-exception handling takes over.
    - This is especially important in backend applications because exceptions may travel through service, controller, and framework layers.

##  11.7 Custom exceptions :
    - Applications often define exceptions that communicate domain-specific failures.
    - For example, an e-commerce backend might need to represent an unavailable product or an invalid order state.
    - A custom exception can extend RuntimeException for an unchecked exception or Exception for a checked exception.
    - The choice depends on the intended contract : whether callers are required to handle or declare the failure, and how the application expects to recover.

##  Revision notes :
    - Keep these rules for future revision.

| Concept            | Key Takeaway                                                    |
|--------------------|-----------------------------------------------------------------|
| `Throwable`        | Root of Java's throwable hierarchy.                             |
| `Error`            | A serious problems; don't catch broadly without a clear reason. |
| Checked exception  | Must be caught or declared, where required by the compiler.     |
| Unchecked exception| No compiler requirement to catch or declare it.                 |
| `try`              | Contains potentially failing operations.                        | 
| `catch`            | Handles a matching exception.                                   |
| `finally`          | Usually used for cleanup.                                       |
| `throw`            | Throws an exception object.                                     |
| `throws`           | Declares possible exception propagation.                        |
| Custom exception   | Represents an application-specific failure.                     |
| Propagation        | Allows callers to handle failures they can address.             |

    - Exception and Error are separate subclasses of Throwable. We can define custom subclasses of either, but they serve different purposes.

    1. Handling multiple RuntimeException types :
    - Runtime exceptions are unchecked, so Java does not require us to catch or declare them. Common examples include IllegalArgumentException, NullPointerException, and ArithmeticException.
    - Example :  
                public class RuntimeExceptionDemo {

                    public static void main(String[] args) {
                        try {
                            int age = -5;

                            if (age < 0) {
                                throw new IllegalArgumentException("Age cannot be negative");
                            }

                            String name = null;
                            System.out.println(name.length());

                            int result = 10 / 0;
                            System.out.println(result);

                        } catch (IllegalArgumentException e) {
                            System.out.println("Invalid argument: " + e.getMessage());

                        } catch (NullPointerException e) {
                            System.out.println("A required reference was null.");

                        } catch (ArithmeticException e) {
                            System.out.println("An arithmetic operation failed.");
                        }

                        System.out.println("Program continues after handling.");
                    }
                }

    - What to observe :
        - The first throw creates an IllegalArgumentException.
        - The first matching catch handles it.
        - The remaining statements inside the try block are skipped, so the null dereference and division are never reached in this run.
        - The program continues after the exception handler.
        - To observe the other exception types, change the input or move the potentially failing operations into separate try blocks.
    
    2. Handling checked exceptions using Exception :
    - Checked exceptions are exceptions the compiler requires us to catch or declare, unless the method is not required to handle that particular exception type. A common example is IOException when working with files.
    - Example :
                import java.io.BufferedReader;
                import java.io.FileReader;
                import java.io.IOException;

                public class CheckedExceptionDemo {

                    static void readFile() throws IOException {
                        try (BufferedReader reader =
                                new BufferedReader(new FileReader("data.txt"))) {

                            String line = reader.readLine();
                            System.out.println(line);
                        }
                    }

                    public static void main(String[] args) {
                        try {
                            readFile();

                        } catch (IOException e) {
                            System.out.println("File operation failed: " + e.getMessage());
                        }

                        System.out.println("Program continues.");
                    }
                }

    - Key concepts :
        - IOException is a checked exception.
        - throws IOException declares that readFile() may propagate that exception.
        - catch (IOException e) handles it in main().
        - try-with-resources automatically closes the reader, including when an exception occurs.
    
    - What if we use throws Exception ? 
    - We can declare a broader exception type.
    - Example :
                static void performOperation() throws Exception {
                    // Operation that may throw a checked exception
                }
    
    - This is legal, but it communicates less precise information to callers. Prefer declaring the specific checked exceptions that form our method's contract when practical.
    - Also, catch (Exception e) can catch both checked exceptions and runtime exceptions, because RuntimeException is a subclass of Exception. It does not catch Error.

    3. Creating and handling a custom exception :
    - Custom exceptions let us represent application-specific failures. For example, a banking application might need an exception for insufficient funds.
    - Step A — Define the custom exception.
    - Example :
                class InsufficientFundsException extends Exception {

                    public InsufficientFundsException(String message) {
                        super(message);
                    }
                }
    
    - Here :
            - extends Exception makes it a checked exception.
            - The constructor accepts a descriptive message.
            - super(message) passes that message to the parent Exception class.
    
    - Step B — Throw and handle it
    - Example :             
                class BankAccount {

                    private double balance;

                    public BankAccount(double balance) {
                        this.balance = balance;
                    }

                    public void withdraw(double amount) throws InsufficientFundsException {

                        if (amount > balance) {
                            throw new InsufficientFundsException("Insufficient funds for withdrawal");
                        }

                        balance -= amount;
                        System.out.println("Withdrawal successful. Balance: " + balance);
                    }
                }

                public class CustomExceptionDemo {

                    public static void main(String[] args) {
                        BankAccount account = new BankAccount(1000);

                        try {
                            account.withdraw(1500);

                        } catch (InsufficientFundsException e) {
                            System.out.println("Transaction failed: " + e.getMessage());
                        }
                    }
                }

    - The flow is :
                    1. withdraw() checks whether the requested amount exceeds the balance.
                    2. If it does, throw creates and throws the custom exception.
                    3. The method declares that possibility using throws.
                    4. The caller catches the exception and handles the failed transaction.

    - Checked vs unchecked custom exceptions :
| Base Class         | Type       | Typical Use                                                                                    |
|--------------------|------------|------------------------------------------------------------------------------------------------|
| `Exception`        | Checked    | The caller is expected to handle or declare the failure.                                       |
| `RuntimeException` | Unchecked  | Invalid arguments, invalid state, or failures that callers are not compiler-required to catch. |
    
    - Neither choice is universally correct. Choose based on the intended API contract and how callers should respond.

    4. Custom Error class :
    - Java's Error class represents serious problems, such as OutOfMemoryError or StackOverflowError. Unlike ordinary exceptions, these typically indicate that an application or JVM cannot safely continue normal operation.
    - You can extend Error, but application-level failures such as insufficient funds should be modeled as exceptions, not errors.
    - Example : Defining a custom Error subclass

        class CriticalSystemError extends Error {

            public CriticalSystemError(String message) {
                super(message);
            }
        }

        public class CustomErrorDemo {

            public static void main(String[] args) {
                try {
                    throw new CriticalSystemError("Critical system failure");

                } catch (CriticalSystemError e) {
                    System.out.println("Critical error: " + e.getMessage());
                }
            }
        }
    
    - This example demonstrates the Java syntax, not a recommended production error-handling strategy.
    - extends Error creates a subclass of Error.
    - super(message) passes the message to the parent class.
    - The custom error is explicitly thrown.
    - The specific catch block catches it because Java allows Error subclasses to be caught.

    5. Important :
    - Catching serious JVM errors does not necessarily make the application safe to continue. Avoid creating custom Error subclasses for normal business or application failures.
    - Quick comparison :

| Type                        | Example                                          | Checked? | Typical Handling                                          |
|-----------------------------|--------------------------------------------------|----------|-----------------------------------------------------------|
| Runtime exception           | `IllegalArgumentException`                       | No       | Catch when recovery is meaningful; otherwise propagate.   |
| Checked exception           | `IOException`                                    | Yes      | Catch or declare it.                                      |
| Custom exception            | `InsufficientFundsException extends Exception`   | Yes      | Communicate a domain-specific failure.                    |
| Custom unchecked exception  | `InvalidOrderException extends RuntimeException` | No       | Communicate invalid state or application-level failure.   |
| Custom error                | `CriticalSystemError extends Error`              | No       | Rarely appropriate for application-defined failures.      |

## Important terms :
    1. BufferedReader : A Java class that reads text efficiently by buffering characters, reducing direct read operations from the underlying source.
    2. FileReader : A class that reads characters from a file. new FileReader("data.txt") creates an object connected to that file.
    3. readLine() : A BufferedReader method that reads one line of text, excluding the line terminator; returns null when the end of the stream is reached.
    4. Try-with-resources : A try statement that automatically closes resources implementing AutoCloseable, even when an exception occurs.
    5. Can there be multiple try blocks? Yes. A method can contain multiple independent try blocks, including nested try blocks.
    6. Can there be multiple catch blocks? Yes. One try can have multiple catch blocks for different exception types; more specific types must come before broader types.
    7. Can there be multiple finally blocks? A single try statement can have only one finally block, but multiple try statements can each have their own finally block.
    8. Can try exist without catch? Yes, if it has a finally block, or if it is a try-with-resources statement with neither catch nor finally.


## Needs Revision :
    1. Checked vs. unchecked exceptions ?
    - Correct: Checked exceptions require handling or declaration; unchecked exceptions do not. RuntimeException and its subclasses are unchecked.
    - Correction: Checked exceptions are not limited to the Exception class in general; RuntimeException also extends Exception. The distinction is that RuntimeException and its subclasses are exempt from the compiler's catch-or-declare requirement.

    2. Why shouldn't every exception be caught and ignored ?
    -Our answer is partly correct. The deeper reason is that ignoring exceptions can hide failures, leave operations incomplete, corrupt application state, and make debugging difficult.
    - Exceptions should be handled where the code can recover meaningfully; otherwise, they should be propagated or logged appropriately.
    
    3. Service vs. controller exception handling ?
    - This is not the same as the distinction between Exception and Error.
        - Service layer: Implements business logic and may throw exceptions such as InsufficientFundsException.
        - Controller layer: Translates failures into appropriate HTTP responses, often using centralized handling such as @ControllerAdvice.
    - The service should not normally decide HTTP response details. The controller/API boundary is responsible for communicating failures to HTTP clients.
    
    4. Throwing an exception vs. returning an error value ?
    - This answer mixes up exceptions with JVM Error types.
    - Throwing an exception: Transfers control away from the current execution path to a matching handler or propagates the failure.
    - Returning an error value: Returns normally with a value representing failure, such as false, null, or a result type containing an error.
    - An exception does not necessarily prevent an application failure; it provides a mechanism to signal and handle one. An error value is also not necessarily an environment or JVM failure.
    
    5. Why can returning from finally be dangerous ?
    - Our understanding that finally normally executes is correct, but it is not specifically a “safe block.”
    - The key danger is that a return inside finally can override a return from try or catch and suppress an exception that was being propagated.
    - For example, if try throws an exception but finally returns a value, the caller may receive the return value instead of seeing the exception.

##  What to revise before moving on :
    - Focus on these three distinctions:
        1. Exception vs. Error: Both are subclasses of Throwable; Error generally represents serious system/JVM problems.
        2. Exception vs. error value: One uses exception propagation; the other returns a failure representation normally.
        3. Business logic vs. HTTP error handling: Services handle domain behavior; controllers or centralized exception handlers map failures to HTTP responses.

##  Priority Revision Areas :
    - Exception hierarchy : Checked exceptions versus unchecked exceptions, including the relationship between Exception and RuntimeException.
    - Control flow : Propagation, catch ordering, and what happens after a matching handler executes.
    - finally : Normal execution, exception propagation, and why a return can suppress an exception.
    - Try-with-resources : AutoCloseable, automatic closing, and resource cleanup when exceptions occur.

    1. Multiple catch blocks
    - Yes, a try can have multiple catch blocks. Our ordering is reversed: specific exceptions must come before broader exceptions. Otherwise, the broader catch may make the specific one unreachable.

    2. throw vs. throws
    - We understand that both relate to exceptions, but the distinction needs precision:
    - throw actually throws an exception object.
    - throws declares exceptions a method may propagate to its caller.
    - throw does not itself mean propagation; propagation happens when the thrown exception is not handled at that point.

    3. finally execution
    - finally normally executes whether an exception is caught or propagates. An unhandled exception does not by itself prevent finally from executing. Exceptions include abrupt JVM termination, such as System.exit(), or a process being forcibly terminated.

    4. Returning from finally
    - We identified the risk of suppressing an exception. More precisely, a return in finally overrides a return from try or catch, and can suppress an exception that would otherwise propagate. Avoid returning from finally.

    5. Try-with-resources
    -   We understand that it avoids manual closing, but the key mechanism is missing : it automatically closes resources implementing AutoCloseable when the block exits, including exceptional exits. It also handles resource-closing exceptions more safely than typical manual cleanup.
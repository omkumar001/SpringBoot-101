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
    
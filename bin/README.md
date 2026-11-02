#   OOPS Relationship + SOLID :
---------------------------------------------------------------------------------------------------------
# Topic 01 - What Is an OOP Relationship ?
---------------------------------------------------------------------------------------------------------
##  1. About :
    - Imagine we're building an e-commerce backend.
    - Our system contains classes such as : User, Customer, Admin, Order, Product, PaymentService
    - These classes don't exist in isolation. They interact with one another and represent different concepts in your application.
    - For example :
                    - A Customer is a type of User.
                    - An Order contains information about products being purchased.
                    - A PaymentService uses a payment gateway to process payments.

    - These relationships help us determine how classes should be structured and how responsibilities should be distributed.
    - Two fundamental relationships are :
        1. IS-A : Represents inheritance or specialization.
        2. HAS-A : Represents ownership or containment through object references, typically implemented using composition or aggregation.

##  2. IS-A Relationship :
    
    2.1 What does IS-A mean ?
    - An IS-A relationship means that one class represents a more specific type of another class.
    - Consider these examples :
                                - A Dog is an Animal.
                                - A Car is a Vehicle.
                                - A Customer is a User.
                                - A CreditCardPayment is a PaymentMethod.

    - The more specific class inherits or implements the contract of the more general type.
    - Real-world analogy : Think about a vehicle.
    - Every vehicle has certain common characteristics :
                                                            - It can have a speed.
                                                            - It can start.
                                                            - It can stop.
    - A car and a motorcycle are both vehicles, but they may implement certain behaviours differently.
    - Instead of duplicating common functionality in both classes, we can define a common abstraction called Vehicle.
    - The Car and Motorcycle classes can then specialize that abstraction.

    2.2 Java implementation :
                                class Vehicle {

                                    void start() {
                                        System.out.println("Vehicle started");
                                    }

                                    void stop() {
                                        System.out.println("Vehicle stopped");
                                    }
                                }

                                class Car extends Vehicle {

                                    void openTrunk() {
                                        System.out.println("Car trunk opened");
                                    }
                                }

                                public class Main {

                                    public static void main(String[] args) {

                                        Car car = new Car();

                                        car.start();
                                        car.stop();
                                        car.openTrunk();
                                    }
                                }
    
    - What's happening here ?
    - Car extends Vehicle establishes an inheritance relationship.
    - Because Car extends Vehicle, a Car object can use the accessible methods inherited from Vehicle.
    - Therefore :
                    - Car IS-A Vehicle.
                    - Car inherits the start() and stop() methods.
                    - Car also defines its own behaviour through openTrunk().

    - This allows us to reuse behaviour and model a genuine specialization.
    
    2.3 Important Java distinction :
    - Java supports :
                        - Single inheritance between classes using extends.
                        - Multiple interface implementation using implements.
                        - Multiple interface inheritance using extends between interfaces.
    
    - A Java class cannot extend multiple classes. For example, class Car extends Vehicle, Machine is invalid Java syntax.

##  3. HAS-A Relationship :
    
    3.1 What does HAS-A mean ?
    - A HAS-A relationship means that an object holds a reference to another object to use its functionality or represent a relationship between them.
    - Consider these examples :
                                - A Car has an Engine.
                                - An Order has a collection of OrderItem objects.
                                - A UserService has a reference to a UserRepository.
                                - A ShoppingCart has a collection of products.

    - Unlike inheritance, we're not saying that one class is a specialized version of another.
    - Instead, we're saying that one object contains, maintains or uses a reference to another object.
    - Real-world analogy : Consider a car.
    - A car has an engine, but a car is not an engine.
    - The car uses the engine to perform its operations.
    - In Java, we can represent this relationship by declaring an Engine reference inside the Car class.

    3.2 Java implementation :
                                    class Engine {

                                        void start() {
                                            System.out.println("Engine started");
                                        }
                                    }

                                    class Car {

                                        private final Engine engine;

                                        Car(Engine engine) {
                                            this.engine = engine;
                                        }

                                        void startCar() {
                                            engine.start();
                                            System.out.println("Car started");
                                        }
                                    }

                                    public class Main {

                                        public static void main(String[] args) {

                                            Engine engine = new Engine();
                                            Car car = new Car(engine);
                                            car.startCar();
                                        }
                                    }
    
    - Let's understand this implementation :

    Step 1 : Create an Engine object.
    - Engine engine = new Engine();
    - We create an object responsible for engine-related behaviour.

    Step 2 : Pass the Engine object to the Car.
    - Car car = new Car(engine);
    - The Car receives a reference to the existing Engine object through its constructor.

    Step 3 : The Car uses the Engine.
    - void startCar() {
        engine.start();
        System.out.println("Car started");
      }

    - The Car delegates engine-starting behaviour to the Engine object.
    - The Car does not need to implement the engine's internal logic itself.

    - What does private final Engine engine mean ?
    - Let's break it down.
    - private : Other classes cannot directly access the field.
    - final : Once the constructor assigns the reference, the field cannot be reassigned.
    - Engine engine : The field stores a reference to an Engine object.
    - Important : final does not make the Engine object immutable. Its internal state may still change. It only prevents reassignment of this particular reference.

    - Why is constructor injection useful?
    - Notice that the Car doesn't create its own engine using new Engine().
    - Instead, the engine is provided from outside.

    - This is useful because :
                                1. The Car does not control how the engine is created.
                                2. Different engine implementations can be supplied when the design permits them.
                                3. The dependency can be replaced with a test double during unit testing.
                                4. Object creation and object behaviour remain separate responsibilities.
    
    - We'll revisit this when we study Dependency, Coupling and the Dependency Inversion Principle.
    - For now, understand the key idea : a HAS-A relationship allows objects to collaborate without requiring inheritance.

##  4. IS-A vs HAS-A: The Fundamental Difference
    - Let's compare them directly.

| Aspect                  | IS-A                                                          | HAS-A                                                              |
|-------------------------|---------------------------------------------------------------|--------------------------------------------------------------------|
| Meaning                 | One type is a specialized version of another                  | One object contains or references another object                   |
| Typical implementation  | `extends` or `implements`                                     | Object reference stored in a field                                 |
| Main purpose            | Model specialization and shared contracts                     | Model object relationships and delegate responsibilities           |
| Example                 | `Car extends Vehicle`                                         | `Car` has an `Engine`                                              |
| Behaviour reuse         | Through inheritance or interface contracts                    | Through collaboration and delegation                               |
| Coupling consideration  | Subclass depends on the inherited contract and implementation | The relationship depends on the referenced type and how it is used |
| Flexibility             | Can become restrictive if the hierarchy is poorly designed    | Often allows dependencies to be replaced more easily               |
| Typical design risk     | Incorrect inheritance and fragile hierarchies                 | Excessive dependencies or poorly designed object ownership         |

    - One important clarification : HAS-A is a broad description, not a guarantee of composition. A HAS-A relationship may represent composition, aggregation, or simply an object reference, depending on its meaning and lifecycle.
    - We'll examine those distinctions in our next topic.

    4.1 Can you identify the relationship ?
    - Consider the following examples.

| Relationship                           | Classification                                                                  | Reason                                     |
|----------------------------------------|---------------------------------------------------------------------------------|--------------------------------------------|
| `Dog` and `Animal`                     | IS-A                                                                            | A dog is a type of animal                  |
| `Car` and `Engine`                     | HAS-A                                                                           | A car uses an engine                       |
| `Customer` and `User`                  | IS-A, if the model defines `Customer` as a specialized `User`                   | A customer inherits the user contract      |
| `Order` and `OrderItem`                | HAS-A                                                                           | An order contains order items              |
| `PaymentService` and `PaymentGateway`  | HAS-A                                                                           | The service holds a gateway reference      |
| `EmailNotification` and `Notification` | IS-A, if `EmailNotification` implements or extends the notification abstraction | It represents a specific notification type |

    - Notice the qualification in the last two IS-A examples : the relationship must make sense in the actual domain model. Naming alone doesn't establish a valid inheritance relationship.

##  5. The Most Important Question : When Should You Use IS-A vs HAS-A ?
    - This is where we move beyond definitions and start making design decisions.
    - Suppose we're building a payment-processing system.
    - Initially, you support credit card payments. Later, the business asks you to support UPI, net banking and wallets.
    - There are two possible approaches.

    5.1 Approach A : Use inheritance
    - We might model payment types using a common abstraction.
    - Example :
                    abstract class PaymentMethod {
                        abstract void pay(double amount);
                    }

                    class CreditCardPayment extends PaymentMethod {
                        @Override
                        void pay(double amount) {
                            System.out.println("Processing credit card payment");
                        }
                    }

                    class UpiPayment extends PaymentMethod {
                        @Override
                        void pay(double amount) {
                            System.out.println("Processing UPI payment");
                        }
                    }
    - Here :
                - CreditCardPayment IS-A PaymentMethod.
                - UpiPayment IS-A PaymentMethod.
    
    - Both payment types implement the contract defined by the parent abstraction.
    - This is a reasonable use of inheritance because both classes represent different kinds of payment methods.

    5.2 Approach B : Use composition to build the payment service
    - Now suppose the service needs to process payments through whichever payment method is selected.
    - Example :
                class PaymentService {
                private final PaymentMethod paymentMethod;

                PaymentService(PaymentMethod paymentMethod) {
                    this.paymentMethod = paymentMethod;
                }

                void processPayment(double amount) {
                    paymentMethod.pay(amount);
                }
            }

    - The PaymentService has a reference to a PaymentMethod.
    - It does not need to inherit from PaymentMethod, because a payment service is not itself a payment method.
    - Instead, it uses a payment method.
    - We now have two different relationships in the same design :
        1. CreditCardPayment IS-A PaymentMethod.
        2. PaymentService HAS-A PaymentMethod.
    - This combination is fundamental to good object-oriented design.
    - Why is this design useful ?
    - We can supply different implementations without changing the PaymentService class.
    - Example :
                    PaymentService cardService = new PaymentService(new CreditCardPayment());
                    PaymentService upiService = new PaymentService(new UpiPayment());
                    cardService.processPayment(1000);
                    upiService.processPayment(1000);

    - The service delegates the payment operation to the supplied implementation.
    - Key takeaway : Inheritance can define a common type, while composition allows one object to collaborate with different implementations of that type.
    - This distinction is especially important when designing extensible backend services.
    - Note : This is a simplified example. Production payment systems require additional concerns such as transaction handling, idempotency, failure management and secure payment-provider integration.

##  6. Why "Composition Over Inheritance" Is an Important Principle :
    - We've probably encountered the phrase : Prefer composition over inheritance.
    - It does not mean inheritance is bad or should never be used.
    - It means that when behaviour can be reused through object collaboration instead of creating a restrictive inheritance hierarchy, composition is often the more flexible choice. Let's understand why.

    6.1 The problem with excessive inheritance :
    - Suppose we have a class called Vehicle.
    - Example :
                    class Vehicle {
                        void startEngine() {
                            System.out.println("Engine started");
                        }
                    }
    
    - Now consider an electric scooter that does not have a conventional combustion engine.
    - If we force every vehicle to inherit the same engine behaviour, our abstraction may become misleading.
    - As the system grows, we may end up overriding methods unnecessarily or creating complicated inheritance hierarchies.
    - The underlying problem is that we have assumed all vehicles share the same implementation and behaviour.
    - But a shared category does not necessarily imply identical behaviour.

    6.2 A more flexible design :
    - We can represent starting behaviour using a dedicated abstraction.
    - Example :
                interface Startable {
                    void start();
                }

                class PetrolEngine implements Startable {
                    @Override
                    public void start() {
                        System.out.println("Petrol engine started");
                    }
                }

                class ElectricMotor implements Startable {
                    @Override
                    public void start() {
                        System.out.println("Electric motor started");
                    }
                }

                class Vehicle {
                    private final Startable startable;

                    Vehicle(Startable startable) {
                        this.startable = startable;
                    }

                    void start() {
                        startable.start();
                    }
                }
    
    - Now we can configure vehicles with different starting mechanisms.
    - Example :
                Vehicle petrolCar = new Vehicle(new PetrolEngine());
                Vehicle electricVehicle = new Vehicle(new ElectricMotor());
                petrolCar.start();
                electricVehicle.start(); 

    - Here, PetrolEngine and ElectricMotor implement Startable, while Vehicle has a Startable dependency.
    - The vehicle doesn't need to know the internal implementation details of its starting mechanism.
    - This is an example of composition combined with programming to an interface.

    6.3 What have we gained ?
    - Flexibility : We can introduce new starting mechanisms without rewriting Vehicle.
    - Separation of responsibilities: Each class handles a distinct concern.
    - Testability: We can inject a test implementation of Startable.
    - Extensibility: New implementations can be added without creating a new subclass for every possible combination.

    6.4 When is inheritance still appropriate ?
    - Use inheritance when there is a genuine subtype relationship and the subtype can honour the parent type's contract.
    - For example, SavingsAccount may be a subtype of BankAccount if it respects the operations and guarantees defined by BankAccount.
    - Do not introduce inheritance merely to avoid writing a few lines of duplicated code.
    - Interview rule : Ask ourself, "Is this object genuinely a specialized form of the parent type, or does it simply need to use some of the parent's behaviour?"
    - If it is genuinely a subtype, inheritance may be appropriate. If it merely needs functionality, composition is often a better starting point.

##  7. Common Mistakes to Avoid :
    - These are useful distinctions to know before moving into LLD interviews.
    
    Mistake 1 : Assuming every HAS-A relationship is composition
    - A class holding another object's reference does not automatically establish composition.
    - For example, a university may have a department, but the department's lifecycle and ownership rules depend on the domain model.
    - We will distinguish association, aggregation and composition in the next lesson.

    Mistake 2 : Using inheritance solely for code reuse
    - Suppose two unrelated classes both need logging.
    - Creating an inheritance relationship between them just to share a logging method can introduce unnecessary coupling.
    - A dedicated logging component may be a better solution.

    Mistake 3 : Assuming composition eliminates coupling 
    - It does not.
    - In our earlier example, Car depends on Engine.
    - That is still a dependency. Composition can make a design more flexible, but the result depends on the abstractions and responsibilities involved.

    Mistake 4 : Confusing a Java reference with object ownership
    - A field such as : private Engine engine; establishes a reference from one object to another.
    - It does not by itself, tells us who owns the engine, whether the engine can be shared, or how long it should live.
    - Those are separate design decisions.

    Mistake 5 : Assuming every IS-A relationship should use class inheritance
    - Consider :
                    class CreditCardPayment implements PaymentMethod {
                        // ...
                    }

    - If PaymentMethod is an interface, this is still an IS-A relationship in the object-oriented type system.
    - A class does not need to extend another class to participate in an IS-A relationship.

##  8. Interview Framework :
    - When an interviewer asks us to model a system, use this process.
    
    Step 1 : Identify the domain objects.
    - For a library system, these might include Book, Member, Librarian and Loan.

    Step 2 : Ask whether one object is a specialized type of another.
    - For example, if the domain requires specialized member types, you might model StudentMember as a subtype of Member.

    Step 3 : Identify collaboration between objects.
    - A Loan might reference a Book and a Member.

    Step 4 : Determine whether inheritance is justified.
    - Check whether the subtype can honour the parent type's contract without breaking expected behaviour.

    Step 5 : Prefer composition when the relationship represents collaboration.
    - A LibraryService may use a LoanRepository rather than inherit from it.

    Step 6 : Evaluate future changes.
    - These questions help turn basic OOP knowledge into practical design reasoning.
    - Ask :
            - What happens if a new subtype is introduced ?
            - Can implementations be replaced without modifying unrelated classes ?
            - Does a class have too many responsibilities ?
            - Are the relationships justified by the business domain ?

##  📝 OOP Relationships — Revision Notes: IS-A vs HAS-A
    - Our fundamentals are good. The following are the specific concepts that need correction or reinforcement before moving to the coding exercise.

    1. HAS-A, Dependency, Association, Aggregation and Composition Are Not Synonyms
    - Our gap : We used these terms interchangeably when explaining HAS-A.

    - Correct understanding :
                                - HAS-A : Describes a structural relationship in which an object holds a reference to another object.
                                - Association : A relationship between objects.
                                - Aggregation : A whole-part relationship in which the part can exist independently of the whole.
                                - Composition : A whole-part relationship with strong ownership and a dependent lifecycle.
                                - Dependency : One component relies on another to perform its work.
    - Example :
                class PaymentRepository {
                }

                class PaymentService {
                    private final PaymentRepository repository;

                    PaymentService(PaymentRepository repository) {
                        this.repository = repository;
                    }
                }

    - PaymentService HAS-A PaymentRepository reference. This also represents a dependency and an association between the objects.
    - However, this code alone does not establish aggregation or composition.
    - Revision takeaway : Every composition is a whole-part relationship, but not every HAS-A relationship is composition.

    2. A HAS-A Relationship Does Not Automatically Mean Poor Design
    - Our gap: You suggested that a car's behaviour should not depend on the actual engine implementation.
    - The underlying idea is correct, but a car necessarily depends on an engine to perform certain operations. The goal is to manage that dependency appropriately.
    - Less flexible design :
                                class Engine {
                                    void start() {
                                        System.out.println("Engine started");
                                    }
                                }

                                class Car {
                                    private final Engine engine = new Engine();
                                }

    - The Car directly creates a concrete engine implementation.
    - More flexible design :
                                interface Engine {
                                    void start();
                                }

                                class PetrolEngine implements Engine {
                                    public void start() {
                                        System.out.println("Petrol engine started");
                                    }
                                }

                                class Car {
                                    private final Engine engine;

                                    Car(Engine engine) {
                                        this.engine = engine;
                                    }
                                }

    - Now, Car depends on the Engine abstraction and receives its implementation through the constructor.
    - Revision takeaway : The objective is not to eliminate dependencies. It is to manage them through appropriate abstractions.

    3. Inheritance Does Not Automatically Cause Tight Coupling
    - Our gap : We suggested that changes to a parent class might break its subclasses, making inheritance undesirable.
    - This risk exists, but inheritance is not inherently a bad design choice.
    - Example of valid inheritance :
                                        abstract class PaymentMethod {
                                            abstract void pay(double amount);
                                        }

                                        class UpiPayment extends PaymentMethod {
                                            @Override
                                            void pay(double amount) {
                                                System.out.println("Processing UPI payment");
                                            }
                                        }

    - UpiPayment IS-A PaymentMethod. This relationship is appropriate if the abstraction accurately represents the domain and its contract.
    - Problems arise when subclasses depend on inappropriate parent behaviour or cannot honour the parent's contract.
    - Revision takeaway : Avoid incorrect inheritance hierarchies, not inheritance itself.

    4. Composition Over Inheritance Does Not Mean HAS-A Is Always Better
    - Our gap : You understood the principle but focused primarily on avoiding code duplication.
    - The more important consideration is whether the relationship accurately models the domain and supports the required behaviour.
    
        | Situation                                  | Appropriate Starting Point                        |
        |--------------------------------------------|---------------------------------------------------|
        | A dog is an animal                         | Inheritance or an appropriate subtype abstraction |
        | A car has an engine                        | Composition / another suitable object relationship|
        | Two unrelated classes need logging         | A shared logging component or utility             |
        | A payment service uses a payment provider  | Composition and dependency injection              |

    - Revision takeaway : Choose relationships based on domain semantics and design requirements, not merely on code reuse.
    
    5. HAS-A Does Not Guarantee Loose Coupling :
    - Our understanding: Correct, but reinforce the distinction.
    - Consider two implementations : 

    - Implementation A :
                        class PaymentService {
                            private final StripeProvider provider =
                                    new StripeProvider();
                        }

    - Implementation B :
                        interface PaymentProvider {
                            void pay(double amount);
                        }

                        class PaymentService {
                            private final PaymentProvider provider;

                            PaymentService(PaymentProvider provider) {
                                this.provider = provider;
                            }
                        }

    - Both implementations establish a HAS-A relationship.
    - However, Implementation B depends on an abstraction and receives its implementation externally, making it easier to substitute providers and test the service.
    - Revision takeaway :
                            - Composition describes object collaboration.
                            - Abstraction reduces dependence on implementation details.
                            - Dependency injection supplies dependencies from outside.
                            - Coupling describes the degree and nature of dependencies between components.

    - These concepts complement one another but are not interchangeable.

    6. Distinguish a Structural Relationship from Its Implementation Quality
    - Our gap : We described Car extends Engine as incomplete because it lacked an engine reference.
    - The fundamental problem is that the inheritance relationship itself is incorrect.

        class Engine {
        }

        class Car extends Engine {
        }

    - This says a car IS-A engine, which does not accurately model the domain.
    - The appropriate relationship is :
                                            class Car {
                                                private final Engine engine;

                                                Car(Engine engine) {
                                                    this.engine = engine;
                                                }
                                            }

    - Revision takeaway : First determine whether the relationship is correct. Then evaluate whether its implementation is flexible, maintainable and appropriately coupled.


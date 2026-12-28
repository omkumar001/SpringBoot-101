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

---------------------------------------------------------------------------------------------------------
#   Association vs Aggregation vs Composition
---------------------------------------------------------------------------------------------------------
##  Part 1 : The Big Picture
    - In our previous lesson, we established that :
        - IS-A represents a subtype relationship.
        - HAS-A broadly describes an object holding a reference to another object.

    - Now we need to understand a more specific question : When one object references another, what kind of relationship exists between them ?
    - Consider a university system with these classes :
        - University
        - Department
        - Professor
        - Student
        - Course

    - Different relationships exist between these objects.
    - For example :
                    - A university contains departments.
                    - A professor teaches a course.
                    - A student enrolls in a course.
                    - A department employs professors.

    - Although these relationships can all be represented using Java object references, their meanings differ.
    - To model them properly, we need to understand three concepts :

| Relationship | Central Question                                                            |
|--------------|-----------------------------------------------------------------------------|
| Association  | How are these objects related or collaborating?                             |
| Aggregation  | Does one object represent a whole that groups independently existing parts? |
| Composition  | Does one object own parts whose lifecycles are tied to that whole?          |

    - The most important distinction : Association describes a relationship; aggregation and composition describe more specific forms of whole-part association.

##  Part 2 : Association
    2.1 What is Association ?
    - Association is a relationship between two objects in which they are connected or collaborate with one another.
    - Neither object needs to own the other.
    - For example :
                    - A doctor treats a patient.
                    - A professor teaches a student.
                    - A customer places an order.
    
    - These objects interact, but one object's existence does not necessarily depend on the other's existence.

    Real - world example : 
    - Imagine a doctor treating a patient.
    - The doctor exists independently of the patient, and the patient exists independently of the doctor.
    - The relationship describes their interaction, not ownership.
    - In a university system, a professor and a student may have an association through a course they share.

    2.2 Association in Java :
    - Consider this example :
                                class Professor {
                                    private String name;

                                    Professor(String name) {
                                        this.name = name;
                                    }

                                    public String getName() {
                                        return name;
                                    }
                                }

                                class Student {
                                    private String name;

                                    Student(String name) {
                                        this.name = name;
                                    }

                                    public String getName() {
                                        return name;
                                    }
                                }

                                class TeachingAssignment {
                                    private final Professor professor;
                                    private final Student student;

                                    TeachingAssignment(Professor professor, Student student) {
                                        this.professor = professor;
                                        this.student = student;
                                    }

                                    public void displayAssignment() {
                                        System.out.println(
                                            professor.getName() + " teaches " + student.getName()
                                        );
                                    }
                                }
    - Usage :
                Professor professor = new Professor("Anita");
                Student student = new Student("Rahul");
                TeachingAssignment assignment = new TeachingAssignment(professor, student);
                assignment.displayAssignment(); 
    
    - What's happening ?
    - TeachingAssignment holds references to both the Professor and Student objects.
    - It represents a relationship between them.
    - Notice that :
                    - The professor is created independently.
                    - The student is created independently.
                    - The assignment receives references to both.
                    - Creating the assignment does not require it to create either object.

    - This is an example of association.
    - The TeachingAssignment class is a convenient way to represent the relationship explicitly. In another design, the association might instead be represented by a reference on one of the participating classes or by a collection of references.

    2.3 Important distinction : Unidirectional vs bidirectional association
    - An association can be unidirectional or bidirectional.
    A. Unidirectional :
                        class Student {
                            private Professor advisor;
                        }
    
    - The Student knows its advisor, but the Professor does not necessarily maintain a reference to the student.

    B. Bidirectional :
                        class Student {
                            private Professor advisor;
                        }

                        class Professor {
                            private List<Student> advisees;
                        }
    
    - Both objects maintain references to one another.
    - Bidirectional relationships can be useful, but they introduce additional responsibilities : both sides must remain consistent when relationships are created or removed.
    - For example, assigning a professor to a student should not update one side while leaving the other side outdated if both sides are intended to represent the same relationship.
    - Key takeaway : Use bidirectional associations only when the requirements justify them. Maintaining two-way consistency adds complexity.

##  Part 3 : Aggregation
    3.1 What is Aggregation ?
    - Aggregation is a specialized form of association that represents a whole-part relationship in which the parts can exist independently of the whole.
    - Think about a department and its professors.
    - A department groups professors, but a professor can continue to exist even if the department is closed or reorganized.
    - The professor is a part of the department in the organizational sense, but the professor's existence does not depend on that particular department object.

    - Other examples may include :
                                    - A team and its players.
                                    - A project and its independently existing contributors.
                                    - A library and its books, when the library merely catalogs books owned independently.

    - These are domain-dependent examples. The correct classification depends on the lifecycle and ownership rules, not merely on the names of the classes.

    3.2 Aggregation in Java :
    - Java does not have a dedicated aggregation keyword.
    - Aggregation is expressed through ordinary references, just like other associations. Its meaning comes from the domain model and lifecycle semantics.
    - Consider :
                    import java.util.List;

                    class Professor {
                        private final String name;

                        Professor(String name) {
                            this.name = name;
                        }

                        public String getName() {
                            return name;
                        }
                    }

                    class Department {
                        private final String name;
                        private final List<Professor> professors;

                        Department(String name, List<Professor> professors) {
                            this.name = name;
                            this.professors = professors;
                        }

                        public void displayProfessors() {
                            System.out.println("Department: " + name);

                            for (Professor professor : professors) {
                                System.out.println(professor.getName());
                            }
                        }
                    }
    - Usage :
                Professor p1 = new Professor("Anita");
                Professor p2 = new Professor("Vikram");
                Department department = new Department("Computer Science", List.of(p1, p2));
                department.displayProfessors();
    
    3.3 Why can this represent aggregation ?
    - The professors are created independently of the department.
    - The department receives references to them rather than being responsible for creating them.
    - The domain can allow a professor to be reassigned to another department or continue to exist if the department is removed.
    - The code itself does not enforce those lifecycle rules. They are design decisions that must be implemented where necessary.

    3.4 An important Java detail :
    - Consider this declaration : private final List<Professor> professors;
    - The final modifier prevents reassignment of the list reference after construction.
    - It does not make the list immutable, and it does not prevent the professor objects from changing.
    - Also, List.of(p1, p2) creates an unmodifiable list, but that alone does not establish aggregation. The relationship is determined by the domain's ownership and lifecycle rules.
    - Key takeaway : Aggregation is not identified by a special Java syntax. It is identified by the meaning of the whole-part relationship and the independence of the parts.

##  Part 4 : Composition
    4.1 What is Composition ?
    - Composition is a strong whole-part relationship in which a whole owns its parts, and the parts' lifecycles are tied to that whole.
    - Consider an order and its order lines.
    - An order line represents an item within a particular order. If that order is permanently removed from the domain, its order lines generally should not continue to exist as independent order lines belonging to that order.
    - Other examples may include :
                                    - A document and its document sections.
                                    - A house and its structural components in a simplified domain model.
                                    - An order and its order lines.

    - These examples require care. Real-world objects can have more complicated lifecycles than simplified models suggest.
    - For example, an order may be archived rather than deleted, and its order lines may need to be retained for auditing. Composition does not mean the data must be physically erased immediately when an object is removed from memory.

    4.2 Composition in Java :
    - Again, Java has no dedicated composition keyword. We model composition through object references and implement the appropriate ownership and lifecycle rules.
    - Consider :
                    import java.util.ArrayList;
                    import java.util.List;

                    class OrderItem {
                        private final String productName;
                        private final int quantity;

                        OrderItem(String productName, int quantity) {
                            this.productName = productName;
                            this.quantity = quantity;
                        }

                        public void display() {
                            System.out.println(productName + " x " + quantity);
                        }
                    }

                    class Order {
                        private final List<OrderItem> items = new ArrayList<>();

                        public void addItem(String productName, int quantity) {
                            items.add(new OrderItem(productName, quantity));
                        }

                        public void displayOrder() {
                            for (OrderItem item : items) {
                                item.display();
                            }
                        }
                    }

    - Usage : 
                Order order = new Order();
                order.addItem("Keyboard", 1);
                order.addItem("Mouse", 2);
                order.displayOrder();
    
    4.3 Why is this a composition-oriented design ?
    - Notice that Order creates its own OrderItem objects.
    - The items are represented as parts of that order, rather than as independently supplied objects.
    - The order controls how these parts are added, and the model can enforce the rule that order items belong to their order.
    - This makes ownership clearer than simply accepting arbitrary external references.
    - However, creating an object inside another object's method does not, by itself, prove composition. The domain must also establish the whole-part ownership and lifecycle relationship.
    
    4.4 Does composition mean that Java immediately destroys the parts when the whole is deleted ?
    - No. Java uses garbage collection. An object becomes eligible for garbage collection when it is no longer reachable through live references, subject to the runtime's reachability rules.
    - If another object retains a reference to an OrderItem, the item can remain reachable even after the original Order becomes unreachable.
    - Therefore, composition is primarily a domain-design concept. It is not a guarantee of automatic, immediate memory destruction.
    - Key takeaway : Model lifecycle ownership explicitly. Do not assume Java's garbage collector enforces domain-level composition.

##  Part 5 : Association vs Aggregation vs Composition
    - This is the most important section of today's lesson. The three concepts are related, but they express different meanings.

    5.1 Comparison Table :

| Aspect                     | Association                             | Aggregation                              | Composition                                          |
|----------------------------|-----------------------------------------|------------------------------------------|------------------------------------------------------|
| Meaning                    | Objects are related or collaborate      | Whole-part relat. with independent parts | Whole-part relationship with strong ownership        |
| Ownership                  | Not implied                             | Weak or non-exclusive ownership          | Strong ownership                                     |
| Part exist independently?  | Possible, depending on the relationship | Yes                                      | Lifecycle is conceptually tied to the whole          |
| Can parts be shared?       | Yes, if the domain permits              | Yes, if the domain permits               | Part belongs to one owning whole at a time           |
| Who creates the objects?   | Either object or an external component  | Often an external component              | Owning object / dedicated factory under owner. rules |
| Java keyword               | None                                    | None                                     | None                                                 |
| Example                    | Professor teaches student               | Department groups professors             | Order owns order items                               |
| UML representation         | Solid line                              | Hollow diamond at the whole              | Filled diamond at the whole                          |

    - Important : The sharing and creation columns describe common patterns, not universal rules. The lifecycle and ownership semantics are what distinguish aggregation from composition.

    5.2 One Scenario, Three Different Relationships :
    - Imagine a university system.
    
    Scenario A : Association
    - A professor teaches a student.
    - The relationship connects two independently existing objects.
    - Example :
                    class Professor {
                    }

                    class Student {
                        private Professor professor;
                    }
                
    - The student holds a reference to a professor.
    - This reference illustrates an association, assuming the domain models the teaching relationship this way.

    Scenario B : Aggregation
    - A department groups professors.
    - Example :
                    class Department {
                        private final List<Professor> professors;

                        Department(List<Professor> professors) {
                            this.professors = professors;
                        }
                    }

    - The professors can exist independently of the department.
    - The department groups them but does not own their entire lifecycle.

    Scenario C : Composition
    - An order owns its order items.
    - Example :
                class Order {
                    private final List<OrderItem> items = new ArrayList<>();

                    public void addItem(String productName) {
                        items.add(new OrderItem(productName));
                    }
                }

    - The order controls the creation and management of its order items.
    - The domain defines those items as parts of that order rather than independent entities.

    - What should we remember ?
    - The difference is not simply whether a class has a field referencing another class. All three relationships can involve object references.
    - The distinction is the meaning of the relationship, particularly ownership and lifecycle.

##  Part 6 : How to Identify These Relationships in a LLD Interview :
    - Suppose an interviewer asks us to design a Library Management System.
    - We identify these classes :
                                    - Library
                                    - Book
                                    - Member
                                    - Loan

    - How should we determine their relationships ?
    - Use this decision-making framework.

    Step 1 : Identify whether the objects are related
    - Ask : Do these objects interact or maintain a relationship with each other ?
    - For example, a Member borrows a Book.
    - That establishes an association in the domain model.

    Step 2 : Determine whether it is a whole-part relationship
    - Ask : Is one object conceptually a whole that contains or groups the other object ?
    - For example, a library may group books in its catalog.
    - If so, investigate whether the relationship is aggregation or composition.

    Step 3 : Examine ownership
    - Ask : Does the whole own the part, or does it merely reference or group it ?
    - A library catalog may reference book records without owning the books themselves.
    - A book can exist independently of a particular library catalog.
    - This supports an aggregation-style model if the domain treats the catalog as a whole that groups independently existing parts.

    Step 4 : Examine lifecycle independence
    - Ask : Can the part meaningfully exist if the whole is removed ?
    - A Loan is often modelled as an entity with its own identity and lifecycle because it may need to remain available for auditing even after a book is returned.
    - An OrderItem by contrast, is often modelled as a component owned by its order.
    - The exact design depends on the domain requirements.

    Step 5 : Implement the relationship appropriately
    - Once we understand the semantics, decide whether to use :
                                                                - A direct object reference.
                                                                - A collection of references.
                                                                - Constructor injection.
                                                                - Methods that manage the creation and removal of parts.
                                                                - Additional validation to enforce ownership and lifecycle rules.

    - Key principle : Do not choose a relationship solely from the class names. Establish the domain semantics first, then choose the implementation.

##  Part 7 : Common Interview Traps
    Trap 1 : "If a class contains another class as a field, it is composition."
    - Incorrect. A field establishes a reference. It does not automatically establish strong ownership.
    - This could represent association or aggregation, depending on the domain.
    - Example :
                class Department {
                    private Professor professor;
                }

    Trap 2 : "Aggregation and composition are determined by object creation."
    - Incorrect. Creating an object inside a class can support composition, but creation alone does not establish ownership or lifecycle semantics.
    - Similarly, receiving an object through a constructor does not automatically mean aggregation.

    Trap 3 : "If an object is deleted, all referenced objects are automatically deleted."
    - Incorrect. Java uses garbage collection based on reachability. It does not automatically enforce domain-level ownership rules.
    - Composition describes the domain model, not a special garbage-collection mechanism.

    Trap 4 : "Aggregation is always necessary between association and composition."
    - Incorrect. Aggregation is useful when its whole-part semantics communicate something meaningful. In practice, many developers use association and composition explicitly and avoid aggregation when its semantics add little value.
    - For interviews, we should understand all three concepts and explain our modelling choice.

    Trap 5 : "Composition means a part can never be shared."
    - Too absolute. In a conventional composition model, a part belongs to one owning whole at a time. But the object may still be referenced elsewhere, and real systems can have more complicated lifecycle requirements.
    - The central question is whether the part's domain ownership and lifecycle are tied to the whole.

##  Part 8 : Consolidated Revision Notes
    - Keep these points for future revision.

| Concept                    | Core Principle                                                                    |
|----------------------------|-----------------------------------------------------------------------------------|
| Association                | Objects are related or collaborate.                                               |
| Unidirectional association | One object maintains a reference to the other.                                    |
| Bidirectional association  | Both objects maintain references; consistency must be managed.                    |
| Aggregation                | A whole-part relationship where the parts can exist independently of the whole.   |
| Composition                | A whole-part relationship with strong ownership and a dependent domain lifecycle. |
| Java references            | A reference does not establish ownership by itself.                               |
| Garbage collection         | Object reachability is responsible for garbage collection, not domain ownership.  |
| Domain modelling           | Relationship type depends on business semantics and lifecycle requirements.       |
| Shared objects             | A component may use composition with one object and association with another.     |

    - Remember the difference between managing an object and owning its lifecycle.
    - A team can manage its players' membership without owning the players' existence.
    - A department can group professors without controlling their entire lifecycles.
    - An order can own its order items even when the order and its items are archived for auditing.
    - This distinction is central to understanding aggregation versus composition.

##  Part 9 : Key Takeaways for Interviews : 
    1. Aggregation : The whole groups parts that can exist independently. Your Department–Professor implementation demonstrates this.
    2. Composition : The whole has strong ownership of its parts, whose lifecycle depends on the whole according to the domain model. Your Order–OrderItem implementation is a good starting point.
    3. Encapsulation is not the same as composition. A private collection protects access, but domain ownership establishes the relationship.
    4. Creating an object inside another object is evidence, not proof, of composition. Lifecycle and business semantics matter.
    5. Garbage collection and domain lifecycle are different concepts.

---------------------------------------------------------------------------------------------------------
#   Dependency + Coupling + Cohesion
---------------------------------------------------------------------------------------------------------
##  Part 1 : Dependency
    1. What is Dependency ?
    - A dependency exists when one class relies on another class to perform some operation or fulfil its responsibility.
    - In simple terms : If Class A needs Class B to do its work, Class A depends on Class B.
    - Example : OrderService and EmailService
    - Suppose we are building an e-commerce application.
    - Whenever an order is placed, we want to send a confirmation email.
    - Example :
                class EmailService {

                    public void sendEmail(String message) {
                        System.out.println("Sending email : " + message);
                    }
                }

                class OrderService {

                    public void placeOrder() {
                        EmailService emailService = new EmailService();
                        System.out.println("Order placed successfully!");
                        emailService.sendEmail("Your order has been placed.");
                    }
                }
    
    - Here :
                    - OrderService handles order placement.
                    - EmailService handles sending emails.
                    - OrderService uses EmailService to complete its workflow.
    
    - Therefore : OrderService → depends on → EmailService
    - How do we identify a dependency ?
    - Look for situations where one class :
        - Creates an object of another class.
        - Accepts another class as a constructor parameter.
        - Accepts another class as a method parameter.
        - Calls another class's methods.
        - Uses another class to perform its responsibility.

    - A dependency is not necessarily represented by a permanent field.
    - For example :
                    class OrderService {

                        public void sendConfirmation(EmailService emailService) {
                            emailService.sendEmail("Order confirmed!");
                        }
                    }

    - Even though EmailService is not stored as a field, OrderService still depends on it.

    2. Dependency vs Association :
    - This distinction is important because they are related but not interchangeable.

| Association                                           | Dependency                                        |
|-------------------------------------------------------|---------------------------------------------------|
| Represents a structural relationship between objects. | Represents reliance on another component.         |
| Usually represented through object references.        | Can exist without a permanent object reference.   |
| Often persists for the lifetime of the owning object. | Can be temporary, such as a method parameter.     |
| Describes how objects are connected.                  | Describes what a class needs to perform its work. |

    2.1 Example A : Association
    - Example :
                    class Department {
                        private Professor professor;

                        Department(Professor professor) {
                            this.professor = professor;
                        }
                    }
    
    - Department maintains a reference to Professor. This is an association.

    2.2 Example B : Dependency
    - Example :
                    class ReportService {

                        public void generateReport(Printer printer) {
                            printer.print();
                        }
                    }
    
    - ReportService temporarily uses Printer to complete an operation. This is a dependency.
    - Important interview clarification : Association and dependency are not mutually exclusive. A class that maintains an association with another class also depends on that class in the broader sense.

##  Part 2 : Coupling
    1. What is Coupling ?
    - Coupling describes how strongly one class or component is connected to, or depends on, another class or component.
    - In simple terms : Dependency tells us whether a class relies on another class. Coupling tells us how tightly they are connected.
    - Consider this example.

    1.1 Example A : Tightly Coupled Design
    - Example :
                    class CreditCardPayment {

                        public void pay(int amount) {
                            System.out.println("Paid using Credit Card: " + amount);
                        }
                    }

                    class OrderService {

                        private final CreditCardPayment payment = new CreditCardPayment();

                        public void checkout(int amount) {
                            payment.pay(amount);
                        }
                    }

    - What is the problem ?
    - OrderService directly creates and uses CreditCardPayment.
    - Now imagine the business requirement changes :
                                                        - Today : Credit Card payment.
                                                        - Tomorrow : UPI payment.
                                                        - Next month : Net Banking.
                                                        - Later : Wallet payment.

    - We may end up modifying OrderService every time the payment implementation changes.
    - The two classes are tightly coupled.

    1.2 Example B : Loosely Coupled Design
    - Let's introduce an abstraction.
    - Example :
                    interface PaymentMethod {
                        void pay(int amount);
                    }

                    class CreditCardPayment implements PaymentMethod {

                        @Override
                        public void pay(int amount) {
                            System.out.println("Paid using Credit Card: " + amount);
                        }
                    }

                    class UpiPayment implements PaymentMethod {

                        @Override
                        public void pay(int amount) {
                            System.out.println("Paid using UPI: " + amount);
                        }
                    }

                    class OrderService {

                        private final PaymentMethod paymentMethod;

                        OrderService(PaymentMethod paymentMethod) {
                            this.paymentMethod = paymentMethod;
                        }

                        public void checkout(int amount) {
                            paymentMethod.pay(amount);
                        }
                    }

    - Usage :
                public class Main {
                    public static void main(String[] args) {
                        OrderService creditCardOrder = new OrderService(new CreditCardPayment());
                        OrderService upiOrder = new OrderService(new UpiPayment());
                        creditCardOrder.checkout(1000);
                        upiOrder.checkout(2000);
                    }
                }
    
    - Now OrderService depends on the PaymentMethod abstraction rather than a particular payment implementation.
    - What changed ?

| Tightly Coupled                              | Loosely Coupled                              |
|----------------------------------------------|----------------------------------------------|
| Depends directly on concrete implementation. | Depends on an abstraction.                   |
| Creates its own dependency.                  | Receives its dependency from outside.        |
| Difficult to replace implementations.        | Implementations can be replaced more easily. |
| Changes can propagate across classes.        | Changes are better isolated.                 |
| Testing may require real dependencies.       | Dependencies can be mocked or substituted.   |

    - Key concept :
                    - Loose coupling does not mean eliminating dependencies.
                    - It means designing dependencies so that changes in one component have minimal unnecessary impact on other components.
        
    2. How do we reduce Coupling ?
    - There are several techniques.

    A. Program to an Interface :
    - Instead of depending on a concrete implementation : private CreditCardPayment payment;
    - Depend on an abstraction : private PaymentMethod paymentMethod;
    - This allows different implementations to be substituted.

    B. Dependency Injection (DI) :
    - Instead of creating a dependency inside a class.
    - Example :
                class OrderService {
                    private final EmailService emailService = new EmailService();
                }
    
    - Receive it from outside.
    - Example :
                class OrderService {
                    private final EmailService emailService;

                    OrderService(EmailService emailService) {
                        this.emailService = emailService;
                    }
                }

    - The class no longer controls how its dependency is created. This is called Dependency Injection.
    - Common forms of dependency injection :
        1. Constructor Injection — dependency passed through the constructor.
        2. Setter Injection — dependency provided through a setter.
        3. Field Injection — dependency injected directly into a field, commonly through a framework annotation.

    - For Spring Boot applications, constructor injection is generally preferred because it makes required dependencies explicit and supports immutability.
    
    C. Dependency Inversion Principle :
    - This is one of the SOLID principles that we will study separately.
    - For now, understand its central idea : High-level modules should not depend directly on low-level modules. Both should depend on abstractions.
    - For example :
                    - OrderService is a high-level business component.
                    - CreditCardPayment is a lower-level implementation.
                    - PaymentMethod is the abstraction connecting them.

    - We will revisit this in detail under SOLID — Dependency Inversion Principle (DIP).
    
    D. Important : Does using an Interface automatically mean Loose Coupling ?
    - No. Consider :
                        interface PaymentMethod {
                            void pay(int amount);
                        }

                        class OrderService {

                            private final PaymentMethod paymentMethod =
                                    new CreditCardPayment();
                        }

    - Although OrderService declares an interface reference, it still creates a specific implementation internally.
    - This makes replacing or testing the dependency harder.
    - The abstraction helps, but how the dependency is managed also matters.

##  Part 3 : Cohesion
    1. What is Cohesion ?
    - Cohesion describes how closely related the responsibilities and functionality are within a single class or module.
    - In simple terms : A class should contain things that belong together and contribute to one well-defined responsibility.
    - Let's understand this with an example.

    2. Example A : Low Cohesion
    - Imagine we create one class that handles everything related to an order.
    - Example :
                    class OrderService {

                        public void placeOrder() {
                            System.out.println("Placing order...");
                        }

                        public void calculateTotal() {
                            System.out.println("Calculating order total...");
                        }

                        public void sendEmail() {
                            System.out.println("Sending confirmation email...");
                        }

                        public void generateInvoice() {
                            System.out.println("Generating invoice...");
                        }

                        public void saveToDatabase() {
                            System.out.println("Saving order to database...");
                        }
                    }
    
    - What is wrong here ?
    - The class has several unrelated responsibilities :
                                                        - Order placement.
                                                        - Price calculation.
                                                        - Email communication.
                                                        - Invoice generation.
                                                        - Database persistence.
    
    - Changes to email functionality, invoice generation, or database persistence may all require modifying OrderService.
    - This class has low cohesion.

    3. Example B : High Cohesion
    - We can separate the responsibilities into focused classes.
    - Example :
                class OrderService {
                    public void placeOrder() {
                        System.out.println("Placing order ...");
                    }
                }

                class PricingService {
                    public void calculateTotal() {
                        System.out.println("Calculating order total...");
                    }
                }

                class EmailService {
                    public void sendEmail() {
                        System.out.println("Sending confirmation email...");
                    }
                }

                class InvoiceService {
                    public void generateInvoice() {
                        System.out.println("Generating invoice...");
                    }
                }

                class OrderRepository {
                    public void saveOrder() {
                        System.out.println("Saving order to database...");
                    }
                }
    
    - Now each class has a focused responsibility.
    
        | Class             | Responsibility                     |
        |-------------------|------------------------------------|
        | `OrderService`    | Order-related business operations  |
        | `PricingService`  | Price calculations                 |
        | `EmailService`    | Email communication                |
        | `InvoiceService`  | Invoice generation                 |
        | `OrderRepository` | Order persistence                  |

    - This improves cohesion.
    - Important : High cohesion does not mean every class should have only one method. A class can have multiple methods as long as they contribute to a closely related responsibility.
    - For example, OrderService can have :
                                            - placeOrder()
                                            - cancelOrder()
                                            - updateOrder()
                                            - getOrderDetails()
    
    - These methods are all related to order management.

    4. How are Coupling and Cohesion Related ?
    - This is one of the most important interview questions.
    - A well-designed system generally aims for :
        - Low Coupling : Minimize unnecessary dependencies between classes.
        - High Cohesion : Keep related responsibilities together within classes.
    
    - Consider this comparison :

| Design Characteristic         | Impact                                                          |
|-------------------------------|-----------------------------------------------------------------|
| Low coupling + High cohesion  | Desirable design                                                |
| High coupling + Low cohesion  | Difficult to maintain and extend                                |
| High coupling + High cohesion | Focused classes, but strongly interconnected                    |
| Low coupling + Low cohesion   | Classes are independent but may have scattered responsibilities |

    - Remember this distinction :

| Concept     | Focus                  | Key Question                                                 |
|-------------|------------------------|--------------------------------------------------------------|
| Dependency  | Reliance               | Does Class A need Class B?                                   |
| Coupling    | Interconnection        | How tightly is Class A connected to Class B?                 |
| Cohesion    | Internal responsibility| How closely related are the responsibilities inside Class A? |

##  Part 4 : Applying All Three Concepts Together
    - Let's connect these concepts using a backend-oriented example.
    - Imagine an e-commerce application with the following classes :
    - Example :
                 OrderController
                       |
                       ▼
                  OrderService
                  /     |     \
                 ▼      ▼      ▼
          PaymentService EmailService OrderRepository
                 |
                 ▼
             PaymentMethod
              /        \
             ▼          ▼
       UpiPayment  CardPayment

    - Consider the design :

    A. Dependency
    - OrderService depends on :
                                - PaymentService
                                - EmailService
                                - OrderRepository
    
    - These components help it perform its business operations.

    B. Coupling
    - If OrderService directly creates concrete payment implementations, it becomes tightly coupled to them.
    - If it depends on abstractions and receives dependencies through constructor injection, it becomes easier to extend and test.

    C. Cohesion
    - Each component has a focused responsibility :
                                                    - OrderService : Order business operations.
                                                    - PaymentService : Payment processing.
                                                    - EmailService : Email communication.
                                                    - OrderRepository : Data persistence.
    
    - This is the kind of design thinking expected in LLD and backend interviews.

##  Part 5 : Common Interview Traps
    - Make sure we understand these distinctions.

| Statement                                                        | Correct?       | Explanation                                                                             |
|------------------------------------------------------------------|----------------|-----------------------------------------------------------------------------------------|
| Every dependency is an association.                              | No             | A temporary method parameter can create a dependency without a persistent association.  |
| Every association creates a form of dependency.                  | Generally yes  | A class relying on another through a structural relationship depends on it.             |
| Using interfaces guarantees loose coupling.                      | No             | Dependency creation and management also matter.                                         |
| Dependency Injection and Dependency Inversion are the same.      | No             | DI is a technique; DIP is a design principle.                                           |
| High cohesion means fewer methods.                               | No             | It means closely related responsibilities.                                              |
| Low coupling means no dependencies.                              | No             | It means minimal unnecessary interconnection.                                           |
| Constructor injection always guarantees good design.             | No             | Improves dependency management, Poor abstractions & excess responsibilities can remain. |
| A class with many dependencies is automatically badly designed.  | No             | It can be a warning sign, but the actual responsibilities and relationships matter.     |


##  Things to Remember :
    1. DI vs DIP :
    - Our understanding is correct, but let's sharpen the terminology.

| Dependency Injection                     | Dependency Inversion Principle                           |
|------------------------------------------|----------------------------------------------------------|
| Technique/pattern for supplying depende. | A SOLID design principle.                                |
| Focuses on how dependencies are provided.| Focuses on how dependencies are structured.              |
| Constructor, setter, or field injection. | High-level and low-level modules depend on abstractions. |

    - A more precise definition of DIP:
        1. High-level modules should not depend directly on low-level modules. Both should depend on abstractions.
        2. Abstractions should not depend on details. Details should depend on abstractions.
    
    - Remember : DI is one way to implement a design that follows DIP. DI alone does not guarantee DIP.

    2. Does an Interface Always Reduce Coupling ?
    - Consider :
                    interface Database {
                        void save(String data);
                    }

                    class MySQLDatabase implements Database {
                        public void save(String data) {
                            System.out.println("Saving to MySQL");
                        }
                    }

                    class UserService {

                        private final Database database = new MySQLDatabase();

                        public void registerUser(String user) {
                            database.save(user);
                        }
                    }

    - An interface exists, but UserService directly creates MySQLDatabase.
    - Therefore, changing the database implementation still requires modifying UserService.
    - The better implementation is constructor injection :
                                                            class UserService {

                                                                private final Database database;

                                                                UserService(Database database) {
                                                                    this.database = database;
                                                                }
                                                            }

    - Key takeaway : An abstraction provides flexibility, but dependency management determines how effectively that flexibility is used.

    3. Can 15 Methods Have High Cohesion ?
    - Each of them have a separate responsibility.
    - High cohesion does not mean every method has a separate responsibility.
    - It means methods contribute to a common, well-defined responsibility.
    - For example, an OrderService could have 15 methods :
                                                            - placeOrder()
                                                            - cancelOrder()
                                                            - updateOrder()
                                                            - getOrderDetails()
                                                            - validateOrder()
                                                            - calculateOrderTotal()
    - And other related order-management operations.
    - It can still have high cohesion.
    - The key question is : Do these methods belong together because they serve the same responsibility ?

    4. Consolidated Revision Notes :
    - These are the points worth retaining before moving forward.

| Concept         | Remember                                                   |
|------------------|-----------------------------------------------------------|
| Dependency       | A class relies on another component to perform its work.  |
| Association      | A structural relationship between objects.                |
| Coupling         | Degree of interconnection between components.             |
| Loose coupling   | Minimize unnecessary dependence on implementation details.|
| Cohesion         | How closely related are the component responsibilities.   |
| DI               | Technique for supplying dependencies from outside.        |
| DIP              | High- and low-level modules depend on abstractions.       |

---------------------------------------------------------------------------------------------------------
#   SOLID Principles — 01. Single Responsibility Principle (SRP)
---------------------------------------------------------------------------------------------------------
##  About :
    - SRP is the first principle and one of the most important concepts for designing maintainable backend services.

##  Part 1 : Understanding SRP
    1. What is the Single Responsibility Principle ?
    - SRP states : A class should have only one reason to change.
    - This is the definition popularized by Robert C. Martin. Let's understand what it actually means.
    - Imagine we have an Employee class :
                                            class Employee {

                                                    public void calculateSalary() {
                                                        System.out.println("Calculating salary...");
                                                    }

                                                    public void saveToDatabase() {
                                                        System.out.println("Saving employee to database...");
                                                    }

                                                    public void generateReport() {
                                                        System.out.println("Generating employee report...");
                                                    }

                                                    public void sendEmail() {
                                                        System.out.println("Sending employee email...");
                                                    }
                                                }

    - At first glance, this class works.
    - But consider the reasons why this class might need to change :
                                                                        1. Salary calculation rules change.
                                                                        2. Database technology changes.
                                                                        3. Report formatting requirements change.
                                                                        4. Email notification requirements change.
    
    - We have four different reasons to modify the same class. This is a violation of SRP.
    - The problem is not the number of methods. The problem is the number of independent reasons for change.

    2. How do we apply SRP ?
    - We separate responsibilities into focused classes.
    - Example :
                    class Employee {
                        private final String name;
                        private final double salary;

                        Employee(String name, double salary) {
                            this.name = name;
                            this.salary = salary;
                        }

                        public String getName() {
                            return name;
                        }

                        public double getSalary() {
                            return salary;
                        }
                    }

                    class SalaryCalculator {

                        public double calculateSalary(Employee employee) {
                            return employee.getSalary();
                        }
                    }

                    class EmployeeRepository {

                        public void save(Employee employee) {
                            System.out.println("Saving employee to database...");
                        }
                    }

                    class EmployeeReportGenerator {

                        public void generate(Employee employee) {
                            System.out.println("Generating report for " + employee.getName());
                        }
                    }

                    class EmployeeNotificationService {

                        public void sendEmail(Employee employee) {
                            System.out.println("Sending email to " + employee.getName());
                        }
                    }

    - Now each class has a focused responsibility.

        | Class                      | Responsibility            | Reason to Change                     |
        |----------------------------|---------------------------|--------------------------------------|
        | Employee                   | Emp. data & domain state  | Employee model changes               |
        | SalaryCalculator           | Salary calculation        | Salary rules change                  |
        | EmployeeRepository         | Employee persistence      | Persistence requirements change      |
        | EmployeeReportGenerator    | Report generation         | Report format changes                |
        | EmployeeNotificationService| Notifications             | Notification requirements change     |
    
    - Notice that we have not eliminated dependencies. We have organized responsibilities so that changes are more localized.

    3. What exactly is a Responsibility ?
    - This is where many developers misunderstand SRP.
    - A responsibility is not necessarily one method or one operation.
    - A responsibility represents a coherent set of related activities that belong together and are driven by a common reason for change.
    - For example :
                    class OrderService {

                        public void placeOrder() {
                            // ...
                        }

                        public void cancelOrder() {
                            // ...
                        }

                        public void updateOrder() {
                            // ...
                        }

                        public void validateOrder() {
                            // ...
                        }
                    }
    
    - Does this violate SRP because it has four methods ?
    - No. All four methods are related to order management. They may reasonably belong to the same class.
    - However, consider adding :
                                    public void sendEmail() {
                                        // ...
                                    }

                                    public void generateInvoicePdf() {
                                        // ...
                                    }

                                    public void saveToDatabase() {
                                        // ...
                                    }
    
    - Now the class is taking on additional responsibilities that may change independently.
    - The important question is : Do these operations belong to the same responsibility, or do they represent separate reasons for change ?

##  Part 2 : SRP in Backend Development

    1. Real-world example : User Registration
    - Consider a Spring Boot-style backend workflow.
    - When a user registers :
                                1. Validate the registration details.
                                2. Hash the password.
                                3. Save the user to the database.
                                4. Generate an authentication token.
                                5. Send a welcome email.
    
    - A common beginner implementation puts everything into UserService.
    - Bad design — Multiple responsibilities
    - Example :
                class UserService {

                    public void registerUser(String username, String password) {

                        // Validation
                        if (username == null || username.isBlank()) {
                            throw new IllegalArgumentException("Invalid username");
                        }

                        // Password hashing
                        System.out.println("Hashing password...");

                        // Database persistence
                        System.out.println("Saving user...");

                        // Token generation
                        System.out.println("Generating JWT...");

                        // Email notification
                        System.out.println("Sending welcome email...");
                    }
                }
    
    - What are the potential problems ?
        - Security requirements change → modify UserService.
        - Database implementation changes → modify UserService.
        - Email provider changes → modify UserService.
        - Validation rules change → modify UserService.
        - Token generation rules change → modify UserService.
    
    - This creates multiple reasons for change.
    - Better design — Focused responsibilities
    - Example :
                class UserValidator {
                    public void validate(String username) {
                        if (username == null || username.isBlank()) {
                            throw new IllegalArgumentException("Invalid username");
                        }
                    }
                }

                class PasswordService {
                    public String hashPassword(String password) {
                        System.out.println("Hashing password...");
                        return "hashed-" + password;
                    }
                }

                class UserRepository {
                    public void save(String username, String password) {
                        System.out.println("Saving user...");
                    }
                }

                class TokenService {
                    public String generateToken(String username) {
                        System.out.println("Generating JWT...");
                        return "sample-token";
                    }
                }

                class EmailService {
                    public void sendWelcomeEmail(String username) {
                        System.out.println("Sending welcome email...");
                    }
                }

    - Now UserService coordinates the workflow :
                                                    class UserService {

                                                        private final UserValidator validator;
                                                        private final PasswordService passwordService;
                                                        private final UserRepository repository;
                                                        private final TokenService tokenService;
                                                        private final EmailService emailService;

                                                        UserService(UserValidator validator, PasswordService passwordService, UserRepository repository, TokenService tokenService, EmailService emailService ) {
                                                            this.validator = validator;
                                                            this.passwordService = passwordService;
                                                            this.repository = repository;
                                                            this.tokenService = tokenService;
                                                            this.emailService = emailService;
                                                        }

                                                        public void registerUser(String username, String password) {

                                                            validator.validate(username);
                                                            String hashedPassword = passwordService.hashPassword(password);
                                                            repository.save(username, hashedPassword);
                                                            String token = tokenService.generateToken(username);
                                                            emailService.sendWelcomeEmail(username);
                                                        }
                                                    }
    
    - Why does UserService still follow SRP ?
    - This is an important point. UserService has several dependencies and performs several steps.
    - But its responsibility is : Orchestrating the user registration use case.
    - Its responsibility is not implementing password hashing, persistence, token generation, or email delivery.
    - If the internal email implementation changes, EmailService can absorb that change without requiring the registration workflow to know the details.
    - If the registration workflow itself changes, UserService may legitimately change.
    - That is a coherent reason for change.

    2. SRP does not mean creating a class for every method :
    - This is one of the biggest design mistakes when developers first learn SOLID.
    - Imagine :
                class OrderValidator {
                    public void validateOrder() {}
                }

                class OrderPlacer {
                    public void placeOrder() {}
                }

                class OrderCanceller {
                    public void cancelOrder() {}
                }

                class OrderUpdater {
                    public void updateOrder() {}
                }

    - Is this necessarily better than having an OrderService ?
    - No. We may have created unnecessary classes and increased the complexity of coordinating them.
    - SRP is not about maximizing the number of classes.
    - It is about grouping related behavior and separating independently changing responsibilities.
    - A good design balances :
                                - Clear responsibilities.
                                - Manageable dependencies.
                                - Appropriate abstractions.
                                - Avoidance of unnecessary fragmentation.
    
##  Part 3: How SRP relates to Coupling and Cohesion
    - We have just completed Dependency, Coupling, and Cohesion. SRP builds directly on those concepts.
    
| Concept             | Relationship with SRP                                                           |
|---------------------|---------------------------------------------------------------------------------|
| SRP                 | Each class should have one coherent responsibility.                             |
| Cohesion            | SRP helps achieve high cohesion within a class.                                 |
| Coupling            | Separating responsibilities can reduce unnecessary coupling between components. |
| Dependency Injection| Helps manage dependencies between the separated components.                     |

    - Consider :
                   UserService
                       |
          ┌────────────┼────────────┐
          ▼            ▼            ▼
    PasswordService UserRepository EmailService

    - UserService coordinates the workflow, while each supporting class handles a focused responsibility.
    - Important : SRP does not automatically guarantee low coupling. We can have several classes following SRP that are still tightly coupled to each other.

##  Part 4 : SDE-2 Interview Concepts and Traps
    1. The meaning of "One Reason to Change" :
    - This is the most important interview concept.
    - Let's take an example : 
                                class PaymentService {

                                    public void processPayment() {
                                        // Payment processing
                                    }

                                    public void refundPayment() {
                                        // Refund processing
                                    }

                                    public void validatePayment() {
                                        // Payment validation
                                    }

                                    public void generatePaymentReceipt() {
                                        // Receipt generation
                                    }
                                }
    
    - Does this violate SRP ?
    - Not necessarily. Payment processing, refunding, and validation can all belong to a coherent payment responsibility.
    - However, receipt generation might be separated if receipt formatting and delivery evolve independently from payment processing.
    - The decision depends on business boundaries and reasons for change, not simply method names.

    2. Common interview traps :

| Statement                                              | Correct Interpretation   |
|--------------------------------------------------------|--------------------------|
| A class should have only one method.                   | Incorrect.               |
| A class with many methods violates SRP.                | Incorrect.               |
| A class should have one reason to change.              | Correct.                 |
| SRP means every method needs a separate class.         | Incorrect.               |
| Service can coord. with multiple comp. & follow SRP.   | Correct.                 |
| SRP always guarantees loose coupling.                  | Incorrect.               |
| Improves maintainability by separ. indep. responsi.    | Correct.                 |

    3. When should we split a class ?
    - Use this checklist during LLD interviews and code reviews :
        1. Does the class handle multiple business capabilities ?
        2. Do different stakeholders or requirements cause changes to different parts of the class ?
        3. Can one responsibility change without affecting the others ?
        4. Are unrelated dependencies accumulating in the class ?
        5. Can the responsibilities be separated without introducing unnecessary complexity?

    - If several answers are yes, consider splitting the class.

##  Consolidated SRP Revision Notes :
    - These are the concepts we should retain for interviews.

| Concept                   | Key Takeaway                                                   |
|---------------------------|----------------------------------------------------------------|
| SRP definition            | One reason to change                                           |
| Responsibility            | A coherent set of related activities                           |
| Class with mult. methods  | Can follow SRP                                                 |
| Class with multiple dep.  | Can follow SRP                                                 |
| God class                 | Often has multiple independent responsibilities                |
| Excessive class splitting | Can create unnecessary complexity                              |
| Orchestrator class        | Can coordinate multiple focused components                     |
| SRP and cohesion          | SRP encourages high cohesion                                   |
| SRP and coupling          | Can reduce unnecessary coupling, but doesn't guarantee it      |
| Microservices             | Apply boundaries at service level without over-splitting       |


---------------------------------------------------------------------------------------------------------
# SOLID Principles - 02. Open/Closed Principle (OCP)
---------------------------------------------------------------------------------------------------------
##  About :
    - The Open/Closed Principle states : Software entities (classes, modules, functions, etc.) should be open for extension but closed for modification.
    - Let's understand both parts.
    A. Open for extension :
       - Our existing system should allow you to introduce new functionality.
       - For example, suppose your application supports :
            - Credit Card payments
            - UPI payments
       - Tomorrow, the business introduces :
            - PayPal
            - Apple Pay
            - Google Pay
       - We should be able to add these new payment methods without rewriting the existing payment processing logic.
    
    B. Closed for modification :
       - When introducing a new feature, you should ideally avoid modifying stable, already-tested code.
       - This doesn't mean existing code can never change.
       - It means the design should minimize changes to existing components when adding new variations of functionality.
       - Important : OCP is about designing extension points that accommodate foreseeable changes without repeatedly modifying the same central logic.

##  Part 1 : Understanding OCP through a Java example
    - Let's take a payment processing application.
    - Problem : Design that violates OCP
    - Imagine the following implementation :
                                                class PaymentService {

                                                    public void processPayment(String paymentType, double amount) {

                                                        if (paymentType.equals("CREDIT_CARD")) {
                                                            System.out.println("Processing credit card payment: " + amount);
                                                        }
                                                        else if (paymentType.equals("UPI")) {
                                                            System.out.println("Processing UPI payment: " + amount);
                                                        }
                                                    }
                                                }
    
    - Currently, this supports two payment methods.
    - Now the business introduces PayPal.
    - We modify the existing class :
                                        else if (paymentType.equals("PAYPAL")) {
                                            System.out.println("Processing PayPal payment: " + amount);
                                        }
    
    - Later, Apple Pay is introduced.
    - We modify the same class again.
    - What's wrong here ?
    - Every new payment method requires modifying PaymentService.
    - As payment options grows : 
        - The conditional logic becomes larger.
        - The class accumulates more responsibilities.
        - Existing payment processing logic becomes increasingly difficult to maintain.
        - Every modification introduces regression risk.

    - Current architecture : 
                                    PaymentService
                                         |
                            if / else-if / else conditions
                                         |

        Credit Card                     UPI                     PayPal

    - New payment type = modify PaymentService
    - This is the design problem OCP helps us solve.

##  Part 2 : Applying OCP using abstraction and polymorphism
    - Instead of making PaymentService understand every payment method, introduce an interface.
    - Step 1 : Define a common abstraction
    - Example :    
                interface PaymentMethod {
                    void pay(double amount);
                }
    - This defines a contract that every payment implementation must follow.
    - Step 2 : Implement different payment methods
    - Example : 
                    class CreditCardPayment implements PaymentMethod {
                        @Override
                        public void pay(double amount) {
                            System.out.println("Credit card payment: " + amount);
                        }
                    }

                    class UpiPayment implements PaymentMethod {
                        @Override
                        public void pay(double amount) {
                            System.out.println("UPI payment: " + amount);
                        }
                    }

                    class PayPalPayment implements PaymentMethod {
                        @Override
                        public void pay(double amount) {
                            System.out.println("PayPal payment: " + amount);
                        }
                    }
    
    - Each class implements its own payment logic.
    - Step 3 : Create an extensible PaymentService
    - Example : 
                class PaymentService {
                    public void processPayment(
                        PaymentMethod paymentMethod,
                        double amount
                    ) {
                        paymentMethod.pay(amount);
                    }
                }
    
    - Notice something important.
    - PaymentService doesn't know whether the implementation is :
        - CreditCardPayment
        - UpiPayment
        - PayPalPayment
    - It only knows about the PaymentMethod abstraction.
    - Step 4 : Execute the application
    - Example : 
                    public class Main {
                        public static void main(String[] args) {
                            PaymentService paymentService = new PaymentService();

                            PaymentMethod creditCard = new CreditCardPayment();
                            PaymentMethod upi = new UpiPayment();
                            PaymentMethod paypal = new PayPalPayment();

                            paymentService.processPayment(creditCard, 5000);
                            paymentService.processPayment(upi, 2000);
                            paymentService.processPayment(paypal, 3000);
                        }
                    }
    
    - We introduced PayPal by creating a new implementation.
    - We didn't have to modify PaymentService.
    - Improved architecture : 
                                        PaymentService
                                             |
                                    Depends on PaymentMethod
                                             |
                                   PaymentMethod (interface)
                                             |
        CreditCardPayment                UpiPayment                   PayPalPayment

    - New implementation : extend without modifying PaymentService

##  Part 3 : The core concepts behind OCP
    - There are four concepts we should understand clearly.
    A. Abstraction : 
    - An abstraction defines what a component should do without forcing consumers to know how it does it.
    - Example : 
                interface PaymentMethod {
                    void pay(double amount);
                }

    - PaymentService depends on this contract rather than concrete payment classes.

    B. Polymorphism :
    - Different implementations can be used through the same abstraction.
    - Example : 
                    PaymentMethod payment = new CreditCardPayment();
                    payment.pay(5000);
                    payment = new UpiPayment();
                    payment.pay(5000);

    - The same method call produces different implementation behaviour.

    C. Composition : 
    - A class can receive another object as a dependency and delegate work to it.
    - Example : 
                    class PaymentService {
                        private final PaymentMethod paymentMethod;

                        PaymentService(PaymentMethod paymentMethod) {
                            this.paymentMethod = paymentMethod;
                        }

                        public void processPayment(double amount) {
                            paymentMethod.pay(amount);
                        }
                    }
    
    D. Dependency Injection :
    - Instead of creating concrete payment implementations inside PaymentService, supply the implementation from outside.
    - This makes it easier to introduce new implementations.
    - Important distinction : Interfaces, polymorphism, composition and dependency injection are common techniques for implementing OCP. None of them automatically guarantees OCP.
    - For example, if you create an interface but still add a new if-else condition inside PaymentService for every implementation, your design may still violate OCP.

##  Part 4 : OCP in real-world backend applications
    - Consider an e-commerce backend.

        | **Backend Requirement**            | **Possible OCP Extension Point** |
        |------------------------------------|----------------------------------|
        | Multiple payment providers         | `PaymentMethod`                  |
        | Multiple notification channels     | `Notification`                   |
        | Different discount strategies      | `DiscountStrategy`               |
        | Different shipping providers       | `ShippingStrategy`               |
        | Different authentication providers | `AuthenticationProvider`         |
        | Different file storage providers   | `FileStorage`                    |

    - Example : Discount calculation.
    - Today :
                - Flat discount
                - Percentage discount
    - Tomorrow :
                - Festival discount
                - Membership discount
                - Coupon discount

    - Instead of expanding a large conditional block in DiscountService, you could introduce a DiscountStrategy abstraction and add new implementations.

##  Common SDE-2 interview traps :
    - These are particularly important.
    Trap 1 : Does OCP mean we should never modify existing code ?
        - No. Existing code may need modification when requirements genuinely change.
        - OCP encourages stable extension points so that adding new variations doesn't repeatedly require changes to stable components.

    Trap 2 : Does every class need an interface ?
        - No, Introducing interfaces everywhere creates unnecessary abstraction and complexity.
        - Use abstractions where multiple implementations or foreseeable variation justify them.

    Trap 3 : Does using an interface automatically satisfy OCP ?
        - No, The overall design matters. If the consumer still needs modification for every new implementation, the abstraction isn't achieving its purpose.

    Trap 4 : Is OCP the same as SRP ?
        - No.

        | **SRP**                           | **OCP**                                      |
        |-----------------------------------|----------------------------------------------|
        | One coherent responsibility       | Open for extension, closed for modification  |
        | Focuses on reasons to change      | Focuses on accommodating new behaviour       |
        | Encourages high cohesion          | Encourages extensible design                 |
    
    Trap 5 : Is an if-else statement always an OCP violation ?
        - No, conditional logic is perfectly reasonable when the number of cases is small, stable and not expected to grow.
        - OCP is not an instruction to eliminate every conditional statement.

##  Important SDE-2 concepts and traps :
    A. OCP doesn't eliminate all modifications
        - Suppose the payment processing contract changes from : void pay(double amount); to: void pay(double amount, Currency currency);
        We may need to modify the interface and its implementations.
        - That's legitimate because the contract itself changed.
        - OCP doesn't promise that software will never need modification.

    B. Don't over-engineer
        - Imagine a requirement that will always support exactly two fixed order statuses : PENDING and COMPLETED.
        - Introducing an interface, multiple strategies, factories and registries just to handle those two statuses may be unnecessary.
        - Choose extension points based on actual or reasonably foreseeable variation.

    C. OCP and Strategy Pattern are related but different
        - OCP is a design principle.
        - Strategy is a design pattern.
        - Strategy can help achieve OCP by encapsulating interchangeable algorithms.
        - They are not interchangeable terms.
    
    D. OCP and DIP are related but different
        - OCP focuses on extensibility without modifying stable code.
        - DIP focuses on depending on abstractions rather than concrete implementations.
        - Our payment example uses both principles.
        


    






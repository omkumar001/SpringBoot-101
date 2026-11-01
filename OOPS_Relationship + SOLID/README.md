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


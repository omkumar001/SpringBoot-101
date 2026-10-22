## Concepts to Understand : 
    - Class vs object
    - Object creation using `new`
    - Reference variable vs object
    - Instance variables and methods
    - Separate objects and shared references

---------------------------------------------------------------------------------------------------
## Class
    - A class is a user-defined type that describes the state and behavior that its objects can have.
        @ State: Data stored in fields (variables), such as company, role and status.
        @ Behavior: Operations defined through methods, such as apply() or updateStatus().

    - For example, in a job application system, every application may have a company, a role and an application status. A JobApplication class defines this common structure and behavior.

---------------------------------------------------------------------------------------------------
## 2. What is an object?
    - An object is an instance of a class, created at runtime.

### 2.1 Pointers To Remember : 
    - Class: Defines the fields and behavior of a type.
    - Object: An instance of a class.
    - Reference variable: A variable that holds a reference to an object.
    - new: Creates an object and returns its reference.
    - Instance fields: Belong to each object and hold its state.
    - Reference assignment: Copies a reference, not the object itself.
    - Independent objects: Each object has its own instance fields.

---------------------------------------------------------------------------------------------------
## 3. What is a constructor?
    - A constructor is a special member of a class used to initialize an object when it is created.
    - When you create an object using new, Java invokes the appropriate constructor to initialize it.

### 3.1 Key concepts for our revision notes
    - A constructor has the same name as the class.
    - A constructor has no return type, not even void.
    - Constructors initialize the object's state.
    - Constructors can be overloaded with different parameter lists.
    - Constructors are not inherited by subclasses. **
    - If you declare no constructor, Java provides a default no-argument constructor.
    - If you declare any constructor yourself, Java no longer provides that implicit default constructor.

### 3.2 Types of constructors
    A. No-argument constructor : A constructor with no parameters. The object is initialized with the values defined by the constructor.
    B. Parameterized constructor : A constructor that accepts parameters to initialize the object with supplied values.
    C. (Important) this keyword : this refers to the current object whose constructor or instance method is executing.
    D. The no-argument constructor uses this(...) to invoke the parameterized constructor. This avoids duplicating initialization logic.E. Note: A call to this(...) must be the first statement in a constructor.
    F. Java supplies an implicit default constructor only when the class declares no constructor.

### 3.3 Important interview concepts to remember
    - this() invokes another constructor in the same class and must be its first statement.
    - this.field refers to the current object's instance field.
    - Constructor overloading is an example of compile-time polymorphism.
    - Constructors are not inherited or overridden.
    - Java provides an implicit no-argument constructor only if you declare no constructors yourself.

---------------------------------------------------------------------------------------------------

# OOPS Concepts : Encapsulation and Access Modifiers

---------------------------------------------------------------------------------------------------
## 4. What is encapsulation?
    - Encapsulation is the process of bundling data and the methods that operate on that data within a class, while controlling access to the internal state of an object.
    - For example, in our SDE2Application class, company, role and status represent an application's state. If these fields are directly accessible, any code can modify them without validation. This allows the object to enter an invalid state. 
    - Encapsulation helps prevent this by restricting direct access to fields and providing controlled methods to read or modify them. 
    - Any code that can access the field can directly assign a value.
    - In production code, an enum is generally preferable to status strings, and null should also be handled deliberately.

### 4.1 Key points to write in your notes
    - Encapsulation bundles data and behavior inside a class.
    - It restricts direct access to an object's internal state.
    - private is commonly used to protect instance fields.
    - public methods provide controlled access to the fields.
    - Validation can be performed before changing internal state.
    - Encapsulation helps maintain data integrity, reduce coupling and simplify future changes.

------------------------------------------------------------------------------------------------------
## 5. Java access modifiers
    - Access modifiers control where classes, fields, constructors and methods can be accessed.

| Modifier              | Same Class | Same Package | Subclass Outside Package | Other Packages |
|-----------------------|------------|--------------|---------------------------|---------------|
| `private`             | Yes        | No           | No*                      | No             |
|  Default              | Yes        | Yes          | No**                     | No             |
| `protected`           | Yes        | Yes          | Yes**                    | No**           |
| `public`              | Yes        | Yes          | Yes                      | Yes            |

    - private: accessible only within the declaring class.
    - Default: when no modifier is specified, accessible within the same package.
    - protected: accessible within the same package and through inheritance in subclasses, subject to Java's access rules.
    - public: accessible wherever the declaring type is accessible.

        - Private members are not directly accessible from subclasses.
        - Protected access from a subclass in another package has additional restrictions. (package-private access does not extend across packages.)

### 5.1 Applying encapsulation to actual Backend Usecase :
    - For the e-commerce backend, encapsulation will help protect business state such as :
    - Product price and inventory quantity
    - Cart items and quantities
    - Order status and payment status
    - Discount rules and eligibility

        - For example, inventory should not be reduced by arbitrary external assignments. A method such as reduceStock(int quantity) can validate the quantity and available stock before changing the value.
        - This becomes especially important when you later add service layers, REST APIs and database persistence.

### Note :
    - Avoid repeated string comparisons : As we advance in Java, consider using an enum for fixed status values.
    - An enum (enumeration) in Java is a special type used to represent a fixed set of predefined constants.
    - Using String allows any value, including "INVALID", "COMPLETED" or "ABC". An enum restricts the values to the constants you define.

### 5.2 Why do we need enums?
    - To avoid certain limitations:
        @ Typographical errors: "SUBMITED" and "SUBMITTED" are different strings.
        @ Runtime validation: You have to manually check whether each value is valid.
        @ Maintainability: Adding new statuses requires updating your validation logic.
        @ Type safety: Java allows any string to be passed into the method, even if it is not a valid status.
        @ An enum provides a fixed set of valid values and lets the compiler catch invalid enum references.
        @ Each constant is an instance of the enum type.

    - Important enum operations
        A. Comparing enum values : Use == to compare enum constants. Enum constants are unique instances, so == is appropriate and commonly preferred.
        B. values() : The values() method returns an array of all constants declared in the enum. This is useful when you want to display all supported statuses, such as in a dropdown.
        C. valueOf() : valueOf() converts a matching string into its enum constant. However, an unknown value throws IllegalArgumentException.
        D. If we receive a status from an external API or user input, validate or handle that exception. valueOf() is case-sensitive, so "interview" will not match "INTERVIEW".
        E. Switch with enums : Enums work naturally with switch statements. This is useful when different behavior is required for different states.

    - Enums can have fields, constructors and methods. An enum is more than a collection of named constants. It is a special Java class, so it can also contain fields, constructors and methods. For example, we may want each application status to have a user-friendly description.
    - An enum is a type-safe way to model a fixed set of possible values. It can also encapsulate data and behavior related to those values.

### 5.3 String vs enum :
    - In backend development, enums are commonly used for order statuses, payment states, user roles, notification types and other fields with a fixed set of options.

| Feature                  | String                  | enum                   |
|--------------------------|------------------------|-------------------------|
| Allowed values           | Any text               | Predefined constants    |
| Type safety              | Low for fixed choices  | Strong                  |
| Validation               | Usually manual         | Restricted by type      |
| Comparison               | Usually `.equals()`    | `==`                    |
| Fields and methods       | Not specific to values | Supported               |
| Ideal use                | Free-form text         | Fixed set of options    |

### 5.4 Important considerations for backend development :
    - Enums and APIs: JSON APIs commonly exchange enum values as strings, such as "INTERVIEW". Frameworks like Spring Boot with Jackson can serialize and deserialize enums, but invalid values need appropriate error handling.
    - Enums and databases: JPA can persist enums as strings using @Enumerated(EnumType.STRING). This is generally preferable to ordinal storage, because reordering enum constants can otherwise change their numeric values.
    - Avoid relying on ordinal(): ordinal() returns the enum constant's position, starting at zero. It is not a stable identifier if constants are reordered or added.
    - Use enums for closed sets: If values are expected to be created dynamically, such as company names or job titles, use strings or a separate entity rather than an enum.
------------------------------------------------------------------------------------------------------
# Topic 06 — Inheritance
------------------------------------------------------------------------------------------------------

## 6.1 What is Inheritance ?
    - Inheritance is one of the four pillars of Object-Oriented Programming (OOP). It allows a class to acquire and extend the accessible fields and methods of another class, enabling code reuse and representing is-a relationships.

## 6.2 Why do we need inheritance ?
    - Imagine we are building a job application management system. We have two types of applications :
        a. SDEApplication — for software engineering roles.
        b. DataScienceApplication — for data science roles.
    - Both may have common properties and behaviors : Company, Role, Application status, View application details, Change application status.
    - Without inheritance, we may end up duplicating these common fields and methods in both classes.
    - With inheritance, we can extract the shared functionality into a parent class and let the specialized classes extend it.
    - Core purpose of inheritance : Reuse common behavior while allowing specialized classes to add or customize their own behavior. Shared behavior is maintained in one parent class and inherited by the child classes.

## 6.3 extends — Creating an inheritance relationship
    - In Java, the extends keyword is used to inherit from a class.
    - Example :
        @ Application is the parent class, also called the superclass or base class. 
        @ SDEApplication is the child class, also called the subclass or derived class.
        @ extends establishes the inheritance relationship.
        @ SDEApplication inherits accessible members of Application and can define additional fields and methods.

## 6.3 What gets inherited and what does not?
    - A child class inherits accessible members from its parent, subject to Java's access rules.

| Parent Member            | Accessible in Child Class?            |
|--------------------------|---------------------------------------|
|`public` fields/methods   | Yes                                   |
|`protected`fields/methods | Yes                                   |
| Package-private members  | Yes, if in the same package           |
|`private` fields/methods  | Not directly accessible               |
| Constructors             | Not inherited                         |

    - private fields are still part of the parent object's state, but a child class cannot directly access them.

## 6.4 Method overriding :
    - Method overriding occurs when a subclass provides its own implementation of an inherited instance method, using the same method signature and a compatible return type.
    - It allows a child class to specialize behavior defined by its parent.
    - Why use @Override? : @Override is an annotation that tells the compiler you intend to override a superclass method.
    - Overriding vs overloading :
    
| Feature                                   | Method Overriding                          | Method Overloading                        |
|-------------------------------------------|--------------------------------------------|-------------------------------------------|
| Requires inheritance                      | Yes                                        | No (can happen within one class)          |
| Same method signature                     | Yes                                        | No (same func. name, diff. param. list)   |
| Purpose                                   | Provides specialized behavior              | Provides multiple ways to call a method   |
| Resolution                                | Runtime polymorphism for instance methods  | Resolved at compile time                  |

    - Static methods are not overridden in the same way as instance methods; they are hidden when a subclass declares a static method with the same signature.

## 6.5 super — Accessing the parent class : 
    - The super keyword refers to the immediate parent-class portion of the current object.
    - It is commonly used in two ways : 
        A. Calling the parent method : super.displayDetails() explicitly invokes the parent implementation, allowing the child to extend rather than completely replace the parent's behavior.
        B. Accessing a parent field : super.role accesses the field declared in the parent class. Fields are hidden, not overridden. In general, prefer private fields with getters rather than field hiding.

## 6.6 Constructor chaining in inheritance : 
    - Constructor chaining is the process of invoking one constructor from another during object creation.
    - When you create a child-class object, the parent-class constructor executes before the child-class constructor body.
        A. Implicit parent constructor call
        B. Explicit super() with arguments : Consider a parent class that has only a parameterized constructor. When no explicit constructor call is present, Java implicitly inserts super() as the first statement of a child constructor, provided the parent has an accessible no-argument constructor. If the parent class has no no-argument constructor, the child must explicitly invoke an appropriate parent constructor. Otherwise, compilation fails.
    - Important rules:
        @ super(...) must be the first statement in a constructor.
        @ You cannot use both this(...) and super(...) as explicit constructor calls in the same constructor.
        @ this(...) calls another constructor in the same class.
        @ super(...) calls a constructor in the immediate parent class.
        @ Constructors are not inherited or overridden. (**)

## 6.7 Inheritance and code reuse :
    - Inheritance is useful when classes share a genuine (is-a **) relationship.
    - For example : Reusing common application functionality.
        @ SDEApplication is an Application.
        @ DataScienceApplication is an Application.
        @ The parent class can contain common state and behavior, while each child class adds specialized behavior.

## 6.8 Important pointer ** :
    - However, inheritance should not be used just to avoid writing duplicate code. If one class has a relationship with another, composition may be more appropriate. For example, an Application has a Company, but it is not a Company.
    - Java supports single inheritance for classes: a class can directly extend only one class. It can, however, implement multiple interfaces.
    - Revision notes :

| Concept                | Key Point                                            |
|------------------------|------------------------------------------------------|
| `extends`              | Creates a subclass relationship                      |
| Parent / superclass    | Class being extended                                 |
| Child / subclass       | Class extending another class                        |
| Overriding             | Subclass redefines an inherited instance method      |
| `@Override`            | Lets the compiler verify overriding intent           |
| `super.method()`       | Calls the parent method implementation               |
| `super.field`          | Accesses a parent field hidden by a child field      |
| `super(...)`           | Invokes the parent constructor                       |
| Constructor chaining   | Parent construction occurs before child construction |
| Code reuse             | Shared implementation is placed in a suitable parent |
| Single inheritance     | A class extends at most one class                    |

## 6.9 Things to lock in before moving on ** :
    1. Constructors are NOT inherited : super(...) invokes the parent constructor.
    2. @Override tells the compiler : "Verify that I'm actually overriding a superclass method."
    3. super.displayDetails() means : "Run the parent's implementation of this method."

------------------------------------------------------------------------------------------------------
# Topic 07 — Polymorphism
------------------------------------------------------------------------------------------------------
    - This is an important topic for Java + Spring Boot + LLD interviews, because we'll constantly encounter parent interfaces/types pointing to concrete implementations.

##  7.1 What is Polymorphism ?
    - Polymorphism : one interface/reference, multiple possible forms/behaviors.
    - Runtime polymorphism through method overriding. (*******)
    - Runtime polymorphism : Java determines the overridden instance method based on the actual object at runtime, not merely the reference type.

##  7.2 Reference Type vs Object Type :
    - Reference type : Determines what members can I access through this reference?
    - Actual object type : This determines which overridden implementation actually executes ?

##  7.3 The classic example : 
    - Suppose we have three application types:

        class ParentApplication {

            public void displayDetails() {
                System.out.println("Generic application");
            }
        }

        class SWEApplication extends ParentApplication {

            @Override
            public void displayDetails() {
                System.out.println("Software Engineer application");
            }
        }

        class DataScienceApplication extends ParentApplication {

            @Override
            public void displayDetails() {
                System.out.println("Data Science application");
            }
        }

        ParentApplication app1 = new SWEApplication();
        ParentApplication app2 = new DataScienceApplication();

        app1.displayDetails();
        app2.displayDetails();

        Output:
        Software Engineer application
        Data Science application

    - Same reference type : ParentApplication
    - Same method call : displayDetails()
    - Different behavior. That's polymorphism.
    
##  7.4 Why is this useful ?
    - It becomes difficult to maintain as the number of types grows doing if-else checks. 
    - With polymorphism : Each class owns its own behavior.
    - This becomes particularly important when we later study :
        * Interfaces
        * Strategy Pattern
        * Factory Pattern
        * Dependency Injection
        * Spring Beans
        * SOLID
        * LLD

##  7.5 Runtime Method Dispatch :
    - Dynamic Method Dispatch : Java doesn't simply say: "app is ParentApplication, therefore execute ParentApplication's method."
    - Instead, for an overridden instance method, it determines the implementation based on the actual object. This happens at runtime.
    - Reference : ParentApplication
                    │
                    ▼
                Object : SWEApplication
                    │
                    ▼
                displayDetails()
                    │
                    ▼
                SWEApplication.displayDetails()

##  7.6 What can the reference access ?
    - This is where beginners often get confused.
    - Example :
                class ParentApplication {
                    public void parentMethod() {
                        System.out.println("Parent");
                    }
                }

                class SWEApplication extends ParentApplication {
                    public void childMethod() {
                        System.out.println("Child");
                    }
                }
                ParentApplication app = new SWEApplication();

    - Can we do : app.parentMethod();
    - Yes, because parentMethod() exists in the reference type.
    - Can we do : app.childMethod();
    - No, even though the actual object is SWEApplication.
    - Because the reference type controls what the compiler allows you to access. (*****)
    - So:
            Reference type
                ↓
            Compile-time accessible methods
    - While:

            Actual object type
                ↓
            Runtime overridden implementation

##  7.7 Upcasting :
    - This : SWEApplication app = new SWEApplication(); ParentApplication parent = app; is called upcasting.
    - We are treating a child object as its parent type.
    - It is also commonly written directly : ParentApplication parent = new SWEApplication(); 
    - This is safe because : SWEApplication IS-A ParentApplication which comes from inheritance.

##  7.8 Downcasting : 
    - The reverse is : ParentApplication parent = new SWEApplication(); SWEApplication app = (SWEApplication) parent;
    - This is downcasting. We're telling Java : "I know this ParentApplication reference is actually pointing to a SWEApplication."
    - If you're wrong : ParentApplication parent = new ParentApplication(); SWEApplication app = (SWEApplication) parent; 
    - We get : ClassCastException at runtime. So don't randomly cast parent references.

##  7.9 instanceof : 
    - Java provides instanceof to safely check the object's type.
    - Example :
                if (parent instanceof SWEApplication) {
                    SWEApplication app = (SWEApplication) parent;
                }

##  7.10 Polymorphism + Collections : 
    - This is where polymorphism becomes much more practical.
    - Example : 
                List<ParentApplication> applications = new ArrayList<>();
                applications.add(new SWEApplication());
                applications.add(new DataScienceApplication());
                applications.add(new ParentApplication());
                for (ParentApplication app : applications) {
                    app.displayDetails();
                }
    - Each object provides its own implementation.
    - List<ParentApplication>
        │
        ├── SWEApplication
        │      ↓
        │   SWE behavior
        │
        ├── DataScienceApplication
        │      ↓
        │   Data Science behavior
        │
        └── ParentApplication
               ↓
            Parent behavior

    - This is one of the major reasons polymorphism is powerful in object-oriented design.

##  7.11 Overloading vs Overriding : 
    - You need to keep these completely separate.
    a. Method Overloading : Same method name, different parameters.
    - Example : 
                void apply(String company) {
                }
                void apply(String company, String role) {
                }

    - This is : Compile-time polymorphism. Also called static polymorphism.

    b. Method Overriding : Child provides a new implementation of a parent method.
    - Example : 
                class ParentApplication {
                    void displayDetails() {
                    }
                }

                class SWEApplication extends ParentApplication {
                    @Override
                    void displayDetails() {
                    }
                }
    - This is : Runtime polymorphism / Dynamic polymorphism.
    - Overloading → Compile time & Overriding → Runtime

##  7.12 What about fields ? 
    - Methods participate in runtime overriding. Fields do not behave polymorphically in the same way.
    - Example : 
                class Parent {
                    String type = "Parent";
                }

                class Child extends Parent {
                    String type = "Child";
                }

                Parent obj = new Child();
                System.out.println(obj.type);

    - Fields are resolved based on the reference type, not dynamically dispatched like overridden instance methods.
    - So remember : 
                    Overridden methods → runtime dispatch
                    Fields             → reference-type based

    - Don't rely on field hiding in real design, prefer encapsulated methods.

##  7.13 Static methods and polymorphism : 
    - Another interview trap. Static methods are not overridden. They are hidden.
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

                Parent obj = new Child();
                obj.show();
    
    - Prints : Parent because static method resolution is based on the reference type.
    - Instance method + overriding → runtime polymorphism
    - Static method → method hiding

##  📝 Revision Notes
    - Polymorphism : One interface/reference can represent multiple object types and produce different behavior.
    - Runtime polymorphism is achieved through : Inheritance + Method overriding + Parent reference → Child object
    - Key Distinction :

                        | Concept                        | Determined by                          |
                        |--------------------------------|----------------------------------------|
                        | Accessible methods             | Reference type                         |
                        | Overridden instance method     | Actual object type                     |
                        | Fields                         | Reference type                         |
                        | Static methods                 | Reference type                         |
                        | Constructor                    | Object creation / constructor chaining |
    
    - Upcasting : Parent p = new Child(); Safe and implicit.
    - Downcasting : Child c = (Child) p; Explicit and potentially unsafe.
    - instanceof : Used to verify an object's type before downcasting.
    - Overloading vs Overriding : Overloading → compile-time polymorphism & Overriding  → runtime polymorphism
    - Upcasting means treating a child object as its parent type. It is safe because every SWEApplication is an Application.
    - Remember : 
                    Inheritance
                        ↓
                    makes overriding possible
                        ↓
                    Overriding
                        ↓
                    enables runtime polymorphism

##  Things to remember before we move on : 
    - Upcasting is safe because of the IS-A relationship, not simply because it is implicit.
    - @Override verifies that you're actually overriding a superclass method.
    - Constructors are never inherited.
    - List<T> is generally preferable to ArrayList<T> when declaring the variable.

------------------------------------------------------------------------------------------------------
# Topic 08 — Abstraction
------------------------------------------------------------------------------------------------------

## Scope of Topic :
    - For Java/Spring Boot, abstraction is particularly important because it leads directly into :

        Abstraction
            ↓
      Abstract Classes
            ↓
        Interfaces
            ↓
    Dependency Inversion
            ↓
          SOLID
            ↓
     Design Patterns
            ↓
  Spring Dependency Injection

##  8.1 What is Abstraction ?
    - Abstraction means exposing what an object can do while hiding unnecessary implementation details.
    - A simple example : payment.processPayment();
    - The caller knows : "I can process a payment."
    - The caller does not need to know : how the payment gateway works, how authentication happens, how the transaction is created, how retries work, how the response is parsed.
    - Those implementation details are hidden behind the abstraction.
    - Conceptually : 
                                        Payment
                                            │
                                    ┌────────┴────────┐
                                    │                 │
                                CreditCard           UPI
                                    │                 │
                             implementation      implementation
                                    │                 │
                                    └────────┬────────┘
                                             ↓
                                     processPayment()

    - Program against the behavior/contract, not the implementation details.

##  8.2 Abstraction vs Encapsulation :
    - Encapsulation : How do I protect and control access to internal state ?
    - Abstraction : What should this object expose, while hiding how it achieves it ?
    - Example:
                abstract class Payment {
                    abstract void processPayment();
                }
    - The caller knows : processPayment() but doesn't need to know its implementation.
    - Simple distinction : 
                            a. Encapsulation → Hide/protect internal state
                            b. Abstraction   → Hide implementation complexity

##  8.3 How does Java provide abstraction ?
    - Java primarily gives us two mechanisms :
            a. Abstract classes :
                                    abstract class Payment {
                                        abstract void processPayment();
                                    }
            
            b. Interfaces : 
                                    interface Payment {
                                        void processPayment();
                                    }

##  8.4 Abstract Classes : 
    - An abstract class is declared with : abstract class
    - Example:
                abstract class Application {
                    public void submitApplication() {
                        System.out.println("Application submitted");
                    }
                    public abstract void displayDetails();
                }

    - Notice something important. An abstract class can contain :
    - Concrete methods : These have implementations.
    - Example : 
                        public void submitApplication() {
                            System.out.println("Application submitted");
                        }

    - Abstract methods : These have no implementation in the parent. The child must provide the implementation.
    - Example :
                        public abstract void displayDetails();

##  8.5 Why have an abstract method ?
    - Suppose every application must display its details, but each application displays them differently.
    - The parent establishes the contract : Every Application must provide displayDetails(). But it doesn't dictate the implementation. That's abstraction.

##  8.6 Can we create an object of an abstract class ?
    - No. This is invalid : Application app = new Application(); because Application is abstract. You get a compilation error.
    - But this is valid : Application app = new SWEApplication(); because the actual concrete child provides implementations for all required abstract methods.
    - So : 
            abstract class
                ↓
            cannot instantiate directly
                ↓
            concrete subclass
                ↓
            can instantiate

##  8.7 Abstract class can have state : 
    - This is an important difference from how beginners often think about abstraction.
    - An abstract class can have : 
                                        abstract class Application {

                                            private String company;
                                            private String role;

                                            public Application(String company, String role) {
                                                this.company = company;
                                                this.role = role;
                                            }
                                        }

    - It can have : fields, constructors, concrete methods, abstract methods, static methods, final methods. So abstract class is still a class.

##  8.8 Abstract class constructor : 
    - Even though we cannot instantiate : new Application() the abstract class can have a constructor.
    - Why ? : Because when a child is created : SWEApplication app = new SWEApplication("Google", "SDE-2"); the parent portion of the object must still be initialized.
    - Conceptually:
                    new SWEApplication(...)
                            ↓
                    Application constructor
                            ↓
                    SWEApplication constructor
                            ↓
                    SWEApplication object

    - So this is valid : 
                            abstract class Application {

                                protected String company;

                                Application(String company) {
                                    this.company = company;
                                }
                            }

##  8.9 Abstract class + polymorphism : 
    -   Example : 
                    abstract class Application {
                        abstract void displayDetails();
                    }

                    class SWEApplication extends Application {
                        @Override
                        void displayDetails() {
                            System.out.println("SWE");
                        }
                    }

                    Application app = new SWEApplication();
                    app.displayDetails();

    - We have : Abstraction + Inheritance + Method overriding -> Runtime polymorphism

##  8.10 What is an Interface ?
    - An interface defines a contract/capability that a class agrees to implement.
    - Example:
                interface PaymentProcessor {
                    void processPayment();
                }

                class StripePayment implements PaymentProcessor {
                    @Override
                    public void processPayment() {
                        System.out.println("Processing Stripe payment");
                    }
                }

                class RazorpayPayment implements PaymentProcessor {
                    @Override
                    public void processPayment() {
                        System.out.println("Processing Razorpay payment");
                    }
                }

                PaymentProcessor payment = new StripePayment();
                payment.processPayment();

    - Again, we have abstraction + polymorphism.

##  8.11 extends vs implements : 
    - For class inheritance : class SWEApplication extends Application {}
    - For implementing an interface : class StripePayment implements PaymentProcessor {}
    - Think : class → extends → class && class → implements → interface
    - A class can implement multiple interfaces : class PaymentService implements PaymentProcessor, RefundProcessor {}
    - But a Java class can extend only one class : class Child extends Parent {}
    - We cannot : class Child extends Parent1, Parent2 { } // ❌
    - This is one reason interfaces are extremely important in Java design.

##  8.12 Abstract Class vs Interface : 
    - Interfaces can have : default, static, private methods with implementations.
    - Abstract class represents a shared base/type with potentially shared state and implementation.
    - Interface represents a contract/capability that unrelated classes can implement.

    | Feature                    | Abstract Class                       | Interface                                 |
    | -------------------------- | ------------------------------------ | ----------------------------------------- |
    | Declared with              | `abstract class`                     | `interface`                               |
    | Can have instance fields   | Yes                                  | Generally no mutable instance state       |
    | Constructor                | Yes                                  | No                                        |
    | Concrete methods           | Yes                                  | Yes, including `default`/`static` methods |
    | Abstract methods           | Yes                                  | Yes                                       |
    | Class can extend multiple? | No                                   | A class can implement multiple            |
    | Keyword                    | `extends`                            | `implements`                              |
    | Primary purpose            | Shared base + partial implementation | Contract/capability                       |
    | Can instantiate directly?  | No                                   | No                                        |

##  8.13 When should you use an abstract class ?
    - Use an abstract class when subclasses genuinely share : common state, common behavior, constructor logic, protected helper methods, an inheritance relationship.
    - Example:
                Application
                    │
                    ├── SWEApplication
                    ├── DataScienceApplication
                    └── ProductApplication

    - If all of them genuinely share : company, role, status, submit(), withdraw() an abstract base class can make sense.

##  8.14 When should you use an interface ?
    - Use an interface when you're describing a capability/contract.
    - For example :
                    interface NotificationSender {
                        void send(String message);
                    }

    - Different classes can implement it :
                                            class EmailNotification implements NotificationSender {...}
                                            class SmsNotification implements NotificationSender {...}
                                            class PushNotification implements NotificationSender {...}
    
    - Notice something interesting : These classes don't necessarily have an inheritance relationship.
    - They simply share a capability : Can send notifications. That's a very strong use case for interfaces.

##  8.15 Real Spring Boot connection : 
    - This is where abstraction becomes extremely relevant to our backend goal.
    - Imagine : 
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
    - Another :
                    class RazorpayPaymentService implements PaymentService {
                        @Override
                        public void processPayment() {
                            // Razorpay implementation
                        }
                    }

    - Then another service can depend on : PaymentService instead of : StripePaymentService
    - This is the foundation for Dependency Inversion + Dependency Injection.
    - Eventually Spring can manage the implementation :
                                                            @Service
                                                            class StripePaymentService implements PaymentService {
                                                            }

    - and inject the abstraction : private final PaymentService paymentService;
    - We don't need to learn Spring DI yet.
    - Just recognize the architectural connection :
                                                        Interface
                                                            ↓
                                                        Abstraction
                                                            ↓
                                                        Dependency Inversion
                                                            ↓
                                                        Dependency Injection
                                                            ↓
                                                        Spring

##  8.16 Abstraction + Polymorphism : 
    - These two concepts work together very frequently.
    - PaymentProcessor processor = new StripePaymentProcessor(); processor.processPayment();
    - The caller knows only : PaymentProcessor -> processPayment()
    - The implementation is : StripePaymentProcessor. And runtime polymorphism determines which implementation runs.
    - Mental Model : 
                        Abstraction
                            ↓
                        "What can you do?"
                            ↓
                        Interface / abstract class

                        Polymorphism
                            ↓
                        "Which implementation should execute?"
                            ↓
                        Runtime dispatch

##  📝 Revision Notes
    - Abstraction : Expose essential behavior while hiding implementation details.
    - Encapsulation vs Abstraction : Encapsulation → protect/control internal state && Abstraction → hide implementation complexity
    - Abstract class : Cannot instantiate directly.
    - Interface : A contract/capability that classes implement.
    - Abstract class :
                        → shared base
                        → shared state
                        → shared implementation
                        → constructor possible
                        → single class inheritance
    - Interface :
                        → contract/capability
                        → multiple interfaces possible
                        → useful for loose coupling
                        → central to dependency inversion

##  Things to remember : 
    - So the parent's constructor initializes the parent portion of the child object. Think of the object as :

            SWEApplication4 object
            ┌─────────────────────────────┐
            │ Application4 portion        │
            │                             │
            │ company = "Google"          │
            │ role = "SDE-2"              │
            │                             │
            ├─────────────────────────────┤
            │ SWEApplication4 portion     │
            │                             │
            │ programmingLanguage="Java"  │
            └─────────────────────────────┘

    - Therefore : An abstract class cannot be instantiated directly, but its constructor is invoked when a concrete subclass object is created.
    - Better distinction:
        a. Abstract class : A shared base abstraction where related subclasses can share state, constructors, and implementation.
        b. Interface : A contract/capability that different classes can implement, without requiring them to share a common class hierarchy.
    - The deeper reason is that Java avoids multiple class inheritance, which can create ambiguity when two parent classes provide conflicting state or implementations.
    - Java instead allows : class C extends A implements X, Y, Z {}
    - So : One superclass + Multiple interfaces
    - This gives Java multiple contracts/capabilities without allowing multiple class inheritance.
    - Now the consumer depends on the abstraction, not a particular implementation.
    - We could have :
                        PaymentService
                             ↑
                        ┌────┴───────────┐
                        │                │
                        Stripe         Razorpay

    - And the consumer doesn't need to change simply because the implementation changes.
    - This is the foundation of Dependency Inversion and later Spring Dependency Injection.

## Lock in these points before moving on :
    1. Abstract class cannot be instantiated directly.
    2. Abstract class can have a constructor because that constructor initializes the parent portion when a concrete child is created.
    3. Interface ≠ "no implementation". Modern Java interfaces can contain default/static/private methods.
    4. Abstract class = shared base/state/implementation. Interface = contract/capability and loose coupling.






    




                                                    

            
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

## 4.1 Key points to write in your notes
    - Encapsulation bundles data and behavior inside a class.
    - It restricts direct access to an object's internal state.
    - private is commonly used to protect instance fields.
    - public methods provide controlled access to the fields.
    - Validation can be performed before changing internal state.
    - Encapsulation helps maintain data integrity, reduce coupling and simplify future changes.

------------------------------------------------------------------------------------------------------
## 5. Java access modifiers
    - Access modifiers control where classes, fields, constructors and methods can be accessed.

|-----------------------|------------|--------------|---------------------------|---------------|
| Modifier              | Same Class | Same Package | Subclass Outside Package | Other Packages |
|-----------------------|------------|--------------|---------------------------|---------------|
| `private`             | Yes        | No           | No*                      | No             |
|  Default              | Yes        | Yes          | No**                     | No             |
| `protected`           | Yes        | Yes          | Yes**                    | No**           |
| `public`              | Yes        | Yes          | Yes                      | Yes            |
|-----------------------|------------|--------------|--------------------------|----------------|

    - private: accessible only within the declaring class.
    - Default: when no modifier is specified, accessible within the same package.
    - protected: accessible within the same package and through inheritance in subclasses, subject to Java's access rules.
    - public: accessible wherever the declaring type is accessible.

        - Private members are not directly accessible from subclasses.
        - Protected access from a subclass in another package has additional restrictions. (package-private access does not extend across packages.)

## 5.1 Applying encapsulation to actual Backend Usecase :
    - For the e-commerce backend, encapsulation will help protect business state such as :
    - Product price and inventory quantity
    - Cart items and quantities
    - Order status and payment status
    - Discount rules and eligibility

        - For example, inventory should not be reduced by arbitrary external assignments. A method such as reduceStock(int quantity) can validate the quantity and available stock before changing the value.
        - This becomes especially important when you later add service layers, REST APIs and database persistence.

## Note :
    - Avoid repeated string comparisons : As we advance in Java, consider using an enum for fixed status values.
    - An enum (enumeration) in Java is a special type used to represent a fixed set of predefined constants.
    - Using String allows any value, including "INVALID", "COMPLETED" or "ABC". An enum restricts the values to the constants you define.

## 5.2 Why do we need enums?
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

## 5.3 String vs enum :
    - In backend development, enums are commonly used for order statuses, payment states, user roles, notification types and other fields with a fixed set of options.

|--------------------------|------------------------|-------------------------|
| Feature                  | String                  | enum                   |
|--------------------------|------------------------|-------------------------|
| Allowed values           | Any text               | Predefined constants    |
| Type safety              | Low for fixed choices  | Strong                  |
| Validation               | Usually manual         | Restricted by type      |
| Comparison               | Usually `.equals()`    | `==`                    |
| Fields and methods       | Not specific to values | Supported               |
| Ideal use                | Free-form text         | Fixed set of options    |
|--------------------------|------------------------|-------------------------|

## 5.4 Important considerations for backend development :
    - Enums and APIs: JSON APIs commonly exchange enum values as strings, such as "INTERVIEW". Frameworks like Spring Boot with Jackson can serialize and deserialize enums, but invalid values need appropriate error handling.
    - Enums and databases: JPA can persist enums as strings using @Enumerated(EnumType.STRING). This is generally preferable to ordinal storage, because reordering enum constants can otherwise change their numeric values.
    - Avoid relying on ordinal(): ordinal() returns the enum constant's position, starting at zero. It is not a stable identifier if constants are reordered or added.
    - Use enums for closed sets: If values are expected to be created dynamically, such as company names or job titles, use strings or a separate entity rather than an enum.
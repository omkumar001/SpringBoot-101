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

### Pointers To Remember : 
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

### Key concepts for your revision notes
    - A constructor has the same name as the class.
    - A constructor has no return type, not even void.
    - Constructors initialize the object's state.
    - Constructors can be overloaded with different parameter lists.
    - Constructors are not inherited by subclasses. **
    - If you declare no constructor, Java provides a default no-argument constructor.
    - If you declare any constructor yourself, Java no longer provides that implicit default constructor.

### Types of constructors
    A. No-argument constructor : A constructor with no parameters. The object is initialized with the values defined by the constructor.
    B. Parameterized constructor : A constructor that accepts parameters to initialize the object with supplied values.
    C. (Important) this keyword : this refers to the current object whose constructor or instance method is executing.
    D. The no-argument constructor uses this(...) to invoke the parameterized constructor. This avoids duplicating initialization logic.E. Note: A call to this(...) must be the first statement in a constructor.
    F. Java supplies an implicit default constructor only when the class declares no constructor.

### Important interview concepts to remember
    - this() invokes another constructor in the same class and must be its first statement.
    - this.field refers to the current object's instance field.
    - Constructor overloading is an example of compile-time polymorphism.
    - Constructors are not inherited or overridden.
    - Java provides an implicit no-argument constructor only if you declare no constructors yourself.

---------------------------------------------------------------------------------------------------

# OOPS Concepts : Encapsulation and Access Modifiers

---------------------------------------------------------------------------------------------------
## 1. What is encapsulation?
    - Encapsulation is the process of bundling data and the methods that operate on that data within a class, while controlling access to the internal state of an object.
    - For example, in your SDE2Application class, company, role and status represent an application's state.


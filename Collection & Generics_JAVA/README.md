# Collection and Generics
------------------------------------------------------------------------------------------------------
# Topic 01 — Java Collections Framework
------------------------------------------------------------------------------------------------------
##  About :
    - The objective is to understand List, Set, Map, and Queue from both a Core Java interview perspective and a practical Spring Boot backend perspective.
    - We will follow a structured learning framework : concepts first, then implementation examples, complexity analysis, practical scenarios, and finally an assessment.

## Learning roadmap :
    Part 1 — Foundations :
    - Why collections exist, arrays vs. collections, the Collections Framework hierarchy, and Iterable vs. Collection vs. Collections.

    Part 2 — List :
    - Ordered elements, duplicates, index-based access, and common implementations.

    Part 3 — Set :
    - Uniqueness, equality, ordering, and common implementations.

    Part 4 — Map :
    - Key-value pairs, unique keys, lookup operations, and backend use cases.

    Part 5 — Queue :
    - FIFO processing, priority-based processing, and asynchronous task-processing scenarios.

    Part 6 — Practice and evaluation :
    - Code exercises, implementation selection, time complexity, and SDE-2 interview questions.

##  Part 1 - Collections Framework foundations :
    A. Why do we need collections ?
    - Suppose a Spring Boot service retrieves 500 customer IDs from a database.
    - Using an array :
                        String[] customerIds = new String[500];
                        customerIds[0] = "C101";
                        customerIds[1] = "C102";
    
    - This works, but arrays have a fixed length. If we need to add or remove elements dynamically, we must manage that ourselves.
    - A collection provides a higher-level abstraction :
                                                            List<String> customerIds = new ArrayList<>();
                                                            customerIds.add("C101");
                                                            customerIds.add("C102");
                                                            customerIds.add("C103");
    
    - We can add or remove elements without manually managing the array's capacity.
    - Key distinction : Arrays are fixed-size data structures. Most collection implementations manage their storage dynamically. Collections also provide reusable operations for searching, iteration, sorting, and other tasks.

    B. What is the Java Collections Framework ?
    - The Java Collections Framework is a set of interfaces, implementations and algorithms for storing and manipulating groups of objects.
    - It has three major building blocks :
            - Interfaces : Define behavior such as List, Set, Queue, and Map.
            - Implementations : Provide concrete behavior such as ArrayList, HashSet, HashMap, and PriorityQueue.
            - Algorithms and Utilities : Provide operations such as sorting, searching, and reversing through the Collections utility class.
    
    - Example : List<String> names = new ArrayList<>();
    - Here :
                - List is the interface.
                - ArrayList is the implementation.
                - names is the reference variable.
    
    - This is called programming to an interface. Your code depends on the contract (List) rather than being tightly coupled to a specific implementation.

    C. Understand the hierarchy :
    
    Iterable (Supports iteration)
        └── Collection (Common collection operations)
            ├── List (Ordered)  
            │   ├── ArrayList  
            │   └── LinkedList  
            ├── Set (Unique elements)  
            │   ├── HashSet  
            │   └── TreeSet  
            └── Queue (Processing order)  
                ├── ArrayDeque  
                └── PriorityQueue  

    Map (Separate interface)  
    └── Stores key-value pairs. It does not extend Collection.  
        ├── HashMap  
        ├── TreeMap  
        └── LinkedHashMap
    
    - Remember these distinctions :
    - Iterable provides the iteration contract, including iterator().
    - Collection extends Iterable and defines common operations such as add(), remove(), and size().
    - Collections is a utility class with static methods such as sort() and reverse().
    - Map is separate from the Collection hierarchy, although it is part of the Collections Framework.

##  Part 2 — List :
    - A List represents an ordered sequence of elements.
    - Its defining characteristics are :
        - Maintains a defined positional order.
        - Allows duplicate elements.
        - Supports index-based access.
        - Generally allows null, depending on the implementation.
    - Example :
                List<String> applications = new ArrayList<>();
                applications.add("Google");
                applications.add("Amazon");
                applications.add("Google");
                System.out.println(applications);
                System.out.println(applications.get(1));
    - Output :
                [Google, Amazon, Google]
                Amazon
    
    - The second occurrence of "Google" is allowed because a list does not enforce uniqueness.
    - Backend example : Maintaining an ordered list of products in an API response, search results, or a user's recent activity.

##  Part 3 — Set :
    - A Set represents a collection of unique elements.
    - Example :
                Set<String> skills = new HashSet<>();
                skills.add("Java");
                skills.add("Spring Boot");
                skills.add("Java");
                System.out.println(skills.size()); // Output : 2
    
    - The duplicate "Java" is not stored as a second element.
    - Different implementations offer different behavior :

| Implementation   | Ordering                | Typical Use                                  |
|------------------|-------------------------|----------------------------------------------|
| `HashSet`        | No sure iteration order | Fast membership checks                       |
| `LinkedHashSet`  | Insertion order         | Unique elements in insertion order           |
| `TreeSet`        | Sorted order            | Unique elements maintained in sorted order   |

    - Important : Uniqueness is determined using equality semantics and hash-based sets also rely on a consistent hashCode() implementation. We will study this deeply in the HashMap and hashing lesson.
    - Backend example : Removing duplicate role IDs, permission names or product tags.

##  Part 4 — Map :
    - A Map stores associations between keys and values.
    - Each key is unique, but values can be duplicated.
    - Example :
                Map<String, String> employees = new HashMap<>();

                employees.put("E101", "Rahul");
                employees.put("E102", "Priya");
                employees.put("E103", "Rahul");

                System.out.println(employees.get("E102")); // Output : Priya

                employees.put("E102", "Ananya");

                System.out.println(employees.get("E102")); // Output : Ananya
                System.out.println(employees.size()); // Output : 3
            
    - When an existing key is used in put(), its value is replaced. The map still contains three keys.
    - Common implementations :

| Implementation   | Ordering                     | Typical Use                     |
|------------------|------------------------------|---------------------------------|
| `HashMap`        | No guarante. iteration order | General key-value lookup        |
| `LinkedHashMap`  | Insertion order by default   | Predictable iteration order     |
| `TreeMap`        | Sorted by key                | Sorted key-based access         |

    - Backend example : Mapping a user ID to a user object, a product ID to inventory information, or a configuration key to its value.
    - A practical distinction : Use a Set when we need unique elements. Use a Map when we need to associate each unique key with a value.

##  Part 5 — Queue :
    - A Queue represents elements waiting to be processed. The first task inserted is processed first. Many queues follow FIFO (First In, First Out), although implementations such as PriorityQueue process elements by priority instead.
    - Example :
                Queue<String> tasks = new ArrayDeque<>();

                tasks.offer("Process Order A");
                tasks.offer("Process Order B");
                tasks.offer("Process Order C");

                System.out.println(tasks.poll());
                System.out.println(tasks.poll());

    - Output :
                Process Order A
                Process Order B

    - Essential Queue methods :

| Method      | Behavior                                                            |
|-------------|---------------------------------------------------------------------|
| `offer(e)`  | Inserts an element; returns false if insertion fails                |
| `poll()`    | Retrieves and removes the head; returns null if empty               |
| `peek()`    | Retrieves the head without removing it; returns null if empty       |
| `add(e)`    | Inserts an element; may throw an exception if insertion fails       |
| `remove()`  | Removes the head; throws an exception if empty                      |
| `element()` | Reads the head; throws an exception if empty                        |

    - For everyday queue processing, prefer offer(), poll(), and peek() when their failure behavior suits your requirements.
    - Common implementations :
        - ArrayDeque : Efficient general-purpose queue and deque; does not allow null.
        - LinkedList : Implements both Queue and Deque.
        - PriorityQueue : Processes elements according to priority, determined by natural ordering or a comparator.
    
    - Backend example : Processing queued jobs, background tasks or order-processing requests. A Java in-memory queue alone does not provide durable, distributed messaging. Production systems may use Kafka or RabbitMQ for those requirements.

## Compare all four interfaces :

| Property            | List              | Set                   | Map                   | Queue                     |
|---------------------|-------------------|-----------------------|-----------------------|---------------------------|
| **Stores**          | Elements          | Unique elements       | Key-value pairs       | Elements to process       |
| **Duplicates**      | Allowed           | No duplicate elements | Unique Keys, Dup. val.| Depends on implementation |
| **Ordering**        | Positional order  | Implementation-Depen. | Implementation-depen. | Processing-order dependent|
| **Main access**     | Index or element  | Membership            | Key                   | Head / priority           |
| **Common impleme.** | ArrayList         | HashSet               | HashMap               | ArrayDeque                |

##  Corrections to remember :
    1. Collection vs. Collections
        - Collection is an interface that represents a group of elements.
        - Collections is a utility class providing static methods such as Collections.sort() and Collections.reverse().
        - Map is a separate interface and does not extend Collection.

    2. A Map is not necessarily ordered.
    - A Map always represents key-value associations with unique keys, but ordering depends on its implementation. HashMap has no guaranteed order, LinkedHashMap preserves encounter order by default, and TreeMap sorts by key.

    3. Queue terminology matters.
        - offer(e) — attempts to insert an element.
        - poll() — removes and returns the head, or returns null if empty.
        - peek() — returns the head without removing it, or returns null if empty.

------------------------------------------------------------------------------------------------------
# Topic 02 — ArrayList vs. LinkedList
------------------------------------------------------------------------------------------------------
##  Learning objective :
    - We should be able to explain how ArrayList and LinkedList work internally, analyze their time and space complexities, choose between them for real backend workloads, and answer common interview questions.

##  2.1 Understand the problem first :
    - Both ArrayList and LinkedList implement Java's List interface. Both allow duplicates, preserve positional order and support index-based operations.
    - So why do two implementations exist ?
    - Because the same interface can be implemented using different data structures, resulting in different performance characteristics.
    - Imagine storing 100,000 product IDs in a Spring Boot service :
        - If we frequently retrieve products by index, which structure is better ?
        - If we frequently insert and remove elements near the beginning, which structure is better ?
        - What happens when we append elements repeatedly and the underlying storage runs out of capacity ?
    
    - To answer these, we need to understand their internals.

##  2.2 Internal implementation :
    A. ArrayList — Dynamic array :
    - Conceptually, an ArrayList stores elements in an underlying array. Each element occupies a position accessible by index.
    - Illustration : 4 elements stored in an array with capacity 6.

    | Index   | 0      | 1      | 2      | 3      | 4      | 5      |
    |---------|--------|--------|--------|--------|--------|--------|
    | Item    | Apple  | Table  | Books  | Pencil | —      | —      |

    - Key characteristics :
        - Direct indexed access : The underlying array lets Java locate an element by index in constant time.
        - Contiguous array slots : The references are stored in consecutive array positions.
        - Dynamic capacity : When the backing array becomes full, Java allocates a larger array and copies the existing references.
        - Efficient appends : Adding at the end is amortized \(O(1)\), although a resize operation can take \(O(n)\).
    
    - Example :
                List<String> products = new ArrayList<>();
                products.add("Apple");
                products.add("Table");
                products.add("Books");
                System.out.println(products.get(2)); // Books

    - The element at index 2 can be accessed directly without traversing the preceding elements.

    B. LinkedList — Doubly linked list :
    - A LinkedList stores elements in separate nodes. Each node holds the element and references to the previous and next nodes.
    - Conceptual node layout, each node links to its neighbors. Conceptually, the structure looks like this :

    | Previous (prev)  | Node       | Data   | Next (next)      |
    |------------------|------------|--------|------------------|
    | `null`           | Node 0     | Apple  | Points to Node 1 |
    | Points to Node 0 | Node 1     | Table  | Points to Node 2 |
    | Points to Node 1 | Node 2     | Books  | `null`           |

    - Key characteristics :
        - No backing array : Elements are stored in linked nodes.
        - Sequential traversal : Accessing an element by index requires following node references from an end of the list.
        - Efficient insertion and removal at the ends : The implementation maintains references to the first and last nodes.
        - Extra memory overhead : Each node stores two links in addition to its element reference.
    
    - Example :
                List<String> products = new LinkedList<>();
                products.add("Apple");
                products.add("Table");
                products.add("Books");
                System.out.println(products.get(2)); // Books

    - The result is identical to ArrayList, but the internal work is different : LinkedList.get(2) must traverse nodes to reach the element.
    - Important : A linked list is not automatically faster for insertion. The cost of finding the insertion position matters. If you first need to traverse the list to find an index, that traversal is still \(O(n)\).

##  2.3 Time complexity — The interview-critical comparison :
    - Let \(n\) be the number of elements in the list.

| Operation                     | ArrayList           | LinkedList        |
|-------------------------------|---------------------|-------------------|
| `get(index)`                  | \(O(1)\)            | \(O(n)\)          |
| `set(index, value)`           | \(O(1)\)            | \(O(n)\)          |
| Append with `add(value)`      | Amortized \(O(1)\)  | \(O(1)\)          |
| Insert at index 0             | \(O(n)\)            | \(O(1)\)          |
| Remove first element          | \(O(n)\)            | \(O(1)\)          |
| Insert/remove at a known node | Not Applicable dir. | \(O(1)\)          |
| Search by value               | \(O(n)\)            | \(O(n)\)          |
| Iterate through all elements  | \(O(n)\)            | \(O(n)\)          |

    - A few qualifications matter :
        - ArrayList.add(index, value) and indexed removals usually require shifting elements, making them \(O(n)\).
        - LinkedList.add(index, value) is \(O(n)\) to locate the position, followed by \(O(1)\) link updates.
        - Removing a node from a LinkedList is \(O(1)\) when you already have the node or an appropriate iterator position. Finding it by value is generally \(O(n)\).
        - ArrayList resizing occasionally takes \(O(n)\), which is why append performance is described as amortized \(O(1)\).

##  2.4 Why ArrayList is usually the default :
    - Even when both structures have \(O(n)\) traversal, ArrayList often performs better in practice because it has :
        - Better cache locality.
        - Fewer allocations and less per-element memory overhead.
        - No pointer chasing between separate nodes.
        - Constant-time indexed access.
    
    - Production Usage : For most application lists — API results, product collections, configuration data, and retrieved database records — starts with ArrayList unless sour access pattern provides a specific reason to choose something else.

##  2.5 How Java's LinkedList can be useful :
    - One useful distinction : LinkedList implements both List and Deque, so it supports operations at both ends.
    - Example :
                LinkedList<String> tasks = new LinkedList<>();
                tasks.addFirst("Urgent task");
                tasks.addLast("Normal task");
                System.out.println(tasks.removeFirst()); // Urgent task
                System.out.println(tasks.removeLast());  // Normal task

    - These end operations are \(O(1)\).
    - However, if our requirement is simply a queue or deque, ArrayDeque is generally the better default for in-memory processing. It avoids the per-node allocation overhead of LinkedList.

##  2.6 Practical decision framework :
    - Use the following decision rules when writing backend Java code.

    A. Choose ArrayList when :
    - You frequently access elements by index.
    - You append elements and iterate over the list.
    - You store API results, product lists or database query results.
    - You want a strong general-purpose default.

    B. Consider LinkedList when :
    - You specifically need linked-list behavior.
    - You frequently insert or remove elements at either end.
    - You already have an iterator or node position for local insertions/removals.

    C. Consider ArrayDeque when :
    - You need an efficient in-memory queue, stack, or double-ended queue.
    - You do not need List operations such as indexed access.

##  Important corrections :
    Q1 — Is insertion at index 0 always faster in a LinkedList ?
    - Our explanation about having a node reference is correct, but insertion at index 0 is a special case : LinkedList.add(0, value) can insert directly at the head in \(O(1)\), because the implementation maintains a reference to the first node. Traversal is not needed.
    
    Q2 — Binary search :
    - ArrayList supports efficient binary search because indexed access is \(O(1)\), provided the list is sorted. A standard binary search on a LinkedList does not have the same \(O(\log n)\) time complexity because accessing its middle elements requires traversal.
    - One further distinction: both structures perform a general linear search in \(O(n)\), but ArrayList often wins in practice because its elements are stored in a backing array, improving cache locality.


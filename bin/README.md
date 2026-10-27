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

------------------------------------------------------------------------------------------------------
# Topic 03 — HashMap Internals, Hashing, and Collisions
------------------------------------------------------------------------------------------------------
##  About :
    - We will encounter it in Java fundamentals, backend development, caching, data processing, and discussions about time complexity.

##  Part 1 — Why do we need HashMap ?
    1.1 Consider a backend scenario
    - Suppose you are building an e-commerce service with 100,000 products. Each product has a unique product ID :

    | Product ID | Product Name |
    |------------|--------------|
    | 101        | Laptop       |
    | 102        | Keyboard     |
    | 103        | Mouse        |
    | 104        | Monitor      |
    | ...        | ...          |

    - Our Spring Boot service receives a request : Find the product whose ID is 103.
    - One approach is to store products in an ArrayList and iterate until you find the matching ID.
    - Example :
                    for (Product product : products) {
                        if (product.getId() == 103) {
                            return product;
                        }
                    }
    
    - In the worst case, we inspect all 100,000 products. Time complexity : O(n).
    - What if the service needs to perform thousands of such lookups ?
    - We want a data structure that can locate a value using its key without scanning every entry.
    - This is the problem HashMap is designed to solve.
    - Example :
                Map<Integer, String> products = new HashMap<>();

                products.put(101, "Laptop");
                products.put(102, "Keyboard");
                products.put(103, "Mouse");

                System.out.println(products.get(103)); // Output : Mouse
    
    - For a well-distributed hash function, HashMap provides expected O(1) time for basic operations such as get() and put(). This is an expected performance characteristic, not an unconditional guarantee.

    1.2 What makes this possible ?
    - The key idea is hashing. Instead of checking every key sequentially, Java uses a key's hash code to help determine where its entry should be stored.
    - The simplified process is : Key → Hash code → Bucket index → Find entry → Return value
    - For example :
                         Key: 103
                            |
                            v
                        hashCode()
                            |
                            v
                       Hash spreading
                            |
                            v
                      Bucket index: 5
                            |
                            v
                    Find the matching entry
                            |
                            v
                        Return "Mouse"

    - The bucket index above is illustrative, not the actual index calculated for the integer 103. There is an important detail : multiple keys can map to the same bucket. This is called a hash collision, and HashMap must handle it correctly. We'll examine how shortly.

##  Part 2 — Internal Architecture of HashMap :
    2.1 What does HashMap store internally ?
    - In Java, HashMap uses an array of buckets. Each bucket can hold an entry containing a key, a value, and information that helps locate other entries.
    - Conceptually, an entry contains :
                                        static class Node<K, V> {
                                            final int hash;
                                            final K key;
                                            V value;
                                            Node<K, V> next;
                                        }

    - This is a simplified representation of the node structure used by Java's HashMap.
    - Notice four fields :
                            | Field  | Purpose                                                 |
                            |--------|---------------------------------------------------------|
                            | `hash` | Stores the computed hash value                          |
                            | `key`  | Stores the key                                          |
                            | `value`| Stores the associated value                             |
                            | `next` | Links to another node in the same bucket when necessary |
    
    - Important : This node structure is an implementation detail, not part of the public Map API.

    2.2 Visualizing the internal structure :
    - Imagine a simplified bucket array with eight slots.
    - Suppose three entries are inserted : 
                                            map.put(10, "Laptop");
                                            map.put(18, "Keyboard");
                                            map.put(25, "Mouse");

    - For this illustration, assume the bucket-selection function places keys 10 and 18 into the same bucket, while key 25 goes into another bucket.
    - The structure could look like this :
                                            Bucket Array

                                            Index 0  →  null
                                            Index 1  →  [10, "Laptop"] → [18, "Keyboard"] → null
                                            Index 2  →  null
                                            Index 3  →  [25, "Mouse"] → null
                                            Index 4  →  null
                                            Index 5  →  null
                                            Index 6  →  null
                                            Index 7  →  null

    - The exact bucket positions here are illustrative. What matters : A bucket can contain more than one entry. Java needs a way to distinguish those entries when looking up a key. That brings us to hashing and collisions.

##  Part 3 — Understanding Hashing :
    3.1 What is a hash code ?
    - A hash code is an integer associated with an object, produced by its hashCode() method.
    - Every Java object inherits hashCode() from Object, unless its class overrides the method.
    - Example :
                Integer key = 103;
                System.out.println(key.hashCode()); // Ouptut : 103
    
    - For an Integer, the hash code equals its integer value.
    - For other classes, the result depends on their implementation of hashCode().
    - Two different String objects containing the same characters produce the same hash code.
    - Example :
                String first = new String("Java");
                String second = new String("Java");

                System.out.println(first.hashCode() == second.hashCode()); // true
                System.out.println(first == second); // false
                System.out.println(first.equals(second)); // true

    - Why ?
            - first and second are separate objects.
            - Their string contents are equal.
            - String implements hashCode() and equals() based on string content.
            - This distinction will become critical when we study how HashMap identifies keys.

    3.2 How does HashMap calculate a bucket index ?
    - A hash code can be any 32-bit integer. An array, however, requires a valid index within its bounds.
    - Java therefore transforms the hash code and maps it to a bucket index.
    - In modern Java implementations, HashMap uses a hash-spreading operation.
    - Equivalent to : 
                        static int hash(Object key) {
                            int h;
                            return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
                        }
    
    - This is a simplified copy of the relevant hashing logic used by modern OpenJDK implementations.
    - The operation combines the original hash with its upper bits to help distribute keys across buckets.
    - When the bucket array has capacity n, the index is calculated as : index = (n - 1) & hash;
    - This works because HashMap maintains a power-of-two table capacity.
    - For now, remember the sequence :
                                        1. Obtain the key's hashCode().
                                        2. Spread the hash bits.
                                        3. Calculate the bucket index.
                                        4. Search the bucket for the matching key.
    
    - We will examine the bitwise operation and capacity requirements more deeply after we understand collisions.

##  Part 4 — Hash Collisions :
    4.1 What is a collision ?
    - A collision occurs when two different keys map to the same bucket.
    - For example :
                    Key A → Hash value A → Bucket 3
                    Key B → Hash value B → Bucket 3
    
    - Both keys need to be stored, even though the bucket index is the same.
    - A collision does not mean that two keys are equal.
    - It means that the hash table cannot distinguish their storage locations using the bucket index alone.
    - There are two related cases :
                                    - Same bucket, different hash codes : Different hash values map to the same bucket index.
                                    - Same hash code : Different keys produce identical hash codes.

    - Both cases are possible, and Java must handle them.

    4.2 How does HashMap handle collisions ?
    - Historically, Java's HashMap used linked lists within buckets. Modern Java implementations can also convert a heavily populated bucket into a balanced tree.
    - Consider this simplified bucket :
                                              Bucket 3
                                                |
                                                v
                                         [Key A, Value A]
                                                |
                                                v
                                         [Key B, Value B]
                                                |
                                                v
                                         [Key C, Value C]
                                                |
                                                v
                                               null
    
    - When a new entry maps to bucket 3, HashMap examines the existing entries in that bucket.
    - It uses the stored hash and key equality checks to determine whether the key already exists.
    - If the key exists, the associated value is updated.
    - If the key is new, a new entry is added to the bucket.
    - This is why a collision does not cause one key's value to overwrite another unrelated key's value.

    4.3 What happens when a bucket becomes too crowded ?
    - Modern Java's HashMap can convert a long bucket chain into a tree to improve lookup performance.
    - In typical OpenJDK implementations :
                                            - The treeification threshold is 8 entries.
                                            - The minimum table capacity for treeification is 64.
                                            - If the table is smaller, resizing may be attempted instead.

    - These are implementation details, not guarantees of the Map interface.
    - Tree-based buckets can improve collision-heavy lookup performance, typically toward \(O(\log n)\), although exact behavior depends on key characteristics and implementation details.
    - For an ordinary, well-distributed HashMap, basic operations such as get() and put() are expected to take \(O(1)\) time.

##  Part 5 — The Critical Relationship Between equals() and hashCode() :
    - This is one of the most frequently tested parts of Java Collections.
    
    5.1 The contract :
    - Java requires the following relationship : If a.equals(b) is true, then a.hashCode() must equal b.hashCode().
    - The reverse is not required. Two objects can have the same hash code but still be unequal.
    - For example :
                    String first = "FB";
                    String second = "Ea";

                    System.out.println(first.hashCode());
                    System.out.println(second.hashCode());
                    System.out.println(first.equals(second));

    - Both strings have the same hash code, but they are not equal. This is a valid hash collision.

    5.2 What if we override equals() but not hashCode() ?
    - Consider a custom class :
                                    class Product {
                                        private final int id;

                                        Product(int id) {
                                            this.id = id;
                                        }

                                        @Override
                                        public boolean equals(Object obj) {
                                            if (this == obj) {
                                                return true;
                                            }

                                            if (!(obj instanceof Product other)) {
                                                return false;
                                            }

                                            return this.id == other.id;
                                        }
                                    }
    
    - Suppose we use it as a key :
                                    Map<Product, String> products = new HashMap<>();
                                    products.put(new Product(101), "Laptop");
                                    System.out.println(products.get(new Product(101)));

    - We might expect "Laptop" because both keys have the same product ID.
    - But without overriding hashCode(), this expectation is not guaranteed to hold.
    - The default Object.hashCode() is not based on your id field. Consequently, two logically equal Product objects may be assigned different hash codes.
    - They may be routed to different buckets, preventing the map from finding the original entry through the second key.

    5.3 The correct implementation :
    - Example :
                import java.util.Objects;

                class Product {
                    private final int id;

                    Product(int id) {
                        this.id = id;
                    }

                    @Override
                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }

                        if (!(obj instanceof Product other)) {
                            return false;
                        }

                        return this.id == other.id;
                    }

                    @Override
                    public int hashCode() {
                        return Objects.hash(id);
                    }
                }

    - Now, two Product objects with the same ID produce equal hash codes and compare as equal.
    - Key takeaway : When overriding equals(), we should also override hashCode() consistently. The fields used to determine equality should generally also determine the hash code.

##  Part 6 — Load Factor and Resizing :
    - A HashMap does not allocate a separate bucket for every entry in advance.
    - It maintains a bucket array and grows it when the number of entries exceeds its resize threshold.

    6.1 What is the load factor ?
    - The load factor controls how full the table can become before resizing is triggered.
    - The default load factor is 0.75.
    - For example, if the table capacity is 16 :
                                                    Capacity = 16
                                                    Load factor = 0.75
                                                    Resize threshold = 16 × 0.75 = 12
    
    - When the number of entries exceeds the threshold, the map resizes.
    - In modern OpenJDK implementations, the table capacity generally doubles during a resize, subject to implementation limits.
    - Resizing requires entries to be redistributed across the larger table. Therefore, an individual insertion that triggers resizing can be expensive.
    - However, HashMap.put() remains expected \(O(1)\) under normal hashing assumptions, with occasional resizing costs amortized across insertions.
    
    6.2 Why not use a very high load factor ?
    - A higher load factor can reduce memory overhead because the table resizes less frequently.
    - However, a more crowded table can increase collisions and reduce lookup performance.
    - A lower load factor may improve distribution at the cost of allocating more bucket space.
    - The default 0.75 is a practical compromise for general use.

##  Part 7 — Time Complexity Summary :

| Operation             | Expected / Typical Complexity | Important Qualification                                 |
|-----------------------|-------------------------------|---------------------------------------------------------|
| `put(key, value)`     | \(O(1)\)                      | Occasional resizing can cost \(O(n)\)                   |
| `get(key)`            | \(O(1)\)                      | Depends on hash distribution and collision handling     |
| `containsKey(key)`    | \(O(1)\)                      | Same basic lookup considerations                        |
| `remove(key)`         | \(O(1)\)                      | Depends on bucket structure                             |
| Iterating all entries | \(O(n + c)\)                  | `c` is table capacity                                   |

    - For interviews, avoid claiming that HashMap always performs every operation in constant time.
    - A more accurate statement is : HashMap provides expected constant-time basic operations when hash codes are distributed well. Collisions and resizing can increase the cost of individual operations.

##  Concepts to Remember :
    - Equal objects must have equal hash codes; unequal objects can share hash codes.
    - A collision does not mean two keys are equal. Equality determines whether a mapping already exists.
    - Expected lookup complexity and amortized insertion complexity are different concepts.

------------------------------------------------------------------------------------------------------
# Topic 04 — Comparable vs. Comparator
------------------------------------------------------------------------------------------------------
##  Part 1 — Why Do We Need Comparable and Comparator ?
    - Imagine we have the following Employee objects :
                                                            Employee e1 = new Employee(103, "Amit", 80000);
                                                            Employee e2 = new Employee(101, "Riya", 95000);
                                                            Employee e3 = new Employee(102, "Rahul", 70000);
    - We place them in a list :
                                List<Employee> employees = new ArrayList<>();
                                employees.add(e1);
                                employees.add(e2);
                                employees.add(e3);
    
    - Now we want to sort them.
    - Possible requirements include:
        - Sort by employee ID.
        - Sort by salary.
        - Sort alphabetically by name.
        - Sort by salary descending, then by name ascending.
    
    - The problem : Java knows how to sort numbers and strings, but it cannot automatically determine how two arbitrary Employee objects should be ordered.
    - Java needs a rule that answers : Given two employees, which one should come first ?
    - This is where Comparable and Comparator come in.
    - The Core Difference :

| Feature                          | `Comparable<T>`                     | `Comparator<T>`                                |
|----------------------------------|-------------------------------------|------------------------------------------------|
| **Purpose**                      | Defines a type's natural ordering   | Defines a comparison rule                      |
| **Package**                      | `java.lang`                         | `java.util`                                    |
| **Main method**                  | `compareTo(T other)`                | `compare(T a, T b)`                            |
| **Where comparison logic lives** | Inside the class being compared     | In a separate comparator                       |
| **Number of ordering rules**     | Typically one natural ordering      | Multiple custom orderings                      |
| **Common use**                   | Default sorting behavior            | Sorting differently for different requirements |

    - Simple mental model :
    - Comparable : How should objects of this class normally be ordered ?
    - Comparator : How should I order these objects for this particular requirement ?
    - For example, an employee might have a natural ordering by ID, but the business may also require sorting employees by salary or name.
    - We can support all these requirements without changing the employee's natural ordering.

##  Part 2 — Comparable: Defining Natural Ordering :
    2.1 What is Comparable ?
    - Comparable<T> is an interface in Java that allows a class to define its natural ordering.
    - Its essential method is :
                                public interface Comparable<T> {
                                    int compareTo(T other);
                                }
    
    - We implement Comparable when we want objects of your class to have a default comparison rule.
    - How does compareTo() work ?
    - Suppose we compare employee IDs : employee1.compareTo(employee2);
    - The result indicates their relative ordering :

    | Result             | Meaning                                   |
    |--------------------|-------------------------------------------|
    | Negative integer   | `employee1` comes before `employee2`      |
    | Zero               | Both are equivalent under this ordering   |
    | Positive integer   | `employee1` comes after `employee2`       |

    - Important : The contract requires the correct sign, not specifically -1, 0, or 1.
    - For example, compareTo() can return -5, 0, or 12.

    2.2 Implementing Comparable :
    - Let's make employee ID the natural ordering.

                                                    import java.util.ArrayList;
                                                    import java.util.Collections;
                                                    import java.util.List;

                                                    class Employee implements Comparable<Employee> {

                                                        private final int id;
                                                        private final String name;
                                                        private final double salary;

                                                        public Employee(int id, String name, double salary) {
                                                            this.id = id;
                                                            this.name = name;
                                                            this.salary = salary;
                                                        }

                                                        public int getId() {
                                                            return id;
                                                        }

                                                        public String getName() {
                                                            return name;
                                                        }

                                                        public double getSalary() {
                                                            return salary;
                                                        }

                                                        @Override
                                                        public int compareTo(Employee other) {
                                                            return Integer.compare(this.id, other.id);
                                                        }

                                                        @Override
                                                        public String toString() {
                                                            return "Employee{id=" + id + ", name='" + name + '\'' + ", salary=" + salary + '}';
                                                        }
                                                    }

                                                    public class ComparableDemo {

                                                        public static void main(String[] args) {

                                                            List<Employee> employees = new ArrayList<>();

                                                            employees.add(new Employee(103, "Amit", 80000));
                                                            employees.add(new Employee(101, "Riya", 95000));
                                                            employees.add(new Employee(102, "Rahul", 70000));

                                                            Collections.sort(employees);

                                                            employees.forEach(System.out::println);
                                                        }
                                                    }

    - Expected output : 
                        Employee{id=101, name='Riya', salary=95000.0}
                        Employee{id=102, name='Rahul', salary=70000.0}
                        Employee{id=103, name='Amit', salary=80000.0}
    
    - The objects are sorted by employee ID because compareTo() defines that ordering.

    What happens internally ?
    - When we call : Collections.sort(employees);
    - Java sorts the list using the elements' natural ordering. Because Employee implements Comparable<Employee>, its compareTo() method supplies the comparison logic.
    - We can also use : employees.sort(null);
    - Passing null as the comparator requests natural ordering.

    Why use Integer.compare() ?
    - A tempting implementation is : return this.id - other.id;
    - Avoid this pattern for general integer comparison because subtraction can overflow for extreme integer values.
    - Prefer : return Integer.compare(this.id, other.id);
    - It expresses the intent directly and avoids that overflow problem.

##  Part 3 — Comparator: Defining Custom Ordering :
    3.1 What is Comparator ?
    - Comparator<T> is an interface in java.util that defines how two objects should be compared.
    - Its main method is : int compare(T a, T b);
    - Unlike Comparable, the comparison logic does not need to be implemented inside the class being sorted.
    - For example, our Employee class has a natural ordering by ID. Suppose the requirements change :
        - Today : sort by salary.
        - Tomorrow : sort by name.
        - Next week : sort by salary descending, then name ascending.
    
    - We can implement these rules using separate comparators.
    - The key advantage : Multiple ordering strategies can coexist without modifying the Employee class.

    3.2 Approach 1 — Using a Lambda :
    - Java allows us to define a Comparator using a lambda expression.
    - Sort by salary ascending : employees.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary())); ***
    - The lambda compares the salaries of two employees.
    - If e1 has a lower salary, the result is negative, so e1 comes before e2.
    - Sort by salary descending : employees.sort((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary())); ***
    - Notice that we reverse the argument order.
    - Sort by name alphabetically : employees.sort((e1, e2) -> e1.getName().compareTo(e2.getName())); ***
    - Since String implements Comparable<String>, we can use its natural ordering.

    Why can we pass a lambda to sort() ?
    - The List.sort() method accepts a Comparator<? super E>.
    - Comparator is a functional interface because it has one abstract method, compare(). A lambda expression can therefore provide its implementation.
    

    3.3 Approach 2 — Using Comparator Utility Methods :
    - Java provides methods that make comparator code more readable.
    - Sort by salary ascending : employees.sort(Comparator.comparingDouble(Employee::getSalary)); ***
    - Sort by salary descending : employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed()); ***
    - Sort by name : employees.sort(Comparator.comparing(Employee::getName)); ***
    - These approaches are generally preferable to writing custom comparison logic for simple fields.

    What is Employee::getSalary ?
    - This is a method reference.
    - It is a concise way to express the same idea as : employee -> employee.getSalary()
    - The Comparator.comparingDouble() method extracts a numeric value from each employee and compares those values.

##  Part 4 — Comparator Chaining :
    - This is particularly important for practical backend development and interviews.
    - Consider this requirement : Sort employees by salary in descending order. If two employees have the same salary, sort them by name in ascending order.
    - We can implement it as follows :
                                        Comparator<Employee> employeeComparator = Comparator.comparingDouble(Employee::getSalary).reversed().thenComparing(Employee::getName);
                                        employees.sort(employeeComparator);
    A. How does this work ?
    - Suppose the employees are :

                                    | ID   | Name  | Salary   |
                                    |------|-------|----------|
                                    | 101  | Riya  | 95,000   |
                                    | 102  | Amit  | 80,000   |
                                    | 103  | Rahul | 80,000   |
                                    | 104  | Zoya  | 70,000   |

                                    **The sorted result is : **

                                    | ID   | Name  | Salary   |
                                    |------|-------|----------|
                                    | 101  | Riya  | 95,000   |
                                    | 102  | Amit  | 80,000   |
                                    | 103  | Rahul | 80,000   |
                                    | 104  | Zoya  | 70,000   |

    - Employees with the same salary are ordered alphabetically.
    - The comparison proceeds in this order :
        1. Compare salary in descending order.
        2. If salaries differ, use that result.
        3. If salaries are equal, compare names in ascending order.

    B. The thenComparing() principle :
    - Comparator.comparing(Employee::getDepartment).thenComparing(Employee::getName).thenComparingInt(Employee::getId);
    - This sorts by :
                        1. Department.
                        2. Name, when departments are equal.
                        3. ID, when both department and name are equal.
    
    - Each subsequent comparison is used only when the preceding comparison considers the two objects equal.

    C. A subtle point about reversed() :
    - Consider : Comparator.comparingDouble(Employee::getSalary).reversed().thenComparing(Employee::getName);
    - This reverses the salary comparator, not the entire final chained comparator.
    - Therefore, salary is descending while name remains ascending.
    - If we reverse the entire comparator after chaining, we reverse both ordering rules.

##  Part 5 — Comparable vs. Comparator: Internal and Practical Differences :

    5.1 Side-by-side implementation : 
    - Comparable :
                        class Employee implements Comparable<Employee> {
                            private final int id;

                            Employee(int id) {
                                this.id = id;
                            }

                            @Override
                            public int compareTo(Employee other) {
                                return Integer.compare(this.id, other.id);
                            }
                        }

    - Comparator : Comparator<Employee> byId = Comparator.comparingInt(Employee::getId);
    - The first defines a natural ordering inside the class. The second defines an independent ordering strategy.

    5.2 Which should we use ?

    | Situation                                    | Recommended Approach                             |
    |----------------------------------------------|--------------------------------------------------|
    | A class has a meaningful default ordering    | `Comparable`                                     |
    | Need multiple sorting rules                  | `Comparator`                                     |
    | Cannot modify the class being sorted         | `Comparator`                                     |
    | Need sorting by multiple fields              | `Comparator` with chaining                       |
    | Natural ordering in a `TreeSet` or `TreeMap` | `Comparable`, or provide a `Comparator`          |
    | Sort list differently in different contexts  | `Comparator`                                     |

    - Practical recommendation : Use Comparable when a natural ordering is genuinely appropriate. Use Comparator for business-specific ordering requirements.
    - Not every class needs a natural ordering. For example, an employee does not inherently have to be ordered by salary, name, or ID that depends on the application.

##  Part 6 — Important SDE-2 Concepts :

    6.1 Comparison equality is not necessarily object equality :
    - Suppose two employees have different IDs but the same salary.
    - Comparator<Employee> bySalary = Comparator.comparingDouble(Employee::getSalary);
    - For these employees, bySalary.compare(e1, e2) returns 0 if their salaries are equal.
    - This means they are equivalent under that comparator. It does not necessarily mean : e1.equals(e2) returns true
    - This distinction becomes especially important when using sorted collections.

    6.2 How do TreeSet and TreeMap use comparators ?
    - A TreeSet or TreeMap uses natural ordering or a supplied comparator to organize its elements or keys.
    - For example : Set<Employee> employees = new TreeSet<>(Comparator.comparingDouble(Employee::getSalary)); ***
    - This set uses salary ordering.
    - Important consequence : If the comparator returns 0 for two employees, TreeSet treats them as equivalent for set membership. It will not retain both as separate elements, even if their IDs differ and their equals() method would return false.
    - For example, two employees with the same salary may collapse into a single entry in this TreeSet.
    - If we want to retain employees with equal salaries, we add a tie-breaker.
    - Example : Set<Employee> employees = new TreeSet<>(Comparator.comparingDouble(Employee::getSalary).thenComparingInt(Employee::getId));
    - Now employees with different IDs can remain distinct even when their salaries match.
    - For a TreeMap, the corresponding rule applies to keys : keys that compare as 0 are treated as equivalent for map-key purposes.
    - Interview takeaway : A comparator used by a sorted set or map should generally be consistent with equals() when we want those collections to follow the general Set or Map equality semantics.
    
    6.3 The comparison contract :
    - Both Comparable and Comparator have contracts that matter.
    - For compareTo() and compare() :
                                        - A negative result means the first object comes before the second.
                                        - Zero means the objects are equivalent under that ordering.
                                        - A positive result means the first object comes after the second.
                                        - The ordering must be consistent and transitive.
    
    - For example, if A < B and B < C, then A < C must hold.
    - An inconsistent comparator can produce unexpected sorting results and can cause sorted collections to behave incorrectly.

##  Part 7 — Time Complexity :
    - For an array-backed list, Java's object sorting methods typically use TimSort, with a worst-case time complexity of O(n log n).

| Operation                       | Typical Complexity                                       |
|---------------------------------|----------------------------------------------------------|
| Sort a list using `Comparable`  | \(O(n \log n)\) worst case                               |
| Sort a list using `Comparator`  | \(O(n \log n)\) worst case                               |
| Compare two employee IDs        | \(O(1)\)                                                 |
| Compare two strings             | Depends on the strings contents and common prefix length |
| Insert into a `TreeSet`         | \(O(\log n)\)                                            |
| Search in a `TreeSet`           | \(O(\log n)\)                                            |

    - Comparable and Comparator themselves do not determine sorting complexity. The algo. used by the sorting method does.
    - Also, expensive comparison logic can increase the actual runtime even when the sorting algorithm performs O(n log n) comparisons.

##  Correction in the Understandings :
    Q1. What happens if compareTo() violates transitivity ?
    - Transitivity means that if A < B and B < C, then A < C must also hold.

        If this contract is violated :
        - The sorting order may become inconsistent.
        - Sorting algorithms may produce unexpected results or, in some cases, throw an IllegalArgumentException.
        - Sorted collections such as TreeSet and TreeMap may behave unpredictably because their internal structure relies on a consistent ordering.
    - Interview takeaway : Comparison logic must define a consistent ordering, not merely work for individual pairs.

    Q2. Why should ordering be consistent with equals()?
    - The key issue is that TreeSet and TreeMap use comparison results to determine whether keys or elements are duplicates. They do not rely on equals() for this purpose.

        Ideally, the following should agree:
        - a.equals(b) returns true.
        - The comparator returns 0 for a and b.
        If they disagree, surprising behavior can occur.

    - Example : Two distinct employees have the same salary but different IDs. A salary-only comparator returns 0, so a TreeSet considers them equivalent and retains only one—even though equals() might consider them different.
    - Consistency with equals() is strongly recommended, although it is not strictly required by the Comparator contract.

------------------------------------------------------------------------------------------------------
# Topic 04 — Generics & Wildcards
------------------------------------------------------------------------------------------------------
##  4.1 Why Do We Need Generics ?
    - Let's start with a problem. Suppose we need a list of employee IDs.
    - Without generics, we could write :
                                            List employees = new ArrayList();
                                            employees.add(101);
                                            employees.add(102);
                                            employees.add("Rahul");
    
    - This code compiles, even though the list is intended to contain employee IDs.
    - When retrieving elements, we encounter another problem : Integer employeeId = (Integer) employees.get(0);
    - We must explicitly cast the retrieved value. If we accidentally retrieve the "Rahul" element and cast it to Integer, Java throws a ClassCastException at runtime.
    - The problem : 
    - Raw collections introduce three major risks :
    - Type safety : Objects of unintended types can enter the collection.
    - Explicit casting : Retrieved elements often require casts.
    - Runtime errors : Invalid casts may fail only when the code executes.

    - The solution : Generics
    - Example :
                List<Integer> employeeIds = new ArrayList<>();

                employeeIds.add(101);
                employeeIds.add(102);

                // Compile-time error:
                // employeeIds.add("Rahul");

                Integer employeeId = employeeIds.get(0);
    
    - The declaration List<Integer> tells the compiler that this list is intended to contain integers.
    - Java checks that restriction at compile time, and retrieving an element does not require an explicit cast.
    - Key takeaway : Generics allow classes, interfaces, and methods to work with specified types while preserving compile-time type safety.


##  4.2 Understanding the Syntax :
    - Consider this declaration : List<String> names = new ArrayList<>();
    - Each part has a purpose :
                                | Part          | Meaning                                                              |
                                |---------------|----------------------------------------------------------------------|
                                | `List`        | Generic interface                                                    |
                                | `<String>`    | Type argument supplied to the interface                              |
                                | `ArrayList<>` | Concrete implementation                                              |
                                | `<>`          | Diamond operator. Java infers the type argument from the declaration |
    
    - The type parameter is commonly named T, but Java does not require that particular name.
    - Common conventions include :
                                    | Symbol | Convention               | Example                        |
                                    |--------|--------------------------|--------------------------------|
                                    | `T`    | Type                     | `Box<T>`                       |
                                    | `E`    | Element                  | `List<E>`                      |
                                    | `K`    | Key                      | `Map<K, V>`                    |
                                    | `V`    | Value                    | `Map<K, V>`                    |
                                    | `R`    | Result or return type    | Generic transformation methods |

    - These are naming conventions, not reserved keywords.
    - A crucial distinction :
                                List<Integer> numbers = new ArrayList<>();
                                List<String> names = new ArrayList<>();

    - Although both use ArrayList, they represent different parameterized types at compile time.
    - We cannot do this :
                            List<Integer> numbers = new ArrayList<>();
                            numbers = new ArrayList<String>(); // Compile-time error
    
    - The generic type argument constrains which objects the variable can reference.

##  4.3 Generic Classes :
    - A generic class allows us to define a class once and use it with different data types.

    4.3.1 Without generics :
    - Imagine creating a container that stores one value.
    - Example :
                class Box {
                    private Object value;

                    public void setValue(Object value) {
                        this.value = value;
                    }

                    public Object getValue() {
                        return value;
                    }
                }
    - Usage :
                Box box = new Box();
                box.setValue("Java");
                String language = (String) box.getValue();
    
    - The problem is that Object can hold any reference type. We must cast the result, and the compiler cannot guarantee that the value is a String.
    
    4.3.2 With generics :
    - Example :
                class Box<T> {
                    private T value;

                    public void setValue(T value) {
                        this.value = value;
                    }

                    public T getValue() {
                        return value;
                    }
                }
    - Usage :
                Box<String> languageBox = new Box<>();
                languageBox.setValue("Java");

                String language = languageBox.getValue();

                Box<Integer> numberBox = new Box<>();
                numberBox.setValue(100);
    
    4.3.3 How does this work ?
    - When we declare : Box<String> languageBox = new Box<>();
    - T represents String for that parameterized use of the class.
    - Consequently, the compiler checks the following operations :
                                                                    languageBox.setValue("Java"); // Valid
                                                                    languageBox.setValue(100);    // Compile-time error

    - The same class can be reused for multiple types without sacrificing type safety.

    4.3.4 Practical backend application :
    - Suppose we're building an API response wrapper for your Spring Boot application.
    - We might want to return an employee, a list of employees, or a message using the same response structure.
    - A generic wrapper makes this possible :
    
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
##  1 Why Do We Need Generics ?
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


##  2 Understanding the Syntax :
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

##  3 Generic Classes :
    - A generic class allows us to define a class once and use it with different data types.

    3.1 Without generics :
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
    
    3.2 With generics :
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
    
    3.3 How does this work ?
    - When we declare : Box<String> languageBox = new Box<>();
    - T represents String for that parameterized use of the class.
    - Consequently, the compiler checks the following operations :
                                                                    languageBox.setValue("Java"); // Valid
                                                                    languageBox.setValue(100);    // Compile-time error

    - The same class can be reused for multiple types without sacrificing type safety.

    3.4 Practical backend application :
    - Suppose we're building an API response wrapper for your Spring Boot application.
    - We might want to return an employee, a list of employees, or a message using the same response structure.
    - A generic wrapper makes this possible : 
                                                class ApiResponse<T> {
                                                    private final boolean success;
                                                    private final T data;
                                                    private final String message;

                                                    public ApiResponse(boolean success, T data, String message) {
                                                        this.success = success;
                                                        this.data = data;
                                                        this.message = message;
                                                    }

                                                    public boolean isSuccess() {
                                                        return success;
                                                    }

                                                    public T getData() {
                                                        return data;
                                                    }

                                                    public String getMessage() {
                                                        return message;
                                                    }
                                                }

    - We could use it as follows :
                                        ApiResponse<String> messageResponse = new ApiResponse<>(true, "Employee created", "Success");
                                        ApiResponse<Integer> idResponse = new ApiResponse<>(true, 101, "Employee ID");
                                        ApiResponse<List<String>> namesResponse = new ApiResponse<>(true, List.of("Rahul", "Priya"), "Success");

    - Design insight : Generics allow one reusable abstraction to represent multiple payload types while preserving type information at compile time.

##  4 Generic Methods :
    - A generic method declares its own type parameter. It does not require the enclosing class to be generic.
    - For example :
                    public static <T> void printValue(T value) {
                        System.out.println(value);
                    }
    
    - Usage :
                printValue("Java");
                printValue(100);
                printValue(25.5);
    
    - Java infers the appropriate type argument from each invocation.

    4.1 Understand the syntax :
    - public static <T> void printValue(T value)

        - public : Access modifier.
        - static : The method belongs to the class.
        - <T> : Declares a method-level type parameter.
        - void : Return type.
        - T value : The parameter uses the declared type parameter.
        - The <T> declaration appears before the return type.
    
    4.2 A generic method returning a value :
                                            public static <T> T getFirst(List<T> items) {
                                                return items.get(0);
                                            }
    - Usage :
                String firstName = getFirst(List.of("Rahul", "Priya"));
                Integer firstNumber = getFirst(List.of(10, 20, 30));

    - The return type follows the list's element type.

    4.3 Generic class vs. generic method :
    
| Generic Class                                      | Generic Method                                           |
|----------------------------------------------------|----------------------------------------------------------|
| Declares a type parameter at class level           | Declares a type parameter at method level                |
| Example: `class Box<T>`                            | Example: `<T> T getFirst(List<T> items)`                 |
| Type param. avail. across class's instance members | Type parameter avail. within method's signature and body |

    - A class can be generic, a method can be generic, or both can be generic.

##  5. Bounded Type Parameters :
    - Sometimes, allowing every possible type is too permissive.
    - Suppose we want a method that calculates the sum of two numbers.
    - This will not compile :
                                public static <T> T add(T first, T second) {
                                    return first + second;
                                }
    - Why ?
    - The compiler knows that T is some type, but it cannot assume that every possible type supports addition.
    - We need to restrict the allowed types.

    5.1 Upper-bounded type parameters :
    
    public static <T extends Number> double sum(T first, T second) {
        return first.doubleValue() + second.doubleValue();
    }

    - Usage :
                System.out.println(sum(10, 20));
                System.out.println(sum(10.5, 20.5));

    - Here, T extends Number means that T must be Number or a subtype of Number.
    - Because Number defines doubleValue(), the compiler allows the method to invoke it on values of type T.
    - Examples of valid type arguments include Integer, Double, and Long.
    - String is not valid because it does not extend Number.
    - Important : In Java generics, extends is used for both class inheritance and interface implementation constraints.
    - For example : <T extends Comparable<T>> ***
    - This restricts T to types that implement Comparable<T>.

    5.2 Multiple bounds :
    - A type parameter can have multiple bounds : <T extends Number & Comparable<T>>
    - This means that T must extend Number and implement Comparable<T>.
    - When combining a class and interfaces, the class bound must appear first.

##  6. Wildcards: The Core Concept :
    - Now we reach one of the most important parts of this lesson.
    - Suppose we have : List<Integer> integers = List.of(10, 20, 30);
    - Can you pass this list to a method expecting List<Number> ?
    
    public static void processNumbers(List<Number> numbers) {
        // Process numbers
    }

    // Does not compile:
    processNumbers(integers);

    - No. List<Integer> is not a subtype of List<Number>.
    - This is true even though Integer is a subtype of Number.
    
    6.1 Why does Java impose this restriction ?
    - Imagine Java allowed the assignment :
                                                List<Integer> integers = new ArrayList<>();

                                                // Hypothetically allowed, but actually invalid:
                                                List<Number> numbers = integers;

                                                numbers.add(3.14);
    
    - The original list would now contain a Double, even though it is supposed to contain only integers.
    - Java prevents this situation by making generic types invariant.

    6.2 The solution - Wildcards :
    - Wildcards let us express a range of acceptable generic types.
    - Let's examine each one.
    - There are three main forms :

| Wildcard             | Meaning                                                                |
|----------------------|------------------------------------------------------------------------|
| `<?>`                | A list or other parameterized type with some unknown type argument     |
| `<? extends Number>` | A type argument that is `Number` or a subtype of `Number`              |
| `<? super Integer>`  | A type argument that is `Integer` or a supertype of `Integer`          |

##  7. Unbounded Wildcard : <?>
    - Consider :
                    public static void printElements(List<?> items) {
                        for (Object item : items) {
                            System.out.println(item);
                        }
                    }
    
    - This method accepts lists of different element types :
                                                                printElements(List.of(1, 2, 3));
                                                                printElements(List.of("Java", "Spring"));
                                                                printElements(List.of(10.5, 20.5));
    
    - The method does not need to know the list's exact element type. It only needs to read and print the elements.

    7.1 What can you do with List<?> ?
    - We can :
                - Read elements as Object.
                - Iterate through the list.
                - Check its size.
                - Perform operations that do not require knowing the element type.
    
    - We generally cannot add a non-null value :
                                                    public static void process(List<?> items) {
                                                        // Does not compile:
                                                        // items.add("Java");
                                                    }
    
    - The actual list might be a List<Integer>, List<String>, or another type. The compiler cannot establish that "Java" is safe for all possibilities.
    - Use <?> when we need to work with a generic structure without depending on its element type.

##  8. Upper-Bounded Wildcard : <? extends T>
    - Suppose we need a method that accepts a list of numbers and calculates their sum.
    - We want to support :
                            - List<Integer>
                            - List<Double>
                            - List<Long>
    
    - Instead of writing separate methods, we use :
                                                    public static double sumNumbers(List<? extends Number> numbers) {
                                                        double sum = 0;

                                                        for (Number number : numbers) {
                                                            sum += number.doubleValue();
                                                        }

                                                        return sum;
                                                    }
    
    - Usage :
                System.out.println(sumNumbers(List.of(1, 2, 3)));
                System.out.println(sumNumbers(List.of(1.5, 2.5, 3.5)));
    
    - The wildcard allows the method to accept lists whose element type is Number or a subtype of Number.
    
    8.1 Why is reading allowed ?
    - Regardless of the actual type argument, every element can safely be treated as a Number.
    - Therefore : Number number = numbers.get(0); is valid.
    
    8.2 Why is adding restricted ?
    - Consider :
                    public static void process(List<? extends Number> numbers) {
                        // Does not compile:
                        // numbers.add(10);
                    }

    - The list could be a List<Double>. Adding an Integer would violate that list's element-type restriction.
    - We can read elements as Number, but we cannot safely add arbitrary Number instances.
    - Important nuance : An upper-bounded wildcard is useful when you want to consume values from a collection of an unknown subtype.
    - This is the source of the extends half of the PECS rule, which we'll cover shortly.

##  9. Lower-Bounded Wildcard : <? super T>
    - Now consider a method that adds integers to a list.
    - We want it to work with :
                                - List<Integer>
                                - List<Number>
                                - List<Object>
    - We can write :
                        public static void addIntegers(List<? super Integer> numbers) {
                            numbers.add(10);
                            numbers.add(20);
                            numbers.add(30);
                        }
    
    - All three lists can safely accept an Integer.
    
    9.1 Why does this work ?
    - Integer extends Number, and Number extends Object.
    - Every Integer is therefore also a valid Number and Object.
    - The compiler allows us to add an Integer to a list whose element type is Integer, Number, or Object.
    
    9.2 What can you read ?
    - Example :
                public static void process(List<? super Integer> numbers) {
                    Object value = numbers.get(0);
                }
    
    - The compiler only guarantees that a retrieved element can be treated as an Object.
    - The actual element type might be Object, Number, or Integer. We cannot safely assume that the retrieved element is an Integer.
    - Use <? super T> when we need to insert values of type T into a collection.

##  10. The PECS Principle :
    - This is the most important rule to remember when working with wildcards.
    - PECS = Producer Extends, Consumer Super.
    - It helps us choose between extends and super.

    10.1 Producer Extends :
    - Use ? extends T when a collection produces values that our code wants to read as T.
    - Example :
                public static double calculateTotal(List<? extends Number> numbers) {
                    double total = 0;

                    for (Number number : numbers) {
                        total += number.doubleValue();
                    }

                    return total;
                }
    
    - The list supplies numbers to the method.
    - We can read those numbers safely as Number, but we cannot add arbitrary numbers to the list.

    10.2 Consumer Super :
    - Use ? super T when a collection consumes values that our code wants to insert.
    - Example :
                public static void copyIntegers(List<? extends Integer> source, List<? super Integer> destination) {
                    for (Integer number : source) {
                        destination.add(number);
                    }
                }
    
    - Here : 
                - source produces integers.
                - destination consumes integers.
    
    - The source could be a list of Integer or a subtype of Integer—although Integer is final, so there are no such subtypes in this particular example.
    - The destination could be a List<Integer>, List<Number>, or List<Object>.
    - For a more general copy operation, Java's Collections.copy() uses the same principle.

    10.3 PECS reference table :
                                | Requirement                               | Prefer       |
                                |-------------------------------------------|--------------|
                                | Read values of type `T` from a collection | `? extends T`|
                                | Add values of type `T` to a collection    | `? super T`  |
                                | Both read and write the exact same type   | `List<T>`    |
                                | Work without depending on  element type   | `List<?>`    |

    - Important : PECS is a design guideline, not an absolute restriction. For example, we can add null to many collections with an extends wildcard, but we cannot safely add an arbitrary non-null value of type T.

##  11. Understanding Type Erasure :
    - Generics are primarily a compile-time feature in Java.
    - Java uses type erasure to implement most generic types. Broadly, the compiler removes or replaces generic type information as it translates generic code into bytecode, inserting necessary casts and enforcing type constraints.
    - Consider :
                    List<String> names = new ArrayList<>();
                    names.add("Rahul");
                    String name = names.get(0);
    
    - Conceptually, the generated bytecode uses a collection that stores objects and casts the retrieved value to String.
    - We generally cannot determine at runtime whether a collection variable was declared as List<String> or List<Integer> using ordinary instanceof checks.
    - For example, this is invalid :
                                        // Invalid :
                                        if (names instanceof List<String>) {
                                            // ...
                                        }
    But this is valid :
                            if (names instanceof List<?>) {
                                // ...
                            }
    
    - The runtime can check whether an object is a List, but it cannot ordinarily check the generic type argument in that way.

    11.1 Common restrictions caused by type erasure :
    
    A. We cannot instantiate a type parameter directly :
    - The runtime does not have the necessary concrete type information to instantiate T this way.
    - Example :
                    class Box<T> {
                        // Invalid:
                        // T value = new T();
                    }
    
    B. We cannot create generic arrays directly :
    - Example : List<String>[] lists = new List<String>[10]; // Invalid
    - Generic arrays are restricted because arrays retain their component type at runtime, while generic type arguments are generally erased.

    C. We cannot overload methods solely by their generic type arguments :
    - For example, these two methods cannot coexist :
                                                        // Invalid overload pair :
                                                        void process(List<String> values) { }
                                                        void process(List<Integer> values) { }
    
    - After type erasure, both have the same erased parameter type : List.

    11.2 Why this matters :
    - Type erasure explains why ?
        - Generic type arguments are not generally available at runtime.
        - Some generic declarations are prohibited.
        - Java's generic type system is enforced primarily by the compiler.

    - For now, understand the concept and the practical restrictions. We do not need to memorize every bytecode transformation.

##  12. Common Mistakes to Avoid :

| Mistake                                                             | Correct Understanding                                                   |
|---------------------------------------------------------------------|-------------------------------------------------------------------------|
| Assuming `List<Integer>` is a subtype of `List<Number>`             | Generic types are invariant in Java.                                    |
| Assuming `List<? extends Number>` accepts arbitrary `Number` values | We cannot safely add arbitrary non-null numbers to it.                  |
| Assuming `List<? super Integer>` returns `Integer` from `get()`     | The retrieved value is only guaranteed to be an `Object`.               |
| Using raw types unnecessarily                                       | Prefer parameterized types such as `List<String>`.                      |
| Using `<?>` when you need to add elements                           | Choose a suitable type parameter or lower-bounded wildcard.             |
| Thinking `extends` applies only to classes                          | It can also constrain a type parameter to implement an interface.       |
| Thinking generics provide full runtime type information             | Type erasure removes most generic type information at runtime.          |

##  13. Practical Applications in Spring Boot :
    - Generics appear throughout Java backend development.

    13.1 API response wrappers :
    - One reusable class can represent different response payloads.
    - Example :
                    ApiResponse<Employee> response;
                    ApiResponse<List<Employee>> responses;
    
    13.2 Repositories :
    - Spring Data repository interfaces use type parameters to describe the entity and its ID type.
    - For example, a repository for an Employee entity with a Long ID can declare those types explicitly.

    13.3 Generic utility methods :
    - We can write reusable methods for :
        - Selecting an element from a collection.
        - Transforming collections.
        - Copying data between compatible collections.
        - Processing objects that implement a common interface.
    
    13.4 Bounded generic APIs :
    - A method that operates on comparable values can use : <T extends Comparable<? super T>>
    - This pattern supports types that can be compared against their own type or an appropriate supertype.
    - We do not need to memorize this signature immediately. Focus on understanding why the type constraint exists.

##  Concepts to understand :
    - Question A : Why does the method work for both combinations?
    - Our answer : It works because the generic type T is used in both the source as well as the destination list which means it can accept any type.
    - The important idea is that the compiler infers a suitable common type for T, while the wildcards allow the source and destination to have different concrete element types.
    - For example :

| Source          | Destination      | Inferred T  |
|------------------|------------------|------------|
| `List<Integer>`  | `List<Number>`  | `Number`    |
| `List<String>`   | `List<Object>`  | `Object`    |

    - The method does not require the source and destination to have identical element types.

    - Question B : Why is this more flexible than accepting List<T> for both parameters?
    - Our answer correctly mentions wildcards and PECS, but it does not explain the limitation of List<T>.
    - Consider this alternative :
                                    public static <T> void copy(
                                            List<T> source,
                                            List<T> destination) {

                                        destination.addAll(source);
                                    }

    - This signature requires both parameters to be compatible with the same exact List<T> element type.
    - Java generics are invariant. Therefore :
                                                List<Integer> integers = List.of(1, 2, 3);
                                                List<Number> numbers = new ArrayList<>();

                                                // Does not compile:
                                                copy(integers, numbers);

    - Even though Integer extends Number, List<Integer> is not a subtype of List<Number>.
    - The wildcard-based version solves this problem by allowing the source to produce values compatible with T and the destination to consume those values.
    - That is the central advantage of our implementation.

##  Concepts to Revise Before Moving On :
    - Prioritize these four areas :
        1. Wildcard read/write restrictions : Understand exactly what can be added to and retrieved from List<? extends T> and List<? super T>.
        2. Type inference : Explain how Java selects T in generic method calls.
        3. Invariance : Understand why inheritance between element types does not imply inheritance between parameterized collection types.
        4. Type erasure : Distinguish compile-time generic type checking from runtime class information.

------------------------------------------------------------------------------------------------------
# Topic 04 — Lambdas + Streams + Optionals
------------------------------------------------------------------------------------------------------
##  Phase 1 — Understand the Big Picture :
##  1. Why Do We Need These Three Features Together ?
    - Suppose we have an employee management system containing thousands of employees.
    - We need to :
                    - Find employees belonging to the Engineering department.
                    - Filter employees earning more than ₹15 lakh.
                    - Sort them by salary.
                    - Extract their names.
                    - Find the highest-paid employee.
                    - Handle the case where no matching employee exists.

    - Java provides three complementary features for these operations.

| Feature   | Main Responsibility                              | Example                                |
|-----------|--------------------------------------------------|----------------------------------------|
| Lambdas   | Express behavior concisely                       | `e -> e.getSalary() > 1500000`         |
| Streams   | Process sequences of data through operations     | `employees.stream().filter(...)`       |
| Optionals | Represent a value that may or may not be present | `Optional<Employee>`                   |      

    - The important relationship is : Lambdas define the operations, Streams organize and execute data-processing pipelines and Optionals help represent potentially missing results.
    - Let's understand this through a single example.

##  2. Our Common Example : Employee Management
    - Assume the following employee model :
                                                class Employee {
                                                    private final int id;
                                                    private final String name;
                                                    private final String department;
                                                    private final double salary;

                                                    public Employee(int id, String name, String department, double salary) {
                                                        this.id = id;
                                                        this.name = name;
                                                        this.department = department;
                                                        this.salary = salary;
                                                    }

                                                    public int getId() {
                                                        return id;
                                                    }

                                                    public String getName() {
                                                        return name;
                                                    }

                                                    public String getDepartment() {
                                                        return department;
                                                    }

                                                    public double getSalary() {
                                                        return salary;
                                                    }

                                                    @Override
                                                    public String toString() {
                                                        return name + " - " + department + " - " + salary;
                                                    }
                                                }
    
    - Now imagine we have a collection of employees :
                                                        List<Employee> employees = List.of(
                                                            new Employee(1, "Aman", "Engineering", 1800000),
                                                            new Employee(2, "Priya", "HR", 1200000),
                                                            new Employee(3, "Rahul", "Engineering", 2200000),
                                                            new Employee(4, "Neha", "Engineering", 1600000),
                                                            new Employee(5, "Vikram", "Finance", 1400000)
                                                        );

    - We will use this same collection throughout the lesson.

##  Phase 2 — Lambdas, Streams, and Optionals in Action :
##  3. Lambdas : Expressing Behavior
    - Consider this requirement : Find employees whose salary exceeds ₹15 lakh.
    - Traditionally, we could write :
                                        for (Employee employee : employees) {
                                            if (employee.getSalary() > 1500000) {
                                                System.out.println(employee);
                                            }
                                        }
    - This works perfectly well.
    - However, Java also allows us to express the condition as a function-like expression : employee -> employee.getSalary() > 1500000
    - This is a lambda expression.

    3.1 Understanding the syntax :
    - employee -> employee.getSalary() > 1500000

| Component                        | Meaning                                   |
|----------------------------------|-------------------------------------------|
| `employee`                       | Input parameter                           |
| `->`                             | Separates the parameter from the operation|
| `employee.getSalary() > 1500000` | Expression evaluated for that employee    |

    - Because this expression returns a boolean, it can represent a condition.
    - Another example : employee -> employee.getName()
    - This takes an employee and returns their name.
    - Notice the difference :
                                - The first lambda produces a boolean.
                                - The second lambda produces a String.

    - Lambdas can represent different kinds of behavior depending on the functional interface expected by the receiving method.
    
    3.2 What is a functional interface ?
    - A functional interface is an interface with exactly one abstract method.
    - Java provides several commonly used functional interfaces in java.util.function.
    
| Interface        | Abstract Method           | Purpose                |
|------------------|---------------------------|------------------------|
| `Predicate<T>`   | `boolean test(T value)`   | Tests a condition      |
| `Function<T, R>` | `R apply(T value)`        | Transforms a value     |
| `Consumer<T>`    | `void accept(T value)`    | Performs an operation  |
| `Supplier<T>`    | `T get()`                 | Supplies a value       |

    - For example : Predicate<Employee> highEarner = employee -> employee.getSalary() > 1500000;
    - Here, Predicate<Employee> represents a condition applied to an employee.
    - We can use it like this : System.out.println(highEarner.test(employees.get(0)));
    - The result is true because Aman's salary exceeds ₹15 lakh.
    - Key concept : A lambda does not exist independently of its expected target type. The functional interface determines how Java interprets its parameters and return value.

##  4. Streams : Processing Data Through a Pipeline
    - Now let's apply that lambda to our employee collection.
    - employees.stream().filter(employee -> employee.getSalary() > 1500000).forEach(System.out::println);
    - This is a Stream pipeline. Let's break it down.
    
    Step 1 : Create the Stream
    - employees.stream()
    - This creates a Stream over the employee collection.
    - A Stream is not another collection that stores a separate copy of the employees. It provides an abstraction for processing a sequence of elements.
    
    Step 2 : Filter the employees
    - .filter(employee -> employee.getSalary() > 1500000)
    - The filter() operation retains elements satisfying the predicate.
    - Our qualifying employees are :
                                        - Aman — ₹18 lakh
                                        - Rahul — ₹22 lakh
                                        - Neha — ₹16 lakh
    
    Step 3 : Process the results
    - .forEach(System.out::println);
    - forEach() performs an operation on each resulting element.
    - System.out::println is a method reference. It is a concise way to refer to an existing method where a compatible functional interface is expected.
    - It serves a similar purpose to : employee -> System.out.println(employee)

    4.1 Intermediate vs. terminal operations :
    - This distinction is essential for understanding Streams.

| Operation     | Category      | Purpose                                   |
|---------------|---------------|-------------------------------------------|
| `filter()`    | Intermediate  | Retains matching elements                 |
| `map()`       | Intermediate  | Transforms elements                       |
| `sorted()`    | Intermediate  | Sorts elements                            |
| `distinct()`  | Intermediate  | Removes duplicates                        |
| `limit()`     | Intermediate  | Limits the number of elements             |
| `forEach()`   | Terminal      | Performs an action on the elements        |
| `collect()`   | Terminal      | Gathers results                           |
| `toList()`    | Terminal      | Produces a list                           |
| `count()`     | Terminal      | Counts the elements                       |
| `findFirst()` | Terminal      | Returns first element as an `Optional`    |

    - Intermediate operations are generally lazy : they describe processing that happens when a terminal operation initiates the pipeline.
    - For example : employees.stream().filter(employee -> employee.getSalary() > 1500000);
    - This does not, by itself, execute the filtering and produce a result. The pipeline needs a terminal operation.
    - Adding : .count(); triggers processing and returns the number of qualifying employees.
    
    4.2 Transforming data with map() :
    - Suppose we want only the names of employees earning more than ₹15 lakh.
    - Example : List<String> names = employees.stream().filter(employee -> employee.getSalary() > 1500000).map(Employee::getName).toList();
    - Result : [Aman, Rahul, Neha]
    - What happened ?
                        1. stream() created a processing pipeline.
                        2. filter() retained employees earning more than ₹15 lakh.
                        3. map() transformed each employee into their name.
                        4. toList() collected the names into a list.
    
    - Notice that the type changes as the pipeline progresses :
                                                                     Stream<Employee>
                                                                            |
                                                                            | filter()
                                                                            v
                                                                     Stream<Employee>
                                                                            |
                                                                            | map(Employee::getName)
                                                                            v
                                                                      Stream<String>
                                                                            |
                                                                            | toList()
                                                                            v
                                                                       List<String>
    
    - This is one of the most important Stream concepts : the output type of one operation becomes the input type of the next operation.

##  5. Optionals : Handling Potentially Missing Results
    - Now suppose we want to find the first Engineering employee earning more than ₹25 lakh.
    - Example : Optional<Employee> employee = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).filter(e -> e.getSalary() > 2500000).findFirst();
    - No employee satisfies both conditions.
    - What should the method return ?
    - Returning null is one possibility, but it forces callers to remember to perform null checks.
    - Instead, findFirst() returns an Optional<Employee>.
    - An Optional<Employee> represents either :
                                                - A present Employee.
                                                - An empty result.
    5.1 Checking the result :
    - Example :
                    if (employee.isPresent()) {
                        System.out.println(employee.get());
                    } else {
                        System.out.println("No matching employee found");
                    }
    
    - This works, but Java offers a more concise approach : employee.ifPresentOrElse(System.out::println,() -> System.out.println("No matching employee found"));
    - The first lambda handles a present value; the second handles an empty result.
    - Here, all three features work together :
                                                - Stream : Searches through employees.
                                                - Lambdas : Express the filtering conditions and actions.
                                                - Optional : Represents the possibility that no employee matches.

    5.2 Other useful Optional operations :

| Operation            | Behavior                                          |
|----------------------|---------------------------------------------------|
| `isPresent()`        | Checks whether a value exists                     |
| `ifPresent(action)`  | Performs an action if a value exists              |
| `orElse(value)`      | Returns the value or a fallback                   |
| `orElseGet(supplier)`| Returns the value or lazily obtains a fallback    |
| `orElseThrow()`      | Returns the value or throws an exception          |
| `map(function)`      | Transforms the contained value if present         |
| `filter(predicate)`  | Retains the value if it satisfies a condition     |

    - For example : String name = employee.map(Employee::getName).orElse("Employee not found");
    - This extracts the employee's name if an employee exists. Otherwise, it returns the fallback string.
    - Important : Optional does not automatically eliminate every null-related problem. It is primarily useful for explicitly representing optional return values. Calling get() on an empty Optional throws an exception, so it should not be used without establishing that a value is present.

##  Phase 3 — A Complete Integrated Example :
    - Let's combine everything into a single pipeline.
    - Requirement : Find the name of the highest-paid Engineering employee earning more than ₹15 lakh. If no employee qualifies, return "No matching employee".
    - Implementation :
                        String result = employees.stream().filter(e -> e.getDepartment().equals("Engineering")).filter(e -> e.getSalary() > 1500000)
                                        .sorted((e1, e2) -> Double.compare( e2.getSalary(), e1.getSalary())).map(Employee::getName).findFirst()
                                        .orElse("No matching employee");
                        System.out.println(result);
    - Output : Rahul

    A. Trace the pipeline :
                                | Stage              | Result                          |
                                |--------------------|---------------------------------|
                                | Original collection| Five employees                  |
                                | First filter       | Three Engineering employees     |
                                | Second filter      | Aman, Rahul, Neha               |
                                | Sorting            | Rahul, Neha, Aman               |
                                | `map()`            | Rahul, Aman, Neha as strings    |
                                | `findFirst()`      | `Optional` containing `"Rahul"` |
                                | `orElse()`         | `"Rahul"`                       |

    - This example demonstrates the intended learning approach : the three features are not isolated. They form a natural workflow for processing data and handling missing results.
    - One further detail : sorted() is an intermediate operation that generally must process all elements reaching it before it can emit the sorted sequence. By contrast, findFirst() is a short-circuiting terminal operation, although sorting may require processing the entire filtered input first.

##  Phase 4 :
    1. Functional Interfaces and Lambda Expressions :
    - A functional interface has exactly one abstract method. It can be implemented using a lambda expression or a method reference.
    - Essential built-in functional interfaces :

| Interface         | Purpose                                      | Example                         |
|-------------------|----------------------------------------------|---------------------------------|
| `Predicate<T>`    | Tests a condition; returns `boolean`         | `e -> e.getSalary() > 1500000`  |
| `Function<T, R>`  | Converts a value of type `T` into type `R`   | `Employee4::getName`            |
| `Consumer<T>`     | Accepts a value; returns nothing             | `System.out::println`           |
| `Supplier<T>`     | Supplies a value without taking input        | `() -> new ArrayList<>()`       |
| `UnaryOperator<T>`| Transforms `T` into `T`                      | `n -> n * 2`                    |
| `BinaryOperator<T>`| Combines two values of type `T` into 1 `T`  | `(a, b) -> a + b`               |

    - We should recognize these interfaces, understand their method signatures, and use them when designing reusable methods or processing collections.
    - For example, a reusable filtering method could accept a Predicate<Employee4> instead of hardcoding a salary condition.
    - Predicate<Employee4> highEarners = e -> e.getSalary() > 1_500_000; ***
    - Variable capture : effectively final
    - A lambda can access a local variable only if it is final or effectively final—meaning it is not reassigned after initialization.
    - Example :
                double minimumSalary = 1_500_000;
                employees.stream().filter(e -> e.getSalary() > minimumSalary).toList();
    
    - This is valid. Reassigning minimumSalary later would make the code invalid.
    - Interview trap : A lambda does not automatically make shared mutable state thread-safe. Capturing a reference to a mutable object does not prevent that object's contents from changing.
    
    2. Method References :
    - Method references are concise alternatives to lambdas when an existing method already performs the required operation.

| Type                                      | Example               | Equivalent Lambda               |
|-------------------------------------------|-----------------------|---------------------------------|
| Static method                             | `Integer::parseInt`   | `s -> Integer.parseInt(s)`      |
| Instance method of a particular object    | `System.out::println` | `s -> System.out.println(s)`    |
| Instance method of arbitrary obj. of type | `Employee4::getName`  | `e -> e.getName()`              |
| Constructor reference                     | `ArrayList::new`      | `() -> new ArrayList<>()`       |

    - Use method references when they improve readability; do not force them when a lambda expresses the intent more clearly.

    3. Stream Pipeline: Execution and Performance :
    - A stream pipeline consists of a source, zero or more intermediate operations, and a terminal operation.
    - Example : List<String> names = employees.stream().filter(e -> e.getSalary() > 1_500_000).map(Employee4::getName).toList();
    - Intermediate operations : filter, map, flatMap, sorted, distinct.
    - Terminal operations: toList, collect, count, reduce, findFirst, max, forEach.
    - Lazy evaluation : Intermediate operations do not process the elements until a terminal operation triggers execution.
    - Short-circuiting : Operations such as findFirst, findAny, anyMatch, and limit can stop processing early when their conditions are satisfied.
    
    4. Important interview concept : 
    A. map() vs flatMap() :
    - map() transforms each element into one result. flatMap() transforms each element into a stream or similar container and flattens the resulting nested structure.
    - Example :
                List<List<String>> teams = List.of(List.of("Aman", "Priya"),List.of("Rahul", "Neha"));
                List<String> allNames = teams.stream().flatMap(List::stream).toList();
                // Result: [Aman, Priya, Rahul, Neha]

    - Without flatMap, mapping each team to its stream would produce a nested stream rather than one flat sequence.

    B. Stream reuse and side effects :
    - A stream should not be reused after a terminal operation. Create a new stream from the source when another pipeline is needed.
    - Avoid modifying external state inside stream operations. Prefer transformations that produce results rather than operations that mutate unrelated collections or variables.
    - Also remember that Stream.toList() returns an unmodifiable list in modern Java. Use collect(Collectors.toCollection(ArrayList::new)) when we specifically need a mutable ArrayList.

    5. reduce() vs collect() :
    - Both are terminal operations, but they serve different purposes.
    - reduce() — combine values into one result.
    - For example, calculate the total salary : double totalSalary = employees.stream().map(Employee4::getSalary).reduce(0.0, Double::sum);
    - For numeric calculations, primitive streams often provide a clearer alternative : double totalSalary = employees.stream().mapToDouble(Employee4::getSalary).sum();

    - collect() : accumulate elements into a result container
    - For example, collect employee names into a list : List<String> names = employees.stream().map(Employee4::getName).collect(Collectors.toList());
    - Distinction :
                    - Use reduce() to combine values into a single result.
                    - Use collect() to accumulate elements into a collection or another result structure.
                    - Prefer built-in operations such as sum(), max(), and count() when they directly express our intention.
    
    6. Collectors : Grouping, Partitioning and Maps 
    - These are particularly useful for backend data processing and interview problems.

    A. groupingBy() — group elements by a property :
    - Group employees by department : Map<String, List<Employee4>> employeesByDepartment = employees.stream().collect(Collectors.groupingBy(Employee4::getDepartment));
    - Result conceptually :
                            - Engineering → Aman, Rahul, Neha
                            - HR → Priya
                            - Finance → Vikram
    
    B. groupingBy() with aggregation :
    - Calculate the average salary per department : Map<String, Double> averageSalaryByDepartment = employees.stream().collect(Collectors.groupingBy(Employee4::getDepartment,Collectors.averagingDouble(Employee4::getSalary)))
    - This combines grouping with aggregation without manually maintaining separate collections.

    C. partitioningBy() — divide elements into two groups :
    - Separate employees earning more than ₹15 lakh from everyone else.
    - Example : Map<Boolean, List<Employee4>> partitioned = employees.stream().collect(Collectors.partitioningBy(e -> e.getSalary() > 1_500_000));
    - The result has two groups : true and false.
    - Difference : groupingBy() can create multiple groups, partitioningBy() divides elements according to a predicate into two groups.
    
    D. toMap() — build a map from stream elements :
    - Create a map of employee IDs to employee names : Map<Integer, String> namesById = employees.stream().collect(Collectors.toMap(Employee4::getId,Employee4::getName));
    - Interview trap : If two elements produce the same key, this version throws an IllegalStateException.
    - When duplicate keys are possible, provide a merge function.
    - Example : Map<String, String> result = employees.stream().collect(Collectors.toMap(Employee4::getDepartment, Employee4::getName,(existing, replacement) -> existing + ", " + replacement ));

    7. Optional : Correct Usage and Common Traps
    - Optional<T> represents a value that may or may not be present. It is especially useful for making potentially absent results explicit.
    
    A. map() vs flatMap() :
    - Suppose a lookup returns an Optional<Employee4>.
    - Example : Optional<String> name = employees.stream().filter(e -> e.getId() == 1).findFirst().map(Employee4::getName);
    - map() transforms the contained value if present; otherwise, the result remains empty.
    - Use flatMap() when the mapping function itself returns an Optional, avoiding nested structures such as Optional<Optional<String>>.
    
    B. orElse() vs orElseGet() :
    - String name = optionalName.orElse("Unknown");
    - String name = optionalName.orElseGet(() -> loadDefaultName());
    - For expensive fallback operations, orElseGet() can avoid unnecessary work.
    - The critical distinction :
                                    - orElse(value) evaluates its argument before the method call, even when the Optional contains a value.
                                    - orElseGet(supplier) invokes the supplier only when the Optional is empty.

    C. orElseThrow() :
    - Use it when absence should be treated as an error.
    - Example : Employee4 employee = employees.stream().filter(e -> e.getId() == 100).findFirst().orElseThrow(() -> new IllegalArgumentException("Employee not found"));
    
    D. Avoid unsafe usage
    - Avoid calling .get() without first establishing that a value exists. Prefer orElse, orElseGet, orElseThrow, or appropriate conditional handling.
    - Other important guidelines :
                                    - Do not use Optional as a replacement for every nullable variable.
                                    - Avoid using Optional for entity fields or method parameters by default.
                                    - Do not call isPresent() followed by get() when a direct Optional operation expresses the intent more clearly.
                                    - Remember that Optional is primarily intended to represent potentially absent return values.

    E. OptionalDouble :
    - Primitive stream operations return specialized Optional types :

| Operation                | Return Type     |
|--------------------------|-----------------|
| `Stream<T>.max(...)`     | `Optional<T>`   |
| `Stream<T>.findFirst()`  | `Optional<T>`   |
| `DoubleStream.average()` | `OptionalDouble`|
| `IntStream.max()`        | `OptionalInt`   |

    - For example : OptionalDouble average = employees.stream().mapToDouble(Employee4::getSalary).average();
    - Handle the possibility that no values exist rather than assuming an average is always available.

    8. Parallel Streams :
    - A parallel stream processes elements using multiple threads, typically through the common ForkJoinPool.
    - Example : long count = employees.parallelStream().filter(e -> e.getSalary() > 1_500_000).count();
    - Parallel streams are not automatically faster.
    - Consider them when :
                            - The workload is sufficiently large and computationally expensive.
                            - The operations can run independently.
                            - The source can be split efficiently.
                            - The overhead of parallel execution is justified.
    
    - Avoid or carefully evaluate them when :
                                                - The collection is small.
                                                - Operations perform blocking I/O.
                                                - Operations modify shared mutable state.
                                                - Execution order matters.
                                                - The application requires careful control over thread-pool usage.
    
    - Interview takeaway : Understand parallelism, ordering, thread safety, and overhead. Do not introduce parallel streams without measuring performance and checking correctness.

    9. Primitive Streams and Other Important Traps :
    - Primitive streams : Java provides IntStream, LongStream, and DoubleStream to work with primitive values.
    - Example : double average = employees.stream().mapToDouble(Employee4::getSalary).average().orElse(0.0);
    - This avoids boxing each salary into a Double during stream processing and gives you numeric operations such as sum(), average(), and max().
    - Common interview pitfalls :

| Pitfall                                      | Correct Understanding                                                   |
|----------------------------------------------|-------------------------------------------------------------------------|
| Assuming streams modify source collection    | Stream operations generally produce results without changing the source.|
| Reusing a consumed stream                    | Create a new stream for another pipeline.                               |
| Assuming intermediate oper. execute quickly  | They are generally lazy.                                                |
| Using `map()` when flattening nested data    | Use `flatMap()` when appropriate.                                       |
| Using `orElse()` for an expensive fallback   | Consider `orElseGet()`.                                                 |
| Ignoring duplicate keys in `toMap()`         | Supply a merge function if duplicates are possible.                     |
| Modifying shared state inside a stream       | Prefer stateless operations and avoid unsafe side effects.              |
| Assuming parallel streams are always faster  | Benchmark and evaluate concurrency implications.                        |
| Using `Optional.get()` without presence check| Handle absence explicitly.                                              |


##  Important Corrections
    A. Functional interfaces and lambdas :
    - Our example : e -> Employee::getSalary > 1500000
    - This is invalid Java syntax.
    - Correct examples : Predicate<Employee4> highSalary = e -> e.getSalary() > 1_500_000;
    - Function<Employee4, Double> getSalary = Employee4::getSalary;
    - Remember : A lambda provides an implementation of a functional interface's abstract method. A method reference is shorthand for invoking an existing method.

    B. map() vs flatMap() : 
    - map() transforms each element into one result. flatMap() transforms elements into streams or other supported containers and flattens the nested results.
    - Example : 
                    List<List<String>> teams = List.of(
                        List.of("Aman", "Priya"),
                        List.of("Rahul", "Neha")
                    );

                    List<String> names = teams.stream()
                        .flatMap(List::stream)
                        .toList();

    - For Optional, the distinction is particularly important :
    - Example : 
                    Optional<Optional<String>> nested =
                    Optional.of("Aman").map(Optional::of);

                    Optional<String> flattened =
                    Optional.of("Aman").flatMap(Optional::of);

    - map() can produce nested results when its mapping function returns a container.
    - flatMap() avoids that additional nesting.
    
    C. Parallel streams :
    - Our understanding is good, but one point needs correction: blocking I/O is generally not a reason to default to parallel streams.
    - Parallel streams typically use the common ForkJoinPool. Blocking I/O can occupy worker threads and interfere with other work using that pool. For I/O-heavy workloads, explicit concurrency mechanisms or suitable asynchronous APIs may be more appropriate.
    - Parallel streams are most worth evaluating for sufficiently large, CPU-intensive workloads whose operations can execute independently.
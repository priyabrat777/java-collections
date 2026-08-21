# Java 25 Collections Framework

An executable guide to the public data structures, interfaces, skeletal implementations, traversal contracts, algorithms, wrappers, and concurrent collections available in Java 25. The project uses Java 25 language/API checks, immutable result objects, interface-oriented examples, deterministic tests, compiler linting with warnings treated as errors, and CI.

The scope follows Oracle's [Collections Framework overview](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/doc-files/coll-overview.html) and [concurrent collections documentation](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/package-summary.html). It adds the sequenced interfaces introduced after the older overview was written, plus `BitSet`, `Arrays`, and legacy key-value types because they are important predefined Java data structures or collection bridges. It intentionally excludes unrelated `java.util` APIs such as dates, scanners, random generators, executors, and synchronizers.

## Requirements and commands

- JDK 25 exactly; Maven Enforcer accepts `[25, 26)`.
- Maven 3.9 or newer.

```shell
java -version
mvn clean verify
mvn exec:java
```

`mvn exec:java` runs all eight demonstrations. Begin at [`CollectionFrameworkApplication`](src/main/java/dev/education/collections/CollectionFrameworkApplication.java). The machine-readable 80-type coverage list is in [`CollectionTypeCatalog`](src/main/java/dev/education/collections/catalog/CollectionTypeCatalog.java), and its test fails if entries are missing, duplicated, or not public Java 25 types.

## Interface hierarchy

`Map` is part of the framework but is not a subtype of `Collection`. Types with two parents are marked with `+`.

```text
java.lang.Iterable<E>
└── java.util.Collection<E>
    ├── Set<E>
    │   └── SequencedSet<E>  + SequencedCollection<E>
    │       └── SortedSet<E>
    │           └── NavigableSet<E>
    ├── SequencedCollection<E>
    │   ├── List<E>
    │   ├── SequencedSet<E>  + Set<E>
    │   └── Deque<E>         + Queue<E>
    └── Queue<E>
        ├── Deque<E>         + SequencedCollection<E>
        └── BlockingQueue<E>
            ├── TransferQueue<E>
            └── BlockingDeque<E> + Deque<E>

java.util.Map<K,V>
├── SequencedMap<K,V>
│   └── SortedMap<K,V>
│       └── NavigableMap<K,V>
└── ConcurrentMap<K,V>
    └── ConcurrentNavigableMap<K,V> + NavigableMap<K,V>
```

The principal skeletal class hierarchy is:

```text
Object
├── AbstractCollection<E>
│   ├── AbstractList<E>
│   │   └── AbstractSequentialList<E>
│   ├── AbstractSet<E>
│   └── AbstractQueue<E>
├── AbstractMap<K,V>
└── Dictionary<K,V>
    └── Hashtable<K,V>
        └── Properties

Vector<E> extends AbstractList<E>; Stack<E> extends Vector<E>.
Concrete concurrent types do not all inherit from the skeletal classes, but they implement
the same public List, Set, Queue, Deque, or Map contracts.
```

## Interfaces and infrastructure

All unqualified types below are in `java.util` unless another package is shown.

| Type | Purpose |
|---|---|
| `java.lang.Iterable<E>` | Supplies an `Iterator` and enables enhanced `for` traversal. |
| `Collection<E>` | Root element-group contract: size, membership, traversal, and optional mutation. |
| `SequencedCollection<E>` | Encounter-ordered collection with first/last operations and a backed `reversed()` view. |
| `List<E>` | Indexed, ordered sequence that normally allows duplicates. |
| `Set<E>` | Collection that contains no duplicate elements under `equals`. |
| `SequencedSet<E>` | A `Set` with stable encounter order and operations at both ends. |
| `SortedSet<E>` | `Set` ordered by natural ordering or a `Comparator`; positional insertion is unsupported. |
| `NavigableSet<E>` | `SortedSet` with `lower`, `floor`, `ceiling`, `higher`, and descending/range views. |
| `Queue<E>` | Holds elements before processing; typically FIFO or priority ordered. |
| `Deque<E>` | Double-ended queue; supports FIFO queues and LIFO stacks. |
| `Map<K,V>` | Associates unique keys with values and exposes key, value, and entry collection views. |
| `Map.Entry<K,V>` | One key-value association, used by iteration and entry factory methods. |
| `SequencedMap<K,V>` | Encounter-ordered map with first/last entries and a backed reversed view. |
| `SortedMap<K,V>` | Map ordered by key using natural order or a comparator. |
| `NavigableMap<K,V>` | `SortedMap` with nearest-key lookup, descending maps, and inclusive range views. |
| `Iterator<E>` | Forward cursor with optional safe removal of its last-returned element. |
| `ListIterator<E>` | Bidirectional list cursor that can add, set, and report indexes. |
| `Spliterator<T>` | Traversal cursor that can split work and advertise ordering, sizing, or distinctness. |
| `PrimitiveIterator<T,T_CONS>` | Base for boxing-avoiding `OfInt`, `OfLong`, and `OfDouble` iterators. |
| `PrimitiveIterator.OfInt` | Boxing-avoiding iterator with `nextInt()` and `IntConsumer` traversal. |
| `PrimitiveIterator.OfLong` | Boxing-avoiding iterator with `nextLong()` and `LongConsumer` traversal. |
| `PrimitiveIterator.OfDouble` | Boxing-avoiding iterator with `nextDouble()` and `DoubleConsumer` traversal. |
| `Spliterator.OfPrimitive` | Recursive base contract for spliterators specialized for primitive values. |
| `Spliterator.OfInt` | Primitive `int` spliterator used by arrays and `IntStream`. |
| `Spliterator.OfLong` | Primitive `long` spliterator used by arrays and `LongStream`. |
| `Spliterator.OfDouble` | Primitive `double` spliterator used by arrays and `DoubleStream`. |
| `RandomAccess` | Marker for lists where indexed access is generally constant time. |
| `Comparator<T>` | External ordering strategy; composition methods support multi-field ordering. |
| `Enumeration<E>` | Legacy read-only cursor still exposed by `Vector`, `Hashtable`, and `Dictionary`. |

### Concurrent interfaces

| Type | Purpose |
|---|---|
| `java.util.concurrent.BlockingQueue<E>` | Adds waiting `put`/`take` and timed operations for producer-consumer designs. |
| `java.util.concurrent.BlockingDeque<E>` | Adds blocking operations at both ends and is both a `BlockingQueue` and `Deque`. |
| `java.util.concurrent.TransferQueue<E>` | Allows a producer to wait until a consumer receives an element. |
| `java.util.concurrent.ConcurrentMap<K,V>` | Thread-safe map with atomic `putIfAbsent`, conditional replace/remove, and compute operations. |
| `java.util.concurrent.ConcurrentNavigableMap<K,V>` | Combines concurrent atomic map operations with sorted navigation and concurrent range views. |
| `java.util.concurrent.Delayed` | Comparable delay contract implemented by elements stored in a `DelayQueue`. |

## Skeletal implementations

These classes are for authors of custom collections. Prefer composition around a standard implementation unless a genuinely new data structure or contract is needed. The example implements the minimum required methods for each type.

| Type | Purpose |
|---|---|
| `AbstractCollection<E>` | Implements most `Collection` behavior from `iterator()` and `size()`. |
| `AbstractList<E>` | Base for random-access lists; implement at least `get()` and `size()`, plus mutation hooks when needed. |
| `AbstractSequentialList<E>` | Base for linked/sequential lists driven by `listIterator()` and `size()`. |
| `AbstractSet<E>` | Adds set-compatible equality and hash-code behavior to `AbstractCollection`. |
| `AbstractQueue<E>` | Derives exception-throwing queue methods from `offer`, `poll`, and `peek`. |
| `AbstractMap<K,V>` | Implements most map behavior from an `entrySet()` view. |
| `AbstractMap.SimpleEntry<K,V>` | Standalone mutable `Map.Entry`; useful while assembling or adapting entry data. |
| `AbstractMap.SimpleImmutableEntry<K,V>` | Standalone immutable `Map.Entry`; its key and value references cannot be replaced. |

## Concrete implementations

### Lists

| Type | Ordering / structure | When to use |
|---|---|---|
| `ArrayList<E>` | Resizable array; ordered, duplicates allowed | Default `List`; fast index reads and append, compact iteration. |
| `LinkedList<E>` | Doubly linked nodes; implements `List` and `Deque` | Occasional list/deque interoperability; `ArrayList` or `ArrayDeque` is usually faster. |
| `Vector<E>` | Synchronized legacy resizable array | Compatibility only; prefer `ArrayList` or a concurrent collection. |
| `Stack<E>` | Legacy LIFO subclass of `Vector` | Compatibility only; prefer `ArrayDeque`. |
| `CopyOnWriteArrayList<E>` | New array snapshot on every mutation | Small/read-heavy shared lists whose iteration must not lock. |

### Sets

| Type | Ordering / structure | When to use |
|---|---|---|
| `HashSet<E>` | Hash table; no encounter-order promise | Default set for fast membership and uniqueness. |
| `LinkedHashSet<E>` | Hash table plus encounter-order links; sequenced | Stable insertion order and operations at both ends. |
| `TreeSet<E>` | Red-black tree; navigable sorted order | Ordered ranges and nearest-match searches in logarithmic time. |
| `EnumSet<E extends Enum<E>>` | Compact bit-vector representation | Best set for values of one enum type; no nulls. |
| `CopyOnWriteArraySet<E>` | Backed by `CopyOnWriteArrayList` | Small/read-heavy shared sets with snapshot iteration. |
| `ConcurrentSkipListSet<E>` | Concurrent skip list; navigable sorted order | Concurrent sorted ranges and nearest-match queries. |
| `ConcurrentHashMap.KeySetView<K,V>` | Set view backed by a concurrent hash map | Scalable concurrent set; obtain via `ConcurrentHashMap.newKeySet()`. |

### Queues and deques

| Type | Capacity / ordering | When to use |
|---|---|---|
| `ArrayDeque<E>` | Resizable array; FIFO or LIFO; no nulls | Default queue, deque, or stack in single-threaded/external-lock code. |
| `LinkedList<E>` | Unbounded linked FIFO/deque | When the same object truly needs both `List` and `Deque`. |
| `PriorityQueue<E>` | Unbounded heap; smallest/highest-priority head | Scheduling by priority; only removal order, not iteration, is sorted. |
| `ConcurrentLinkedQueue<E>` | Unbounded non-blocking linked FIFO | Scalable concurrent FIFO when consumers need not wait. |
| `ConcurrentLinkedDeque<E>` | Unbounded non-blocking linked deque | Scalable concurrent operations at either end without waiting. |
| `ArrayBlockingQueue<E>` | Bounded array FIFO, optional fairness | Backpressure with fixed memory and predictable capacity. |
| `LinkedBlockingQueue<E>` | Optionally bounded linked FIFO | Producer-consumer flow; specify a bound in production. |
| `LinkedBlockingDeque<E>` | Optionally bounded linked deque | Blocking work queues that need both ends. |
| `PriorityBlockingQueue<E>` | Unbounded concurrent priority heap | Multiple threads consuming prioritized work; “unbounded” means `put` never applies backpressure. |
| `DelayQueue<E extends Delayed>` | Unbounded; elements removable after delay | Expiry, timeout, and deferred-work queues. |
| `SynchronousQueue<E>` | Zero capacity; each insert pairs with a removal | Direct handoff between producer and consumer threads. |
| `LinkedTransferQueue<E>` | Unbounded linked transfer queue | Buffered enqueue plus optional synchronous consumer handoff. |

### Maps and legacy key-value structures

| Type | Ordering / key semantics | When to use |
|---|---|---|
| `HashMap<K,V>` | Hash table; `equals` keys; no order promise | Default general-purpose map. |
| `LinkedHashMap<K,V>` | Sequenced insertion or access order | Stable order, operations at both ends, or an LRU-style cache base. |
| `TreeMap<K,V>` | Red-black tree; navigable sorted keys | Key ranges and nearest-key searches in logarithmic time. |
| `EnumMap<K extends Enum<K>,V>` | Compact array-like storage in enum declaration order | Best map when all keys belong to one enum type. |
| `WeakHashMap<K,V>` | Weak keys removed when no longer strongly reachable | Metadata/cache associations that must not keep keys alive; not a general cache. |
| `IdentityHashMap<K,V>` | Keys compare with `==`, not `equals` | Object graph algorithms and topology-preserving transforms only. |
| `ConcurrentHashMap<K,V>` | Concurrent hash table; no null keys/values | Default highly concurrent map and atomic per-key updates. |
| `ConcurrentSkipListMap<K,V>` | Concurrent skip list; sorted/navigable keys | Concurrent ordered maps and range queries. |
| `Hashtable<K,V>` | Synchronized legacy hash table; no nulls | Compatibility only; use `HashMap` or `ConcurrentHashMap`. |
| `Properties` | `Hashtable<Object,Object>` with string property APIs and defaults | Configuration interoperability; use `getProperty`/`setProperty`, not raw inherited methods. |
| `Dictionary<K,V>` | Obsolete abstract predecessor of `Map` | Compatibility and API history only. |

### Collection-adjacent data and utility classes

| Type | Purpose |
|---|---|
| `BitSet` | Mutable, dynamically sized compact bit vector with logical operations and a stream of set indexes. It is not a `Collection`. |
| `Collections` | Polymorphic algorithms plus unmodifiable, synchronized, checked, singleton, empty, and other wrappers/factories. |
| `Arrays` | Array search/sort/fill/compare utilities and bridges such as `asList` and `stream`; arrays do not implement `Collection`. |

`List.of/copyOf`, `Set.of/copyOf`, `Map.of/ofEntries/copyOf`, `Map.entry`, and the empty/singleton factories return public-interface values backed by deliberately unspecified implementation classes. Treat them as immutable values; do not depend on their runtime class or iteration order unless the interface contract promises it.

## Choosing a structure

| Requirement | Preferred starting point |
|---|---|
| General indexed sequence | `ArrayList` |
| Unique values | `HashSet` |
| Key-value lookup | `HashMap` |
| Stable insertion order | `LinkedHashSet` / `LinkedHashMap` |
| Sorted ranges or nearest match | `TreeSet` / `TreeMap` |
| FIFO queue, deque, or stack | `ArrayDeque` |
| Priority-based removal | `PriorityQueue` |
| Enum keys or values | `EnumMap` / `EnumSet` |
| Immutable API result | `List.copyOf`, `Set.copyOf`, or `Map.copyOf` |
| Concurrent key-value state | `ConcurrentHashMap` |
| Concurrent sorted state | `ConcurrentSkipListMap` / `ConcurrentSkipListSet` |
| Bounded producer-consumer channel | `ArrayBlockingQueue` |
| Read-mostly shared list/set | `CopyOnWriteArrayList` / `CopyOnWriteArraySet` |

## Engineering guidance

- Declare the least-powerful useful interface (`List`, `Set`, `Map`, `Queue`) at API boundaries, and select the implementation at construction.
- Return immutable snapshots with `copyOf` when callers must not observe later mutation. `Collections.unmodifiableX` is only a read-only view; changes through the backing collection remain visible.
- Size hash collections when volume is known. Java 25 provides `HashMap.newHashMap(expectedMappings)` and `HashSet.newHashSet(expectedElements)` to avoid capacity arithmetic.
- Use records or immutable value objects as keys and implement stable, mutually consistent `equals` and `hashCode`. Never mutate fields participating in a key's equality while it is stored.
- Read each implementation's null policy. Immutable factories and concurrent collections reject nulls; several general-purpose collections permit them.
- Treat backed views (`subList`, range maps/sets, `reversed`, `keySet`, `values`, `entrySet`) as aliases with shared state and documented mutation rules.
- Do not depend on `HashMap`/`HashSet` encounter order or `PriorityQueue` iteration order. Choose an ordered type when order is part of the contract.
- Prefer concurrent collections to manual synchronized wrappers for shared hot paths. Compound operations on ordinary synchronized wrappers still require locking around the whole compound action.
- Bound queues when overload must create backpressure. Unbounded queues can convert load spikes into memory exhaustion.
- Prefer weakly consistent concurrent iterators or copy-on-write snapshots where appropriate; ordinary fail-fast iterators diagnose bugs but are not a thread-safety mechanism.
- Avoid `Vector`, `Stack`, `Hashtable`, and `Dictionary` in new designs. They remain here so maintainers can recognize and migrate legacy code.

## Project layout

```text
src/main/java/dev/education/collections/
├── CollectionFrameworkApplication.java   # Runs every example
├── CollectionDemo.java                    # Demo contract
├── DemoResult.java                        # Immutable output value
├── catalog/CollectionTypeCatalog.java     # Audited Java 25 API inventory
└── demo/                                  # Interface and implementation families

src/test/java/dev/education/collections/
├── CollectionBehaviorTest.java            # Important API semantics
├── CollectionFrameworkApplicationTest.java# Every demo completes
└── catalog/CollectionTypeCatalogTest.java # Coverage and public-type audit
```

Further reference: [Java 25 `java.util`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/package-summary.html), [Java 25 `java.util.concurrent`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/package-summary.html), and [Sequenced Collections](https://openjdk.org/jeps/431).

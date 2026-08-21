package dev.education.collections.catalog;

import java.util.List;

/**
 * Auditable inventory of the public Java 25 types covered by this project.
 * Package-private immutable implementations returned by factory methods are
 * represented by their public factory/utility type.
 */
public final class CollectionTypeCatalog {

    public enum Category {
        CORE_INTERFACE,
        INFRASTRUCTURE_INTERFACE,
        ABSTRACT_IMPLEMENTATION,
        GENERAL_IMPLEMENTATION,
        SPECIAL_IMPLEMENTATION,
        CONCURRENT_INTERFACE,
        CONCURRENT_IMPLEMENTATION,
        LEGACY_IMPLEMENTATION,
        UTILITY
    }

    public record Entry(String typeName, Category category, String purpose) {
    }

    private static final List<Entry> ENTRIES = List.of(
            entry("java.lang.Iterable", Category.INFRASTRUCTURE_INTERFACE, "Supports enhanced-for traversal."),
            entry("java.util.Collection", Category.CORE_INTERFACE, "Root interface for element groups."),
            entry("java.util.SequencedCollection", Category.CORE_INTERFACE, "Ordered collection with first, last, and reversed views."),
            entry("java.util.List", Category.CORE_INTERFACE, "Ordered, indexed collection allowing duplicates."),
            entry("java.util.Set", Category.CORE_INTERFACE, "Collection with no duplicate elements."),
            entry("java.util.SequencedSet", Category.CORE_INTERFACE, "Set with a defined encounter order."),
            entry("java.util.SortedSet", Category.CORE_INTERFACE, "Set ordered by natural order or a comparator."),
            entry("java.util.NavigableSet", Category.CORE_INTERFACE, "Sorted set with nearest-match navigation."),
            entry("java.util.Queue", Category.CORE_INTERFACE, "Collection designed for holding elements before processing."),
            entry("java.util.Deque", Category.CORE_INTERFACE, "Double-ended queue supporting FIFO and LIFO use."),
            entry("java.util.Map", Category.CORE_INTERFACE, "Unique-key to value associations."),
            entry("java.util.Map$Entry", Category.INFRASTRUCTURE_INTERFACE, "A single map key-value association."),
            entry("java.util.SequencedMap", Category.CORE_INTERFACE, "Encounter-ordered map with first, last, and reversed views."),
            entry("java.util.SortedMap", Category.CORE_INTERFACE, "Map ordered by keys."),
            entry("java.util.NavigableMap", Category.CORE_INTERFACE, "Sorted map with nearest-match navigation."),
            entry("java.util.Iterator", Category.INFRASTRUCTURE_INTERFACE, "One-way collection traversal."),
            entry("java.util.ListIterator", Category.INFRASTRUCTURE_INTERFACE, "Bidirectional list traversal and editing."),
            entry("java.util.Spliterator", Category.INFRASTRUCTURE_INTERFACE, "Partitionable traversal for sequential or parallel work."),
            entry("java.util.PrimitiveIterator", Category.INFRASTRUCTURE_INTERFACE, "Primitive-specialized iterator family."),
            entry("java.util.PrimitiveIterator$OfInt", Category.INFRASTRUCTURE_INTERFACE, "Boxing-avoiding iterator over int values."),
            entry("java.util.PrimitiveIterator$OfLong", Category.INFRASTRUCTURE_INTERFACE, "Boxing-avoiding iterator over long values."),
            entry("java.util.PrimitiveIterator$OfDouble", Category.INFRASTRUCTURE_INTERFACE, "Boxing-avoiding iterator over double values."),
            entry("java.util.Spliterator$OfPrimitive", Category.INFRASTRUCTURE_INTERFACE, "Base contract for primitive spliterators."),
            entry("java.util.Spliterator$OfInt", Category.INFRASTRUCTURE_INTERFACE, "Boxing-avoiding spliterator over int values."),
            entry("java.util.Spliterator$OfLong", Category.INFRASTRUCTURE_INTERFACE, "Boxing-avoiding spliterator over long values."),
            entry("java.util.Spliterator$OfDouble", Category.INFRASTRUCTURE_INTERFACE, "Boxing-avoiding spliterator over double values."),
            entry("java.util.RandomAccess", Category.INFRASTRUCTURE_INTERFACE, "Marks lists with fast indexed access."),
            entry("java.util.Comparator", Category.INFRASTRUCTURE_INTERFACE, "Defines an external ordering strategy."),
            entry("java.util.Enumeration", Category.INFRASTRUCTURE_INTERFACE, "Legacy cursor used by older collection APIs."),
            entry("java.util.AbstractCollection", Category.ABSTRACT_IMPLEMENTATION, "Skeletal Collection implementation."),
            entry("java.util.AbstractList", Category.ABSTRACT_IMPLEMENTATION, "Skeletal random-access List implementation."),
            entry("java.util.AbstractSequentialList", Category.ABSTRACT_IMPLEMENTATION, "Skeletal sequential-access List implementation."),
            entry("java.util.AbstractSet", Category.ABSTRACT_IMPLEMENTATION, "Skeletal Set implementation."),
            entry("java.util.AbstractQueue", Category.ABSTRACT_IMPLEMENTATION, "Skeletal Queue implementation."),
            entry("java.util.AbstractMap", Category.ABSTRACT_IMPLEMENTATION, "Skeletal Map implementation."),
            entry("java.util.AbstractMap$SimpleEntry", Category.SPECIAL_IMPLEMENTATION, "Mutable standalone Map.Entry implementation."),
            entry("java.util.AbstractMap$SimpleImmutableEntry", Category.SPECIAL_IMPLEMENTATION, "Immutable standalone Map.Entry implementation."),
            entry("java.util.ArrayList", Category.GENERAL_IMPLEMENTATION, "Resizable-array List."),
            entry("java.util.LinkedList", Category.GENERAL_IMPLEMENTATION, "Doubly-linked List and Deque."),
            entry("java.util.ArrayDeque", Category.GENERAL_IMPLEMENTATION, "Resizable-array Deque and stack replacement."),
            entry("java.util.PriorityQueue", Category.SPECIAL_IMPLEMENTATION, "Heap-based priority Queue."),
            entry("java.util.HashSet", Category.GENERAL_IMPLEMENTATION, "Hash-table Set."),
            entry("java.util.LinkedHashSet", Category.GENERAL_IMPLEMENTATION, "Insertion-ordered hash Set."),
            entry("java.util.TreeSet", Category.GENERAL_IMPLEMENTATION, "Tree-based NavigableSet."),
            entry("java.util.EnumSet", Category.SPECIAL_IMPLEMENTATION, "Compact high-performance Set for enum constants."),
            entry("java.util.HashMap", Category.GENERAL_IMPLEMENTATION, "Hash-table Map."),
            entry("java.util.LinkedHashMap", Category.GENERAL_IMPLEMENTATION, "Encounter- or access-ordered hash Map."),
            entry("java.util.TreeMap", Category.GENERAL_IMPLEMENTATION, "Red-black-tree NavigableMap."),
            entry("java.util.EnumMap", Category.SPECIAL_IMPLEMENTATION, "Compact high-performance Map with enum keys."),
            entry("java.util.WeakHashMap", Category.SPECIAL_IMPLEMENTATION, "Map whose weak keys may be garbage-collected."),
            entry("java.util.IdentityHashMap", Category.SPECIAL_IMPLEMENTATION, "Reference-identity rather than equals-based Map."),
            entry("java.util.concurrent.BlockingQueue", Category.CONCURRENT_INTERFACE, "Queue with waiting put and take operations."),
            entry("java.util.concurrent.BlockingDeque", Category.CONCURRENT_INTERFACE, "Deque with waiting operations at both ends."),
            entry("java.util.concurrent.TransferQueue", Category.CONCURRENT_INTERFACE, "BlockingQueue that can hand elements directly to consumers."),
            entry("java.util.concurrent.ConcurrentMap", Category.CONCURRENT_INTERFACE, "Thread-safe Map with atomic compound operations."),
            entry("java.util.concurrent.ConcurrentNavigableMap", Category.CONCURRENT_INTERFACE, "ConcurrentMap with sorted navigation."),
            entry("java.util.concurrent.Delayed", Category.INFRASTRUCTURE_INTERFACE, "Time-delay contract required by DelayQueue elements."),
            entry("java.util.concurrent.ConcurrentLinkedQueue", Category.CONCURRENT_IMPLEMENTATION, "Non-blocking linked FIFO queue."),
            entry("java.util.concurrent.ConcurrentLinkedDeque", Category.CONCURRENT_IMPLEMENTATION, "Non-blocking linked Deque."),
            entry("java.util.concurrent.ArrayBlockingQueue", Category.CONCURRENT_IMPLEMENTATION, "Bounded array-backed BlockingQueue."),
            entry("java.util.concurrent.LinkedBlockingQueue", Category.CONCURRENT_IMPLEMENTATION, "Optionally bounded linked BlockingQueue."),
            entry("java.util.concurrent.LinkedBlockingDeque", Category.CONCURRENT_IMPLEMENTATION, "Optionally bounded linked BlockingDeque."),
            entry("java.util.concurrent.PriorityBlockingQueue", Category.CONCURRENT_IMPLEMENTATION, "Unbounded priority BlockingQueue."),
            entry("java.util.concurrent.DelayQueue", Category.CONCURRENT_IMPLEMENTATION, "BlockingQueue of elements available after a delay."),
            entry("java.util.concurrent.SynchronousQueue", Category.CONCURRENT_IMPLEMENTATION, "Zero-capacity producer-consumer rendezvous."),
            entry("java.util.concurrent.LinkedTransferQueue", Category.CONCURRENT_IMPLEMENTATION, "Unbounded linked TransferQueue."),
            entry("java.util.concurrent.CopyOnWriteArrayList", Category.CONCURRENT_IMPLEMENTATION, "Snapshot-traversal List optimized for read-heavy use."),
            entry("java.util.concurrent.CopyOnWriteArraySet", Category.CONCURRENT_IMPLEMENTATION, "Snapshot-traversal Set optimized for small read-heavy sets."),
            entry("java.util.concurrent.ConcurrentHashMap", Category.CONCURRENT_IMPLEMENTATION, "Highly concurrent hash Map."),
            entry("java.util.concurrent.ConcurrentHashMap$KeySetView", Category.CONCURRENT_IMPLEMENTATION, "ConcurrentHashMap-backed Set view."),
            entry("java.util.concurrent.ConcurrentSkipListMap", Category.CONCURRENT_IMPLEMENTATION, "Scalable concurrent sorted Map."),
            entry("java.util.concurrent.ConcurrentSkipListSet", Category.CONCURRENT_IMPLEMENTATION, "Scalable concurrent sorted Set."),
            entry("java.util.Vector", Category.LEGACY_IMPLEMENTATION, "Synchronized legacy resizable-array List."),
            entry("java.util.Stack", Category.LEGACY_IMPLEMENTATION, "Legacy LIFO Vector; ArrayDeque is preferred."),
            entry("java.util.Hashtable", Category.LEGACY_IMPLEMENTATION, "Synchronized legacy Map."),
            entry("java.util.Properties", Category.LEGACY_IMPLEMENTATION, "String-oriented configuration Hashtable."),
            entry("java.util.Dictionary", Category.LEGACY_IMPLEMENTATION, "Obsolete abstract key-value predecessor of Map."),
            entry("java.util.Collections", Category.UTILITY, "Algorithms, wrappers, and convenience factories."),
            entry("java.util.Arrays", Category.UTILITY, "Array algorithms and collection/stream bridges."),
            entry("java.util.BitSet", Category.SPECIAL_IMPLEMENTATION, "Compact mutable vector of bits; collection-adjacent."));

    private CollectionTypeCatalog() {
    }

    public static List<Entry> entries() {
        return ENTRIES;
    }

    private static Entry entry(String typeName, Category category, String purpose) {
        return new Entry(typeName, category, purpose);
    }
}

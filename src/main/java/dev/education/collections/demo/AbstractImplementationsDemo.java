package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSequentialList;
import java.util.AbstractSet;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Shows the minimum contracts required by each skeletal implementation class. */
public final class AbstractImplementationsDemo implements CollectionDemo {

    @Override
    public String name() {
        return "Skeletal abstract implementations";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        var collection = new MinimalCollection<String>();
        collection.add("value");
        observations.put("AbstractCollection", collection.toString());

        var list = new MinimalList<String>();
        list.add("indexed");
        observations.put("AbstractList", list.toString());

        var sequentialList = new MinimalSequentialList<String>();
        sequentialList.add("linked");
        observations.put("AbstractSequentialList", sequentialList.toString());

        var set = new MinimalSet<String>();
        set.add("unique");
        set.add("unique");
        observations.put("AbstractSet", set.toString());

        var queue = new BoundedQueue<String>(2);
        queue.offer("first");
        queue.offer("second");
        observations.put("AbstractQueue", queue.toString());

        var map = new MinimalMap<String, Integer>();
        map.put("answer", 42);
        observations.put("AbstractMap", map.toString());
        return new DemoResult(name(), observations);
    }

    private static final class MinimalCollection<E> extends AbstractCollection<E> {
        private final java.util.Collection<E> delegate = new ArrayList<>();

        @Override
        public Iterator<E> iterator() {
            return delegate.iterator();
        }

        @Override
        public int size() {
            return delegate.size();
        }

        @Override
        public boolean add(E element) {
            return delegate.add(element);
        }
    }

    private static final class MinimalList<E> extends AbstractList<E> {
        private final java.util.List<E> delegate = new ArrayList<>();

        @Override
        public E get(int index) {
            return delegate.get(index);
        }

        @Override
        public int size() {
            return delegate.size();
        }

        @Override
        public void add(int index, E element) {
            delegate.add(index, element);
            modCount++;
        }
    }

    private static final class MinimalSequentialList<E> extends AbstractSequentialList<E> {
        private final java.util.List<E> delegate = new LinkedList<>();

        @Override
        public ListIterator<E> listIterator(int index) {
            return delegate.listIterator(index);
        }

        @Override
        public int size() {
            return delegate.size();
        }
    }

    private static final class MinimalSet<E> extends AbstractSet<E> {
        private final Set<E> delegate = new LinkedHashSet<>();

        @Override
        public Iterator<E> iterator() {
            return delegate.iterator();
        }

        @Override
        public int size() {
            return delegate.size();
        }

        @Override
        public boolean add(E element) {
            return delegate.add(element);
        }
    }

    private static final class BoundedQueue<E> extends AbstractQueue<E> {
        private final int capacity;
        private final ArrayDeque<E> delegate;

        private BoundedQueue(int capacity) {
            if (capacity < 1) {
                throw new IllegalArgumentException("capacity must be positive");
            }
            this.capacity = capacity;
            this.delegate = new ArrayDeque<>(capacity);
        }

        @Override
        public boolean offer(E element) {
            Objects.requireNonNull(element, "element must not be null");
            return delegate.size() < capacity && delegate.offer(element);
        }

        @Override
        public E poll() {
            return delegate.poll();
        }

        @Override
        public E peek() {
            return delegate.peek();
        }

        @Override
        public Iterator<E> iterator() {
            return delegate.iterator();
        }

        @Override
        public int size() {
            return delegate.size();
        }
    }

    private static final class MinimalMap<K, V> extends AbstractMap<K, V> {
        private final Map<K, V> delegate = new LinkedHashMap<>();

        @Override
        public Set<Entry<K, V>> entrySet() {
            return delegate.entrySet();
        }

        @Override
        public V put(K key, V value) {
            return delegate.put(key, value);
        }
    }
}

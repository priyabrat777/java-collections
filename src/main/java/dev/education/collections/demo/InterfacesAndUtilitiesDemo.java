package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.PrimitiveIterator;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/** Demonstrates the interface contracts, factory collections, and utility algorithms. */
public final class InterfacesAndUtilitiesDemo implements CollectionDemo {

    @Override
    public String name() {
        return "Interfaces, traversal, factories, and utilities";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        List<String> source = List.of("alpha", "beta", "gamma");
        Iterable<String> iterable = source;
        List<String> list = new ArrayList<>();
        Collection<String> collection = list;
        iterable.forEach(collection::add);

        SequencedCollection<String> sequence = list;
        sequence.addFirst("first");
        sequence.addLast("last");
        observations.put("Collection / List", list.toString());
        observations.put("SequencedCollection", sequence.reversed().toString());
        observations.put("RandomAccess marker", Boolean.toString(list instanceof RandomAccess));

        SetViews sets = setViews();
        observations.put("Set interfaces", sets.description());

        Deque<String> deque = new ArrayDeque<>(List.of("first", "second"));
        Queue<String> queue = deque;
        deque.addFirst("urgent");
        observations.put("Queue / Deque", deque.removeFirst() + " then " + queue.remove());

        MapViews maps = mapViews();
        observations.put("Map interfaces", maps.description());

        Iterator<String> iterator = list.iterator();
        ListIterator<String> listIterator = list.listIterator(list.size());
        Spliterator<String> spliterator = list.spliterator();
        PrimitiveIterator.OfInt primitiveIterator = IntStream.rangeClosed(1, 3).iterator();
        PrimitiveIterator.OfLong longIterator = LongStream.of(4L).iterator();
        PrimitiveIterator.OfDouble doubleIterator = DoubleStream.of(5.5).iterator();
        Spliterator.OfInt intSpliterator = Arrays.spliterator(new int[] {6, 7});
        Spliterator.OfPrimitive<Integer, java.util.function.IntConsumer, Spliterator.OfInt> primitiveSpliterator =
                intSpliterator;
        Spliterator.OfLong longSpliterator = Arrays.spliterator(new long[] {8L});
        Spliterator.OfDouble doubleSpliterator = Arrays.spliterator(new double[] {9.5});
        observations.put("Traversal interfaces", "%s / %s / sized=%s / primitives=%d,%d,%.1f / splits=%d,%d,%d".formatted(
                iterator.next(), listIterator.previous(),
                spliterator.hasCharacteristics(Spliterator.SIZED), primitiveIterator.nextInt(),
                longIterator.nextLong(), doubleIterator.nextDouble(), primitiveSpliterator.estimateSize(),
                longSpliterator.estimateSize(), doubleSpliterator.estimateSize()));

        Comparator<String> byLengthThenText = Comparator.comparingInt(String::length)
                .thenComparing(Comparator.naturalOrder());
        var sortable = new ArrayList<>(List.of("pear", "fig", "apple"));
        sortable.sort(byLengthThenText);
        Collections.rotate(sortable, 1);
        observations.put("Comparator / Collections", sortable.toString());

        List<String> fixedSize = Arrays.asList("A", "B");
        List<String> immutable = List.copyOf(fixedSize);
        Collection<String> readOnlyView = Collections.unmodifiableCollection(collection);
        observations.put("Factories and wrappers", "fixed=%s, immutable=%s, view-size=%d".formatted(
                fixedSize, immutable, readOnlyView.size()));

        BitSet flags = BitSet.valueOf(new long[] {0b10101});
        observations.put("BitSet", "set bits=" + flags.stream().boxed().toList());
        return new DemoResult(name(), observations);
    }

    private static SetViews setViews() {
        SequencedSet<Integer> sequenced = new LinkedHashSet<>(List.of(3, 1, 2));
        java.util.Set<Integer> set = sequenced;
        NavigableSet<Integer> navigable = new TreeSet<>(set);
        SortedSet<Integer> sorted = navigable;
        return new SetViews(sequenced.getFirst(), navigable.ceiling(sorted.first() + 1), sequenced.reversed());
    }

    private static MapViews mapViews() {
        SequencedMap<Integer, String> sequenced = new LinkedHashMap<>();
        sequenced.put(2, "two");
        sequenced.putFirst(1, "one");
        Map<Integer, String> map = sequenced;
        Map.Entry<Integer, String> first = sequenced.firstEntry();
        NavigableMap<Integer, String> navigable = new TreeMap<>(map);
        SortedMap<Integer, String> sorted = navigable;
        return new MapViews(first, navigable.higherKey(sorted.firstKey()), sequenced.reversed());
    }

    private record SetViews(int first, int ceiling, SequencedSet<Integer> reversed) {
        String description() {
            return "first=%d, ceiling=%d, reversed=%s".formatted(first, ceiling, reversed);
        }
    }

    private record MapViews(Map.Entry<Integer, String> first, int higherKey,
                            SequencedMap<Integer, String> reversed) {
        String description() {
            return "first=%s, higherKey=%d, reversed=%s".formatted(first, higherKey, reversed);
        }
    }
}

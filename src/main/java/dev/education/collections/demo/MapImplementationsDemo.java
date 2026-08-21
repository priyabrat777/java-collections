package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.AbstractMap;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.WeakHashMap;

/** Demonstrates general-purpose and specialized Map implementations. */
public final class MapImplementationsDemo implements CollectionDemo {

    private enum Environment {
        DEVELOPMENT, TEST, PRODUCTION
    }

    @Override
    public String name() {
        return "Map implementations";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        var hashMap = HashMap.<String, Integer>newHashMap(8);
        List.of("apple", "pear", "apple").forEach(word -> hashMap.merge(word, 1, Integer::sum));
        observations.put("HashMap", hashMap.toString());

        var insertionOrdered = new LinkedHashMap<Integer, String>();
        insertionOrdered.put(2, "second");
        insertionOrdered.putFirst(1, "first");
        observations.put("LinkedHashMap", insertionOrdered.toString());

        var treeMap = new TreeMap<>(java.util.Map.of(20, "twenty", 10, "ten", 30, "thirty"));
        observations.put("TreeMap", "floorEntry(25)=" + treeMap.floorEntry(25));

        var enumMap = new EnumMap<Environment, String>(Environment.class);
        enumMap.put(Environment.PRODUCTION, "locked-down");
        observations.put("EnumMap", enumMap.toString());

        var weakMap = new WeakHashMap<Object, String>();
        Object weakKey = new Object();
        weakMap.put(weakKey, "cache value");
        observations.put("WeakHashMap", "contains live weak key=" + weakMap.containsKey(weakKey));

        String first = new String("same");
        String second = new String("same");
        var identityMap = new IdentityHashMap<String, Integer>();
        identityMap.put(first, 1);
        identityMap.put(second, 2);
        observations.put("IdentityHashMap", "equal-but-distinct keys=" + identityMap.size());

        var mutableEntry = new AbstractMap.SimpleEntry<>("mutable", 1);
        mutableEntry.setValue(2);
        var immutableEntry = new AbstractMap.SimpleImmutableEntry<>("immutable", 3);
        observations.put("Standalone Map.Entry", mutableEntry + " / " + immutableEntry);
        return new DemoResult(name(), observations);
    }
}

package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;

/** Demonstrates Set implementations and their ordering semantics. */
public final class SetImplementationsDemo implements CollectionDemo {

    private enum Permission {
        READ, WRITE, DELETE
    }

    @Override
    public String name() {
        return "Set implementations";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        var hashSet = HashSet.<String>newHashSet(8);
        hashSet.addAll(List.of("red", "green", "red"));
        observations.put("HashSet", "unique-size=" + hashSet.size());

        var linkedHashSet = new LinkedHashSet<>(List.of("second", "third"));
        linkedHashSet.addFirst("first");
        observations.put("LinkedHashSet", linkedHashSet.toString());

        var treeSet = new TreeSet<>(List.of(7, 2, 9, 4));
        observations.put("TreeSet", "lower(7)=" + treeSet.lower(7) + ", values=" + treeSet);

        EnumSet<Permission> permissions = EnumSet.of(Permission.READ, Permission.WRITE);
        observations.put("EnumSet", permissions.toString());
        return new DemoResult(name(), observations);
    }
}

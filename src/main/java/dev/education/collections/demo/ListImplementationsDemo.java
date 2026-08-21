package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

/** Demonstrates general-purpose and legacy List implementations. */
public final class ListImplementationsDemo implements CollectionDemo {

    @Override
    public String name() {
        return "List implementations";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        var arrayList = new ArrayList<>(List.of("A", "B", "C"));
        arrayList.ensureCapacity(32);
        arrayList.add(1, "inserted");
        observations.put("ArrayList", arrayList + " (fast indexed access)");

        var linkedList = new LinkedList<>(List.of("middle"));
        linkedList.addFirst("head");
        linkedList.addLast("tail");
        observations.put("LinkedList", linkedList + " (List + Deque)");

        var vector = new Vector<>(List.of("legacy", "synchronized"));
        vector.add("list");
        observations.put("Vector", vector.toString());

        var stack = new Stack<String>();
        stack.push("bottom");
        stack.push("top");
        observations.put("Stack", "pop=" + stack.pop() + " (prefer ArrayDeque)");
        return new DemoResult(name(), observations);
    }
}

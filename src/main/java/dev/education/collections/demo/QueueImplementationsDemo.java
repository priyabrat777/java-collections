package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

/** Demonstrates non-concurrent Queue and Deque implementations. */
public final class QueueImplementationsDemo implements CollectionDemo {

    @Override
    public String name() {
        return "Queue and Deque implementations";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        var deque = new ArrayDeque<>(List.of("one", "two"));
        deque.push("zero");
        observations.put("ArrayDeque", "stack-pop=" + deque.pop() + ", queue-remove=" + deque.remove());

        var priorityQueue = new PriorityQueue<>(List.of(40, 10, 30));
        observations.put("PriorityQueue", "head=" + priorityQueue.remove() + " (iteration is not sorted)");

        var linkedList = new LinkedList<>(List.of("first", "second"));
        observations.put("LinkedList as Deque", "last=" + linkedList.removeLast());
        return new DemoResult(name(), observations);
    }
}

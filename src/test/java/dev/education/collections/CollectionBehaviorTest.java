package dev.education.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.PriorityQueue;
import org.junit.jupiter.api.Test;

class CollectionBehaviorTest {

    @Test
    void sequencedViewsAreBackedByTheOriginalCollection() {
        var values = new ArrayList<>(List.of("first", "second"));
        var reversed = values.reversed();

        reversed.addFirst("last");

        assertEquals(List.of("first", "second", "last"), values);
        assertEquals("last", reversed.getFirst());
    }

    @Test
    void sequencedMapSupportsBothEnds() {
        var map = new LinkedHashMap<Integer, String>();
        map.put(2, "two");
        map.putFirst(1, "one");
        map.putLast(3, "three");

        assertEquals(1, map.firstEntry().getKey());
        assertEquals(3, map.lastEntry().getKey());
    }

    @Test
    void priorityQueueOrdersRemovalButNotIteration() {
        var queue = new PriorityQueue<>(List.of(30, 10, 20));

        assertEquals(List.of(10, 20, 30), List.of(queue.remove(), queue.remove(), queue.remove()));
    }

    @Test
    void immutableFactoriesAndArrayDequeRejectUnsupportedValues() {
        var immutable = List.of("safe");
        var deque = new ArrayDeque<String>();

        assertThrows(UnsupportedOperationException.class, () -> immutable.add("no"));
        assertThrows(NullPointerException.class, () -> deque.add(null));
        assertTrue(deque.offer("valid"));
        assertFalse(deque.isEmpty());
    }
}

package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TransferQueue;

/** Demonstrates every concurrent collection implementation in Java 25. */
public final class ConcurrentCollectionsDemo implements CollectionDemo {

    @Override
    public String name() {
        return "Concurrent collection implementations";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();
        demonstrateNonBlockingQueues(observations);
        demonstrateBlockingQueues(observations);
        demonstrateCopyOnWriteCollections(observations);
        demonstrateConcurrentMapsAndSets(observations);
        return new DemoResult(name(), observations);
    }

    private static void demonstrateNonBlockingQueues(LinkedHashMap<String, String> observations) {
        var queue = new ConcurrentLinkedQueue<>(List.of("one", "two"));
        observations.put("ConcurrentLinkedQueue", "poll=" + queue.poll());

        var deque = new ConcurrentLinkedDeque<>(List.of("middle"));
        deque.addFirst("first");
        deque.addLast("last");
        observations.put("ConcurrentLinkedDeque", deque.toString());
    }

    private static void demonstrateBlockingQueues(LinkedHashMap<String, String> observations) {
        BlockingQueue<String> arrayQueue = new ArrayBlockingQueue<>(2, true, List.of("A"));
        arrayQueue.offer("B");
        observations.put("ArrayBlockingQueue", "remaining-capacity=" + arrayQueue.remainingCapacity());

        BlockingQueue<String> linkedQueue = new LinkedBlockingQueue<>(List.of("A", "B"));
        observations.put("LinkedBlockingQueue", "poll=" + linkedQueue.poll());

        BlockingDeque<String> linkedDeque = new LinkedBlockingDeque<>(2);
        linkedDeque.offerFirst("front");
        linkedDeque.offerLast("back");
        observations.put("LinkedBlockingDeque", linkedDeque.toString());

        BlockingQueue<Integer> priorityQueue = new PriorityBlockingQueue<>(4, Integer::compareTo);
        priorityQueue.addAll(List.of(30, 10, 20));
        observations.put("PriorityBlockingQueue", "take-order-head=" + priorityQueue.poll());

        var delayQueue = new DelayQueue<ImmediateItem>();
        delayQueue.offer(new ImmediateItem("ready"));
        observations.put("DelayQueue", "poll=" + delayQueue.poll().value());

        var rendezvous = new SynchronousQueue<String>(true);
        observations.put("SynchronousQueue", "offer-without-consumer=" + rendezvous.offer("handoff"));

        TransferQueue<String> transferQueue = new LinkedTransferQueue<>();
        boolean transferred = transferQueue.tryTransfer("requires-consumer");
        transferQueue.offer("buffered");
        observations.put("LinkedTransferQueue", "direct=" + transferred + ", poll=" + transferQueue.poll());
    }

    private static void demonstrateCopyOnWriteCollections(LinkedHashMap<String, String> observations) {
        var list = new CopyOnWriteArrayList<>(List.of("stable", "snapshot"));
        var snapshotIterator = list.iterator();
        list.add("later");
        observations.put("CopyOnWriteArrayList", "snapshot-first=" + snapshotIterator.next()
                + ", current-size=" + list.size());

        var set = new CopyOnWriteArraySet<>(List.of("reader", "reader", "writer"));
        observations.put("CopyOnWriteArraySet", set.toString());
    }

    private static void demonstrateConcurrentMapsAndSets(LinkedHashMap<String, String> observations) {
        ConcurrentMap<String, Integer> map = new ConcurrentHashMap<>();
        map.compute("requests", (key, count) -> count == null ? 1 : count + 1);
        ConcurrentHashMap.KeySetView<String, Boolean> keySet = ConcurrentHashMap.newKeySet();
        keySet.add("active");
        observations.put("ConcurrentHashMap", map + ", key-set-view=" + keySet);

        ConcurrentNavigableMap<Integer, String> sortedMap = new ConcurrentSkipListMap<>();
        sortedMap.putAll(java.util.Map.of(2, "two", 1, "one"));
        observations.put("ConcurrentSkipListMap", sortedMap.toString());

        var sortedSet = new ConcurrentSkipListSet<>(List.of(3, 1, 2));
        observations.put("ConcurrentSkipListSet", sortedSet.toString());
    }

    private record ImmediateItem(String value) implements Delayed {

        @Override
        public long getDelay(TimeUnit unit) {
            return 0;
        }

        @Override
        public int compareTo(Delayed other) {
            return Long.compare(getDelay(TimeUnit.NANOSECONDS), other.getDelay(TimeUnit.NANOSECONDS));
        }
    }
}

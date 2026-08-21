package dev.education.collections;

import dev.education.collections.demo.AbstractImplementationsDemo;
import dev.education.collections.demo.ConcurrentCollectionsDemo;
import dev.education.collections.demo.InterfacesAndUtilitiesDemo;
import dev.education.collections.demo.LegacyCollectionsDemo;
import dev.education.collections.demo.ListImplementationsDemo;
import dev.education.collections.demo.MapImplementationsDemo;
import dev.education.collections.demo.QueueImplementationsDemo;
import dev.education.collections.demo.SetImplementationsDemo;
import java.util.List;

/** Command-line entry point for all examples. */
public final class CollectionFrameworkApplication {

    private CollectionFrameworkApplication() {
    }

    public static void main(String[] args) {
        demos().stream()
                .map(CollectionDemo::run)
                .forEach(CollectionFrameworkApplication::print);
    }

    public static List<CollectionDemo> demos() {
        return List.of(
                new InterfacesAndUtilitiesDemo(),
                new ListImplementationsDemo(),
                new SetImplementationsDemo(),
                new QueueImplementationsDemo(),
                new MapImplementationsDemo(),
                new ConcurrentCollectionsDemo(),
                new AbstractImplementationsDemo(),
                new LegacyCollectionsDemo());
    }

    private static void print(DemoResult result) {
        System.out.printf("%n%s%n", result.topic());
        result.observations().forEach((label, value) ->
                System.out.printf("  %-27s %s%n", label + ":", value));
    }
}

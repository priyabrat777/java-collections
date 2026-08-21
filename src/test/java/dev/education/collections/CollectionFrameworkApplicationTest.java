package dev.education.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import org.junit.jupiter.api.Test;

class CollectionFrameworkApplicationTest {

    @Test
    void everyDemoCompletesAndProducesUsefulOutput() {
        var demos = CollectionFrameworkApplication.demos();
        assertEquals(8, demos.size());

        assertTimeoutPreemptively(Duration.ofSeconds(2), () -> demos.forEach(demo -> {
            DemoResult result = demo.run();
            assertFalse(result.topic().isBlank());
            assertFalse(result.observations().isEmpty());
        }));
    }

    @Test
    void demoResultMakesADefensiveUnmodifiableCopy() {
        var source = new java.util.LinkedHashMap<String, String>();
        source.put("before", "value");
        var result = new DemoResult("topic", source);

        source.put("after", "not visible");

        assertEquals(java.util.Map.of("before", "value"), result.observations());
        assertThrows(UnsupportedOperationException.class,
                () -> result.observations().put("mutation", "rejected"));
    }
}

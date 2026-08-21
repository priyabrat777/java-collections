package dev.education.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable output from a collection demonstration. */
public record DemoResult(String topic, Map<String, String> observations) {

    public DemoResult {
        Objects.requireNonNull(topic, "topic must not be null");
        Objects.requireNonNull(observations, "observations must not be null");
        observations = java.util.Collections.unmodifiableMap(new LinkedHashMap<>(observations));
    }
}

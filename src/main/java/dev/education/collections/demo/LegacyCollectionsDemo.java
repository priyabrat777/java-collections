package dev.education.collections.demo;

import dev.education.collections.CollectionDemo;
import dev.education.collections.DemoResult;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Properties;

/** Demonstrates legacy collection APIs retained for compatibility. */
public final class LegacyCollectionsDemo implements CollectionDemo {

    @Override
    public String name() {
        return "Legacy key-value collections";
    }

    @Override
    public DemoResult run() {
        var observations = new LinkedHashMap<String, String>();

        var hashtable = new Hashtable<String, Integer>();
        hashtable.put("one", 1);
        hashtable.computeIfAbsent("two", ignored -> 2);
        observations.put("Hashtable", hashtable.toString());

        Dictionary<String, String> dictionary = new Hashtable<>();
        dictionary.put("legacy-key", "legacy-value");
        Enumeration<String> keys = dictionary.keys();
        observations.put("Dictionary / Enumeration", keys.nextElement());

        var defaults = new Properties();
        defaults.setProperty("region", "global");
        var properties = new Properties(defaults);
        properties.setProperty("mode", "demo");
        observations.put("Properties", "mode=" + properties.getProperty("mode")
                + ", inherited-region=" + properties.getProperty("region"));
        return new DemoResult(name(), observations);
    }
}

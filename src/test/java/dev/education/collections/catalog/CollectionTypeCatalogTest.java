package dev.education.collections.catalog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class CollectionTypeCatalogTest {

    @Test
    void catalogContainsEveryDocumentedTypeExactlyOnce() {
        var entries = CollectionTypeCatalog.entries();
        var uniqueNames = entries.stream()
                .map(CollectionTypeCatalog.Entry::typeName)
                .collect(Collectors.toSet());

        assertEquals(80, entries.size(), "Update this audit when the Java API inventory changes");
        assertEquals(entries.size(), uniqueNames.size(), "Catalog type names must be unique");
        assertTrue(entries.stream().allMatch(entry -> !entry.purpose().isBlank()));
    }

    @Test
    void everyCatalogEntryIsAPublicJava25Type() throws ClassNotFoundException {
        for (var entry : CollectionTypeCatalog.entries()) {
            Class<?> type = Class.forName(entry.typeName());
            assertTrue(java.lang.reflect.Modifier.isPublic(type.getModifiers()), entry.typeName());
        }
    }
}

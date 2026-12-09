package com.memdex;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.junit.jupiter.api.Test;

class MemdexTest {

    @Test
    void buildAndDependenciesWork() {
        Cache<String, Integer> cache = Caffeine.newBuilder().maximumSize(10).build();
        cache.put("answer", 42);
        assertEquals(42, cache.getIfPresent("answer"));
    }
}

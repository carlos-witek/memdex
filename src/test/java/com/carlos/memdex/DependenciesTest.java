package com.carlos.memdex;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.Test;

class DependenciesTest {

    @Getter
    @Setter
    static class Holder {
        private String value;
    }

    @Test
    void lombokAndCaffeineWork() {
        Holder holder = new Holder();
        holder.setValue("memdex");
        assertEquals("memdex", holder.getValue());

        Cache<String, Integer> cache = Caffeine.newBuilder().maximumSize(10).build();
        cache.put("answer", 42);
        assertEquals(42, cache.getIfPresent("answer"));
    }
}

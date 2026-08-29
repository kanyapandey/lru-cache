package com.example.lru;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LruApplication {

	public static void main(String[] args) {

		System.out.println("=== LRU Cache Demo ===\n");

		LruCache<String, Integer> cache = new LruCache<>(3);

		// Test 1: Basic put and get
		System.out.println("1. Adding items to cache (capacity = 3)");
		cache.put("a", 1);
		cache.put("b", 2);
		cache.put("c", 3);
		System.out.println("   Cache state: {a=1, b=2, c=3}");

		// Test 2: Get operation updates recency
		System.out.println("\n2. Accessing 'a' makes it most recently used");
		Integer valueA = cache.get("a");
		System.out.println("   get('a') = " + valueA);
		System.out.println("   Order now: b (LRU) -> c -> a (MRU)");

		// Test 3: Eviction on capacity overflow
		System.out.println("\n3. Adding 'd' should evict 'b' (the LRU item)");
		cache.put("d", 4);
		System.out.println("   put('d', 4)");

		Integer valueB = cache.get("b");
		System.out.println("   get('b') = " + valueB + " (null means evicted)");
	}

}

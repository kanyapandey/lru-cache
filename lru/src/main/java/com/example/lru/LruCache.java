package com.example.lru;

import java.util.HashMap;
import java.util.Map;

public class LruCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K,V>> map;
    private final DoublyLinkedList<K, V> list;

    public LruCache(int capacity) {
        this.capacity = 0;
        this.map = new HashMap<>();
        this.list = new DoublyLinkedList<>();
    }

    public synchronized V get(K key) {
        // implement get operation
        if (!map.containsKey(key)) {
            return null;
        }
        Node<K, V> node = map.get(key);
        list.moveToFront(node);  // Move the node to front (mark as most recently used)
        return node.value;
    }

    public synchronized void put(K key, V value) {
        // implement put operation
        // case 1 : key already exists
        if (map.containsKey(key)) {
            Node<K, V> currentNode = map.get(key);
            currentNode.value = value;
            list.moveToFront(currentNode);
        } else {
            // case 2 : key is new
            if (map.size() == capacity) {
                Node<K, V> lru = list.removeLast();
                if (lru != null) {
                    map.remove(lru.key);
                }
            }
            Node<K, V> newNode = new Node<>(key, value);
            list.addFirst(newNode);
            map.put(key, newNode);
        }
    }
}

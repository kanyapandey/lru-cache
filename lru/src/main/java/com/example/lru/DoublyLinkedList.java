package com.example.lru;

public class DoublyLinkedList<K, V> {
    private final Node<K, V> head;
    private final Node<K, V> tail;

    public DoublyLinkedList() {
        // create dummy nodes
        head = new Node<>(null, null);
        tail = new Node<>(null, null);

        // link them together
        head.next = tail;
        tail.prev = head;
    }

    public void addFirst(Node<K, V> node) {
        // insert node between head(dummy) and head.next
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public void remove(Node<K, V> node) {
        // bypass the node by linking its neighbors
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void moveToFront(Node<K, V> node) {
        // remove node first and then add it to the front
        remove(node);
        addFirst(node);
    }

    public Node<K, V> removeLast() {
        // remove and return the node just before tail (the LRU node)
        if (tail.prev == head) return null;
        Node<K, V> lastNode = tail.prev;
        remove(lastNode);
        return lastNode;
    }
}

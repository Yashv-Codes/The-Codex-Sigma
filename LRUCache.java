import java.util.*;
public class LRUCache {
    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private HashMap<Integer, Node> map = new HashMap<>();
    private Node head = new Node(0, 0); // dummy head (most recent side)
    private Node tail = new Node(0, 0); // dummy tail (least recent side)
    private int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) 
            return -1;

        Node node = map.get(key);
        remove(node);
        insertFront(node); // mark as most recently used
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) 
            remove(map.get(key)); // remove old node
        
        if (map.size() == capacity) 
            remove(tail.prev);    // evict least recently used
        
        insertFront(new Node(key, value));
    }

    // remove node from both map and DLL
    private void remove(Node node) {
        map.remove(node.key);
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // insert node right after dummy head and add to map
    private void insertFront(Node node) {
        map.put(node.key, node);
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); 
        cache.put(3, 3);                  // evicts key 2
        System.out.println(cache.get(2)); // returns -1 (not found)
        cache.put(4, 4);                  // evicts key 1
        System.out.println(cache.get(1)); // returns -1 (not found)
        System.out.println(cache.get(3)); // returns 3
        System.out.println(cache.get(4)); // returns 4
    }
}
}

import java.util.*;
public class HashMapImplementation {
    static class HashMap<K, V> { // Generics
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n; // Total number of nodes (key-value pairs)
        private int N; // Total number of buckets (array size)
        private LinkedList<Node> buckets[]; // Array of LinkedLists

        @SuppressWarnings("unchecked")
        public HashMap() {
            this.N = 4;
            this.buckets = new LinkedList[4];
            for (int i = 0; i < 4; i++) {
                this.buckets[i] = new LinkedList<>();
            }
        }

        // 1. Convert key -> valid bucket index (0 to N-1)
        private int hashFunction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % N;
        }

        // 2. Search for key inside a specific bucket's LinkedList
        private int searchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];
            int di = 0;

            for (int i = 0; i < ll.size(); i++) {
                Node node = ll.get(i);
                if (node.key.equals(key)) { // safer than == for objects/Strings
                    return di;
                }
                di++;
            }
            return -1; // key not found
        }

        // 3. Double the bucket array when load factor > threshold
        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldBuck[] = buckets;
            buckets = new LinkedList[N * 2];
            N = 2 * N;

            for (int i = 0; i < buckets.length; i++) {
                buckets[i] = new LinkedList<>();
            }

            // Re-insert all old nodes into the new larger buckets
            for (int i = 0; i < oldBuck.length; i++) {
                LinkedList<Node> ll = oldBuck[i];
                for (int j = 0; j < ll.size(); j++) {
                    Node node = ll.remove();
                    put(node.key, node.value);
                }
            }
        }

        // Insert or Update a key-value pair - O(lambda) -> O(1) avg
        public void put(K key, V value) {
            int bi = hashFunction(key);      // bucket index
            int di = searchInLL(key, bi);    // data index inside bucket (-1 if missing)

            if (di != -1) {
                // Key already exists -> update value
                Node node = buckets[bi].get(di);
                node.value = value;
            } else {
                // New key -> add to LinkedList
                buckets[bi].add(new Node(key, value));
                n++;
            }

            double lambda = (double) n / N;
            if (lambda > 2.0) {
                rehash();
            }
        }

        // Check if key exists - O(1) avg
        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);
            return di != -1;
        }

        // Delete a key and return its value - O(1) avg
        public V remove(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            } else {
                return null;
            }
        }

        // Fetch value for a key - O(1) avg
        public V get(K key) {
            int bi = hashFunction(key);
            int di = searchInLL(key, bi);

            if (di != -1) {
                Node node = buckets[bi].get(di);
                return node.value;
            } else {
                return null;
            }
        }

        // Return all keys as an ArrayList
        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for (int i = 0; i < buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];
                for (int j = 0; j < ll.size(); j++) {
                    keys.add(ll.get(j).key);
                }
            }
            return keys;
        }

        public boolean isEmpty() {
            return n == 0;
        }
    }

    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        ArrayList<String> keys = hm.keySet();
        for (int i = 0; i < keys.size(); i++) {
            String key = keys.get(i);
            System.out.println(key + " -> " + hm.get(key));
        }

        System.out.println("Remove India: " + hm.remove("India"));
        System.out.println("Get India: " + hm.get("India"));
    }
}

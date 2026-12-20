import java.util.*;
public class Hashmap {
    public static void main(String[] args){
        HashMap<String,Integer> hm = new HashMap<>();
        // insert - O(1)
        hm.put("India", 100);
        hm.put("Russia", 90);
        hm.put("US", 70);
        hm.put("China", 150);

        // System.out.println(hm);

        // Get - O(1)
        // System.out.println(hm.get("China"));

        // contains - O(1)
        // System.out.println(hm.containsKey("India"));

        // remove - O(1)
        // System.out.println(hm.remove("China"));
        // System.out.println(hm.remove("japan"));

        // Iteration
        // Set<String> keys = hm.keySet();
        // System.out.println(keys);

        // for (String k : keys) {
            // System.out.println("key: "+ k + " ,value: "+ hm.get(k));
        // }

        // System.out.println(hm.entrySet());


        // 2. LINKED HASHMAP
        LinkedHashMap<String,Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 100);
        lhm.put("China", 150);
        lhm.put("USA", 80);

        // System.out.println(lhm);


        // 3. TREE HASHMAP
        TreeMap<String,Integer> tm = new TreeMap<>();
        tm.put("India", 150);
        tm.put("Austarlia", 70);
        tm.put("USA", 90);

        System.out.println(tm);
    }
}

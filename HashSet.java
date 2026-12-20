import java.util.*;
public class Hashset {
    public static void main(String[] args){
        // HashSet<Integer> set = new HashSet<>();
        // set.add(1);
        // set.add(2);
        // set.add(1);
        // set.add(3);
        // System.out.println(set);
        // System.out.println(set.contains(2));
        // set.remove(2);
        // System.out.println(set);
        // System.out.println("Size = "+set.size());

        HashSet<String> set = new HashSet<>();
        set.add("Delhi");
        set.add("Rajasthan");
        set.add("Calcutta");
        System.out.println(set);

        // Iterator i = set.iterator();
        // while(i.hasNext()){
        //     System.out.println(i.next());
        // }

        // for (String city : set) {
        //     System.out.println(city);
        // }

        LinkedHashSet<String> city = new LinkedHashSet<>();
        city.add("Pilani");
        city.add("Chirawa");
        city.add("Sultana");
        System.out.println(city);

        TreeSet<String> ts = new TreeSet<>();
        ts.add("Alabama");
        ts.add("Washington");
        ts.add("Madrid");
        System.out.println(ts);

        // Count Distinct Elements
    }
}

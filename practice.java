import java.util.*;
public class practice {
    public static int find(String s, String t){
        HashMap<Character, Queue<Integer>> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);

            if(!map.containsKey(c))
                map.put(c, new LinkedList<>());

            map.get(c).add(i);
        }
        int mindiff = 0;
        for(int i=0; i<t.length(); i++){
            char ch = t.charAt(i);
            int idx = map.get(ch).remove();
            mindiff += Math.abs(idx - i);
        }
        return mindiff;
    }
    public static void main(String[] args){
        String s = "aabc";
        String t = "baca";
        System.out.println(find(s, t));
    }
}

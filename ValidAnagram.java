import java.util.HashMap;

public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        // Different lengths can never be anagrams
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Count frequency of every character in string s
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Subtract frequency using characters in string t
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (map.get(ch) != null) {
                if (map.get(ch) == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, map.get(ch) - 1);
                }
            } else {
                return false; // extra character found in t
            }
        }

        // If map is empty, both strings had exact same characters & counts
        return map.isEmpty();
    }

    public static void main(String[] args) {
        String s = "race";
        String t = "care";
        System.out.println(isAnagram(s, t)); // Prints: true
    }
}

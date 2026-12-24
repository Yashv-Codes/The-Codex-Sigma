public class Tries {
    static class Node {
        Node[] children = new Node[26];
        boolean eow = false;

        public Node() {
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    public static void insert(String word) { // O(L)
        Node curr = root;
        for (int lvl = 0; lvl < word.length(); lvl++) {
            int idx = word.charAt(lvl) - 'a';

            if (curr.children[idx] == null)
                curr.children[idx] = new Node();

            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static boolean search(String key) {
        Node curr = root;
        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';

            if (curr.children[idx] == null)
                return false;

            curr = curr.children[idx];
        }
        return curr.eow == true;
    }

    // PROBLEM
    public static boolean wordBreak(String key) {
        if (key.length() == 0)
            return true; // entire string matched

        for (int i = 1; i <= key.length(); i++) {
            if (search(key.substring(0, i)) && wordBreak(key.substring(i)))
                return true;
        }
        return false;
    }

    // PROBLEM
    public static boolean startsWith(String prefix) {
        Node curr = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';

            if (curr.children[idx] == null)
                return false;

            curr = curr.children[idx];
        }
        return true;
    }

    // Unique Substr
    public static int countNodes(Node root) {
        if (root == null)
            return 0;

        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null)
                count += countNodes(root.children[i]);
        }
        return count + 1; // root node included
    }

    // Longest Word in Dictionary
    static String ans = "";

    public static void longestWord(Node root, StringBuilder temp) {
        if (root == null)
            return;

        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null && root.children[i].eow == true) {
                char ch = (char) (i + 'a');
                temp.append(ch);

                if (temp.length() > ans.length()) // to remember longest word and avoid get overwritten
                    ans = temp.toString();

                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length() - 1); // Backtrack
            }
        }
    }

    public static String findlongestWord(String[] words){
        root = new Node(); // reset to pass all test cases
        ans = "";

        for(String str : words){
            insert(str);
        }

        longestWord(root, new StringBuilder(""));
        return ans;
    }

    public static void main(String[] args) {
        // String str = "ababa";

        // suffix -> insert in trie
        // for (int i = 0; i < str.length(); i++) {
        // String suffix = str.substring(i);
        // insert(suffix);
        // }

        String[] words = { "a", "banana", "ap", "app", "appl", "apply", "apple" };
        System.out.println(findlongestWord(words));
    }
}

        


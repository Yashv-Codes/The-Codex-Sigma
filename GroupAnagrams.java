import java.util.*;
public class GroupAnagrams {
    static class Node{
        Node[] children = new Node[26];
        boolean eow = false;
        List<String> data = new ArrayList<>();

        public Node(){
            for(int i=0; i<26; i++){
                children[i] = null;
            }
        }
    }

    static Node root = new Node();

    public static void insert(String word){
        char[] ch = word.toCharArray();
        Arrays.sort(ch);
        String sortedWord = new String(ch);

        for(int i=0; i<sortedWord.length(); i++){
            
        }
    }

    public static List<List<String>> group(String[] strs){
        Node root = new Node();
        for(String word : strs){
            insert(word);
        }

        List<List<String>> ans = new ArrayList<>();
        dfs(root, ans);
        return ans;
    }
}

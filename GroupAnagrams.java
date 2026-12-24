import java.util.*;
public class GroupAnagrams {
    static class Node{
        Node[] children = new Node[26];
        boolean eow = false;
        List<String> data = new ArrayList<>(); // Stores original words that share same sorted path

        public Node(){
            for(int i=0; i<26; i++){
                children[i] = null;
            }
        }
    }

    static Node root = new Node();
    
    // Sorts the word, builds the path, drops original word in curr.data
    public static void insert(String word){
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        Node curr = root;

        for(char ch : chars){
            int idx = ch - 'a';
            if(curr.children[idx] == null)
                curr.children[idx] = new Node();

            curr = curr.children[idx];
        }

        curr.eow = true;
        curr.data.add(word);
    }
    
    // Walks the entire Trie and grabs every group marked with eow = true
    public static void collector(Node curr, List<List<String>> ans){
        if(curr == null)
            return;

        if(curr.eow)
            ans.add(curr.data);

        for(int i=0; i<26; i++){
            if(curr.children[i] != null)
                collector(curr.children[i], ans);
        }
    }
    
    // Reset trie, inserts all words, collects all groups
    public static List<List<String>> group(String[] strs){
        root = new Node();  // reset b/c if new arr passed then root would still hold words of previos arr also
        for(String word : strs){
            insert(word);
        }

        List<List<String>> ans = new ArrayList<>();
        collector(root, ans);
        return ans;
    }

    public static void main(String[] args){
        String[] strs = {"eat", "tea", "nat", "tan", "bat", "ate"};
        System.out.println(group(strs));
    }
}

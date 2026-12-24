public class practice {
    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;

        public Node() {
            for (int i = 0; i < children.length; i++) {
                children[i] = null;
            }
        }
    }

    static Node root = new Node();
    static String ans = "";

    public static void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null)
                curr.children[idx] = new Node();

            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static void longestWord(Node root, StringBuilder temp) {
        if (root == null)
            return;

        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null && root.children[i].eow == true) {
                char ch = (char) (i + 'a');
                temp.append(ch);

                if (temp.length() > ans.length())
                    ans = temp.toString();

                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }

    public static String findlongestWord(String[] words){
        root = new Node();
        ans = "";

        for(String str : words){
            insert(str);
        }

        longestWord(root, new StringBuilder(""));
        return ans;
    }

    public static void main(String[] args){
        String[] words = {"w", "wo", "wor", "worl", "world"};
        System.out.println(findlongestWord(words));
    }
}

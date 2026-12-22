import java.util.*;

public class AssignmentHashmap {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }

    static class Info {
        Node node;
        int hd;

        public Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public static void BottomView(Node root) {
        HashMap<Integer, Node> map = new HashMap<>();
        Queue<Info> q = new LinkedList<>();

        q.add(new Info(root, 0));
        q.add(null);

        int min = 0;
        int max = 0;

        while (!q.isEmpty()) {
            Info curr = q.remove();
            if (curr == null) {
                if (q.isEmpty())
                    break;

                else
                    q.add(null);
            }

            else {
                map.put(curr.hd, curr.node); // No containsKey check like we did in topView

                if (curr.node.left != null) {
                    q.add(new Info(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }

                if (curr.node.right != null) {
                    q.add(new Info(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }
            }
        }

        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data + " ");
        }
    }
    
    // Q2 : Two Sum
    public static ArrayList<Integer> twoSum(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];

            if (map.containsKey(diff)) {
                ans.add(map.get(diff)); // idx of earlier element
                ans.add(i); // idx of curr element
                return ans; // found pair, stop here
            }

            map.put(arr[i], i); // add curr element and its idx
        }
        return ans; // no pair exists
    }
    
    // Q3 : Sort by Frequency
    public static String sortbyFreq(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char s = str.charAt(i);
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        // ArrayList<Character> chars = new ArrayList<>(map.keySet());
        // chars.sort((a, b) -> map.get(b) - map.get(a));

        // StringBuilder sb = new StringBuilder();
        // for (char ch : chars) {
        //     int count = map.get(ch);
        //     for (int i = 0; i < count; i++) {
        //         sb.append(ch);
        //     }
        // }
        
        // Max heap sorted by freq
        PriorityQueue<Character> pq = new PriorityQueue<>((a, b) -> map.get(b) - map.get(a)); 
        pq.addAll(map.keySet());

        StringBuilder sb = new StringBuilder("");
        while (!pq.isEmpty()) {
            char ch = pq.poll();
            int count = map.get(ch);
            for (int i = 0; i < count; i++) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(sortbyFreq("tree"));
    }
}

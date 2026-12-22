import java.util.*;
public class AssignmentHashmap {
    static class Node{
        int data;
        Node left, right;

        public Node(int data){
            this.data = data;
        }
    }

    static class Info{
        Node node;
        int hd;

        public Info(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }

    public static void BottomView(Node root){
        HashMap<Integer, Node> map = new HashMap<>();
        Queue<Info> q = new LinkedList<>();

        q.add(new Info(root, 0));
        q.add(null);

        int min = 0;
        int max = 0;

        while(!q.isEmpty()){
            Info curr = q.remove();
            if(curr == null){
                if(q.isEmpty())
                    break;

                else
                    q.add(null);
            }

            else{
                map.put(curr.hd, curr.node); // No containsKey check like we did in topView

                if(curr.node.left != null){
                    q.add(new Info(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }

                if(curr.node.right != null){
                    q.add(new Info(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }
            }
        }

        for(int i=min; i<=max; i++){
            System.out.print(map.get(i).data+" ");
        }
    }

    public static List<Integer> twoSum(int[] arr, int target){
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        int sum = 0;
        for(int i=0; i<arr.length; i++){
            sum += arr[i];

            if(map.containsKey(sum - target))
                ans.add(map.get(sum));

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return ans;
    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.right = new Node(4);
        root.left.right.right = new Node(5);
        root.left.right.right.right = new Node(6);

        BottomView(root);
    }
}

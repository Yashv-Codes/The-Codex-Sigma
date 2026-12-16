import java.util.ArrayList;

public class AssignBST {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int rangeSumBST(Node root, int l, int r) {
        if (root == null)
            return 0;

        // root is INSIDE [low, high] -> include root.data + both subtrees
        if (root.data >= l && root.data <= r)
            return root.data + rangeSumBST(root.left, l, r) + rangeSumBST(root.right, l, r);

        else if (root.data < l)
            return rangeSumBST(root.right, l, r);

        else
            return rangeSumBST(root.left, l, r);
    }

    public static int maxSum(Node root, int k) {
        mindiff = Integer.MAX_VALUE;
        closestval = -1;
        findClosestNode(root, k);
        return closestval;
    }

    static int mindiff;
    static int closestval;

    public static void findClosestNode(Node root, int k) {
        if (root == null)
            return; // best answer already saved in closestval

        if (root.data == k) {
            mindiff = 0;
            closestval = root.data;
        }

        // Update minDiff and closestVal if current node is closer to k
        int currdiff = Math.abs(root.data - k);
        if (mindiff > currdiff) {
            mindiff = currdiff;
            closestval = root.data;
        }

        if (root.data < k)
            findClosestNode(root.right, k);

        else
            findClosestNode(root.left, k);
    }
    
    public static void getInorder(Node root, ArrayList<Integer> arr) {
        if (root == null)
            return;
        getInorder(root.left, arr);
        arr.add(root.data);
        getInorder(root.right, arr);
    }

    public static int kthSmallestBrute(Node root, int k) {
        ArrayList<Integer> arr = new ArrayList<>();
        getInorder(root, arr);
        return arr.get(k - 1); // For Kth Largest: arr.get(arr.size() - k)
    }

    static int count;
    static int ans;

    public static void helper(Node root, int k){
        if(root == null || count >= k)
            return;

        helper(root.left, k);

        // Process current node
        count++;
        if(count == k){
            ans = root.data;
            return;
        }

        // needed if k hasn't been reached yet
        helper(root.right, k);
    }

    public static int kthSmallest(Node root, int k){
        count = 0; ans = -1;
        helper(root, k);
        return ans;
    }

    public static int twoSumBST(Node root1, Node root2, int x){
        ArrayList<Integer> arr1 = new ArrayList<>();
        getInorder(root1, arr1);

        ArrayList<Integer> arr2 = new ArrayList<>();
        getInorder(root2, arr2);

        int i = 0, j = arr2.size() -1; // we have to check all possible combinations i.e. 7 * 7 = 49
        int pair = 0;
        while(i < arr1.size() && j < arr2.size()){
            int sum = arr1.get(i) + arr2.get(j);
            if(sum == x){
                pair++;
                i++; j--;
            }
            else if(sum < x)
                i++;
            else
                j--;
        }
        return pair;
    }

    // Max sum BST
    static int maxsum;
    static class Info{
        boolean isBST;
        int min, max, sum;

        public Info(boolean isBST, int min, int max, int sum){
            this.isBST = isBST;
            this.min = min;
            this.max = max;
            this.sum = sum;
        }
    }

    public static Info maxSum(Node root){
        if(root == null)
            return new Info(true, Integer.MAX_VALUE, Integer.MIN_VALUE, 0);

        Info left = maxSum(root.left);
        Info right = maxSum(root.right);
        int min = Math.min(root.data, Math.min(left.min, right.min));
        int max = Math.max(root.data, Math.max(left.max, right.max));

        if(root.data <= left.max || root.data >= right.min){
            return new Info(false, min, max, sum);
        }
        
        if(left.isBST && right.isBST){
            int sum = root.data + left.sum + right.sum;
            maxsum = Math.max(maxsum, sum);
            return new Info(true, min, max, sum);
        }
        return new Info(false, min, max, sum);
    }

    public static int maxSumBST(Node root){
        maxsum = 0;
        maxSum(root);
        return maxsum;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(4);
        root.left.left = new Node(2);
        root.left.right = new Node(4);
        root.right = new Node(3);
        root.right.left = new Node(2);
        root.right.right = new Node(5);
        root.right.right.left = new Node(4);
        root.right.right.right = new Node(6);
        System.out.println(maxSumBST(root));
    }
}

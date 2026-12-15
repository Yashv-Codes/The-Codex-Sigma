public class AssignBST {
    static class Node{
        int data;
        Node left, right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public static int rangeSumBST(Node root, int l, int r, int sum){
        if(root == null)
            return 0;
        
        // root is INSIDE [low, high] -> include root.data + both subtrees
        if(root.data >= l && root.data <= r){
            rangeSumBST(root.left, l, r, sum);
            sum += root.data;
            rangeSumBST(root.right, l, r, sum);
        }
        else if(root.data < l)
            rangeSumBST(root.right, l, r, sum);

        else
            rangeSumBST(root.left, l, r, sum);

        return sum;
    }

    public static void main(String[] args){
        Node root = new Node(8);
        root.left = new Node(5);
        root.left.left = new Node(3);
        root.left.right = new Node(6);
        root.right = new Node(11);
        root.right.right = new Node(20);
        System.out.println(rangeSumBST(root, 3, 15, 0));
    }
}

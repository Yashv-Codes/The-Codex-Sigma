public class AssignBinaryTree {
    static class Node{
        int data;
        Node left, right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static boolean isUnivalued(Node root){
        if(root == null)
            return false;
        boolean left = isUnivalued(root.left);
        boolean right = isUnivalued(root.right);

        return left.data == right.data;
    }
}

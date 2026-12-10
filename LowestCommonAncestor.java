import java.util.*;
public class LowestCommonAncestor {
    static class Node{
        int data;
        Node left, right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static boolean getPath(Node root, int n, ArrayList<Node> path){
        if(root == null)
            return false;

        path.add(root);

        if(root.data == n)
            return true;

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        if(foundLeft || foundRight)
            return true;

        path.remove(path.size() - 1);
        return false;
    }

    public static Node lca(Node root, int n1, int n2){ // T.C. = O(n) = S.C.
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        // Lowest Common Ancestor
        int i;
        for(i=0; i<path1.size() && i<path2.size(); i++){
            if(path1.get(i) != path2.get(i))
                break;
        }
        Node lca = path1.get(i-1);
        return lca;
    }

    // OPTIMAL APPROACH 
    public static Node lca1(Node root, int n1, int n2){ // T.C. = O(n), S.C. = O(n) -> stack space
        if(root == null || root.data == n1 || root.data == n2)
            return root;

        Node leftLca = lca1(root.left, n1, n2);
        Node rightLca = lca1(root.right, n1, n2);

        if(rightLca == null)
            return leftLca;

        if(leftLca == null)
            return rightLca;

        return root; // one node found each side
    }

    // Min Distance b/w nodes
    public static int lcaDist(Node root, int n){
        if(root == null)
            return -1;

        if(root.data == n)
            return 0;

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if(leftDist == -1 && rightDist == -1)
            return -1;
        else if(leftDist == -1)
            return rightDist + 1;
        else
            return leftDist + 1;
    }

    public static int minDist(Node root, int n1, int n2){
        Node lca = lca1(root, n1, n2);
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
    }

    public static int KthAncestor(Node root, int n, int k){
        if(root == null)
            return -1;

        if(root.data == n)
            return 0;

        int leftDist = KthAncestor(root.left, n, k);
        int rightDist = KthAncestor(root.right, n, k);

        if(leftDist == -1 && rightDist == -1)
            return -1;

        int max = Math.max(leftDist, rightDist);
        if(max + 1 == k)
            System.out.println(root.data);

        return max + 1;
    }

    public static int transform(Node root){
        if(root == null)
            return 0;

        int leftChild = transform(root.left);
        int rightChild = transform(root.right);

        int data = root.data;

        int newRight = root.right == null ? 0 : root.right.data;
        int newLeft = root.left == null ? 0 : root.left.data;

        root.data = newLeft + leftChild + newRight + rightChild;
        return data;
    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        // System.out.println("Lowest Common Ancestor = "+lca1(root,4,6).data);
        // System.out.println("Min distance between nodes = "+minDist(root,4,6));
        // KthAncestor(root, 5, 1);
        System.out.println(transform(root).data);
    }
}

public class BinarytreeAdvance {
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int height(Node root) {
        if (root == null)
            return 0;

        int lh = height(root.left);
        int rh = height(root.right);
        return Math.max(lh, rh) + 1;
    }

    public static int count(Node root) {
        if (root == null)
            return 0;

        int lc = count(root.left);
        int rc = count(root.right);
        return lc + rc + 1;
    }

    public static int sum(Node root) {
        if (root == null)
            return 0;

        int ls = sum(root.left);
        int rs = sum(root.right);
        return ls + rs + root.data;
    }

    public static int diameter(Node root) { // O(n^2)
        if (root == null)
            return 0;

        int leftDiam = diameter(root.left);
        int leftHt = height(root.left);
        int rightDiam = diameter(root.right);
        int rightHt = height(root.right);

        int selfDiam = leftHt + rightHt + 1;

        return Math.max(selfDiam, Math.max(leftDiam, rightDiam));
    }

    static class Info {
        int diam, ht;

        public Info(int diameter, int height) {
            this.diam = diameter;
            this.ht = height;
        }
    }

    // Better Approach - O(n)
    public static Info diameter1(Node root) {
        if (root == null)
            return new Info(0, 0);

        Info leftInfo = diameter1(root.left);
        Info rightInfo = diameter1(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        return new Info(diam, ht);
    }

    public static boolean isIdentical(Node node, Node subRoot) {
        // Both hit null at the exact same spot -> Good! They match here.
        if (node == null && subRoot == null)
            return true;

        // One became null or diff shape or diff values
        if (node == null || subRoot == null || node.data != subRoot.data)
            return false;

        if (!isIdentical(node.left, subRoot.left))
            return false;

        if (!isIdentical(node.right, subRoot.right))
            return false;

        return true;
    }

    public static boolean isSubtree(Node root, Node subRoot) {
        // Reached the end of the big tree without finding subRoot
        if (root == null)
            return false;

        if (root.data == subRoot.data) {
            if (isIdentical(root, subRoot))
                return true;
        }

        // Didn't match at this node -> Keep searching in the Left subtree OR Right
        // subtree.
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    public static void Klevel(Node root, int lvl, int k){
        if(root == null)
            return;

        if(lvl == k){
            System.out.print(root.data+" ");
            return;
        }

        klevel(root, lvl+1, k);
        klevel(root, lvl+1, k);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.right = new Node(6);

        Node subRoot = new Node(2);
        subRoot.left = new Node(4);
        subRoot.right = new Node(5);

        System.out.println(isSubtree(root, subRoot));
    }
}

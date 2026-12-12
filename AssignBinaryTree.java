import java.util.*;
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
            return true;

        if(root.left != null && root.left.data != root.data)
            return false;

        if(root.right != null && root.right.data != root.data)
            return false;

        // Recursively verify both left and right subtrees
        return isUnivalued(root.left) && isUnivalued(root.right);
    }

    public static Node invertTree(Node root){
        if(root == null)
            return null;

        Node leftMirror = invertTree(root.left);
        Node rightMirror = invertTree(root.right);

        root.left = rightMirror;
        root.right = leftMirror;

        return root;
    }

    // Another Approach
    public static Node invertTree1(Node root){
        if(root == null)
            return null;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            Node curr = q.remove();

            // Swapping nodes in tree
            Node temp = curr.left;
            curr.left = curr.right;
            curr.right = temp;

            if(curr.left != null)
                q.add(curr.left);

            if(curr.right != null)
                q.add(curr.right);
        }
        return root;
    }

    // * USE POSTORDER TRAVERSAL *
    public static Node deleteLeaves(Node root, int x){
        if(root == null)
            return null;

        root.left = deleteLeaves(root.left, x);
        root.right = deleteLeaves(root.right, x);

        // Delete a leaf node with value x
        if(root.data == x && root.left == null && root.right == null)
            return null; 

        return root;
    }
    
    public static String duplicateSubtree(Node root, HashMap<String, Integer> map){
        if(root == null)
            return "#";

        String left = duplicateSubtree(root.left, map); // Convert to string makes work easier and clean
        String right = duplicateSubtree(root.right, map);
        
        String curr = root.data + "," + left + "," + right; // E.g. = "3, #, #"

        if(!map.containsKey(curr))
            map.put(curr, 1);

        else{
            int count = map.get(curr) + 1;
            map.put(curr, count);

            if(count == 2){
                System.out.print(root.data+" ");
            }
        }
        return curr;
    }

    public static void preOrder(Node root){
        if(root == null)
            return;

        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }

    static int maxSum;
    public static int maxPathSum(Node root){
        maxSum = Integer.MIN_VALUE; // In case all negative nodes
        maxGain(root);
        return maxSum;
    }

    public static int maxGain(Node root){
        if(root == null)
            return 0;
        
        // Ignore negative nodes with 0
        int left = Math.max(0, maxGain(root.left)); 
        int right = Math.max(0, maxGain(root.right));
        
        // V-Bend check in case best path bends at this node and stops here
        int currArch = left + root.data + right;
        maxSum = Math.max(currArch, maxSum);
        
        // Pass only the best single branch upward to parent (a path cannot fork into a Y-shape)
        return root.data + Math.max(left, right);
    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(4);
        root.right = new Node(3);
        root.left.left = new Node(3);
        root.right.left = new Node(4);
        root.right.right = new Node(3);
        root.right.left.left = new Node(3);

        System.out.println("Max Path Sum = "+maxPathSum(root));
    }
}

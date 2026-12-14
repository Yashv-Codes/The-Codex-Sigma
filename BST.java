import java.util.*;
public class BST {
    static class Node{
        int data;
        Node left, right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        if(root.data > val)
            root.left = insert(root.left, val);

        else
            root.right = insert(root.right, val);

        return root;
    }

    public static boolean search(Node root, int key){ // O(h)
        if(root == null)
            return false; // Key not exists

        if(root.data == key)
            return true;

        if(root.data > key)
            return search(root.left, key);

        else
            return search(root.right, key);
    }

    public static Node delete(Node root, int val){
        if(root.data < val)
            root.right = delete(root.right, val); // <-- Parent WAITS to overwrite root.right

        else if(root.data > val)
            root.left = delete(root.left, val); // <-- Parent WAITS to overwrite root.left

        else{
            // Case 1 - leaf node
            if(root.left == null && root.right == null)
                return null;

            // Case 2 - single child
            if(root.left == null)
                return root.right; // <-- Hand right child directly to grandparent

            else if(root.right == null)
                return root.left; // <-- Hand left child directly to grandparent

            // Case 3 - both childern
            Node IS = findinOrderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }
    
    public static Node findinOrderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }

    public static void printInRange(Node root, int k1, int k2){
        if(root == null)
            return;

        if(root.data >= k1 && root.data <= k2){
            printInRange(root.left, k1, k2);
            System.out.print(root.data+" ");
            printInRange(root.right, k1, k2);
        }

        else if(root.data < k1)
            printInRange(root.right, k1, k2);

        else
            printInRange(root.left, k1, k2);
    }

    public static void Root2Leaf(Node root, ArrayList<Integer> path){
        if(root == null)
            return;

        path.add(root.data);
        if(root.left == null && root.right == null)
            printpath(path);

        Root2Leaf(root.left, path);
        Root2Leaf(root.right, path);

        path.remove(path.size() - 1);
    }

    public static void printpath(ArrayList<Integer> path){
        for(int i=0; i<path.size(); i++){
            System.out.print(path.get(i)+" ");
        }
        System.out.println();
    }

    public static boolean isValidBST(Node root, Node min, Node max){
        if(root == null)
            return true;

        else if(min != null && root.data <= min.data)
            return false;

        else if(max != null && root.data >= max.data)
            return false;

        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

    public static Node MirrorBST(Node root){
        if(root == null)
            return null;

        Node leftmirror = MirrorBST(root.left);
        Node rightmirror = MirrorBST(root.right);

        root.left = rightmirror;
        root.right = leftmirror;

        return root;
    }

    public static Node createBST(int arr[], int si, int ei){
        if(si > ei)
            return null;

        int mid = si + (ei - si) / 2;
        Node root = new Node(arr[mid]);
        
        root.left = createBST(arr, si, mid - 1);
        root.right = createBST(arr, mid + 1, ei);

        return root;
    }
    
    public static void inOrder(Node root){
        if(root == null)
            return;

        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    public static void preOrder(Node root){
        if(root == null)
            return;

        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args){
        int arr[] = {3, 5, 6, 8, 10, 11, 14};
        Node root = null;
        for(int i=0; i<arr.length; i++){
            root = insert(root, arr[i]);
        }
       Node parent = createBST(arr,0,arr.length-1);
       preOrder(parent);
    }
}

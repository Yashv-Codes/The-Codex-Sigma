public class practice {
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;

        public Node(){
            for(Node i : children){
                children[i] = null;
            }
        }
    }
}

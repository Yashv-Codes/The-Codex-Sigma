import java.util.*;
public class Heaps {
    static class Student implements Comparable<Student> {
        String name;
        int rank;

        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) {
            return this.rank - s2.rank;
        }
    }

    static class heap {
        ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) {
            arr.add(data); // add at last idx

            int x = arr.size() - 1; // child's idx
            int par = (x - 1) / 2;

            while (arr.get(x) < arr.get(par)) { // O(logn)
                // swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                // update pointers
                x = par;
                par = (x - 1) / 2;
            }
        }

        // min element
        public int peek() {
            return arr.get(0);
        }

        public int remove() {
            if (arr.isEmpty())
                throw new IllegalStateException("Heap is empty");

            int data = arr.get(0);

            // Swap first and last
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size() - 1));
            arr.set(arr.size() - 1, temp);

            // Delete last element
            arr.remove(arr.size() - 1);

            // fix heap
            if (!arr.isEmpty()) {
                heapify(0);
            }
            return data;
        }
        
        private void heapify(int i) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int minIdx = i; // Assume current node is smallest

            // Check if left child exists -> leaf node 
            if (left < arr.size() && arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }

            // leaf node case
            if (right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            // If a child was smaller, swap and recursively heapify down
            if (minIdx != i) {
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx);
            }
        }

        public boolean isEmpty() {
            return arr.isEmpty();
        }
    }

    public static void main(String[] args){
        heap h = new heap();
        h.add(3);
        h.add(4);
        h.add(1);
        h.add(5);

        while(!h.isEmpty()){
            System.out.println(h.remove());
        }
    }
}
        


import java.util.*;
public class SlidingWindowMax {
    static class Pair implements Comparable<Pair> {
        int val;
        int idx;

        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }

        @Override
        public int compareTo(Pair p2) {
            // Descending order (Max-Heap): larger value gets higher priority
            return p2.val - this.val;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3; // window size
        int[] res = new int[arr.length - k + 1]; // total windows = n - k + 1

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        // Step 1: Add the 1st window of k elements
        for (int i = 0; i < k; i++) {
            pq.add(new Pair(arr[i], i));
        }

        // The max of the 1st window is at the top
        res[0] = pq.peek().val;

        // Step 2: Slide the window from index k to n - 1
        for (int i = k; i < arr.length; i++) {
            // Remove elements from the top if they are OUTSIDE the current window
            while (pq.size() > 0 && pq.peek().idx <= (i - k)) {
                pq.remove();
            }

            // Add the new element entering the window
            pq.add(new Pair(arr[i], i));

            // Top element is guaranteed to be inside the window and the maximum
            res[i - k + 1] = pq.peek().val;
        }

        // Print result
        for (int num : res) {
            System.out.print(num + " "); 
        }
    }
}

import java.util.*;
public class AssignmentHeaps {
    public static List<Integer> kthLargest(int[] stream, int k){
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> pq = new PriorityQueue<>();

        for(int i=0; i<stream.length; i++){
            int val = stream[i];

            pq.add(val);
            
            // Keep size ltd. to k, since its min heap remove() kicks out smallest val leaving kth largest at top
            if(pq.size() > 3)
                pq.remove();

            if(pq.size() < 3)
                ans.add(-1);

            else
                ans.add(pq.peek()); // top of min heap contains kth largest
        }
        return ans;
    }

    //  Q2 : Min Time to fill given slots
    static class Pair implements Comparable<Pair>{
        int slot, time;

        public Pair(int slot, int time){
            this.time = time;
            this.slot = slot;
        }

        @Override
        public int compareTo(Pair p2){
            return this.time - p2.time; // slot with the SMALLEST time comes out first
        }
    }

    public static int minTimetofill(int[] arr, int n, int k){
        Queue<Pair> pq = new PriorityQueue<>();
        boolean[] visited = new boolean[n + 1];
        
        // Add all initially filled slots at time = 0
        for(int i=0; i<k; i++){
            pq.add(new Pair(arr[i], 0));
            visited[i] = true;
        }

        int mintime = 0;

        // Always pop the slot with the earliest time
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            int pos = curr.slot;
            int t = curr.time;
            
            // keep track of largest time taken to fill any slot
            mintime = Math.max(t, mintime);
            
            // Left neighbour
            if(pos - 1 >= 1 && !visited[pos - 1]){
                visited[pos] = true;
                pq.add(new Pair(pos-1, t+1));
            }
            
            // Right neighbour
            if(pos + 1 <= n && !visited[pos + 1]){
                visited[pos + 1] = true;
                pq.add(new Pair(pos+1, t+1));
            }
        }
        return mintime;
    }

    // Q3 : Path with min effort
    static class Cell implements Comparable<Cell>{
        int r, c, effort;

        public Cell(int r, int c, int effort){
            this.r = r;
            this.c = c;
            this.effort = effort;
        }

        @Override
        public int compareTo(Cell other){
            return this.effort - other.effort; // smallest effort comes out first
        }
    }

    public static int PathwithMinEffort(int[][] heights){
        int rows = heights.length;
        int cols = heights[0].length;

        int[][] path = new int[rows][cols]; // stores the best path for destination
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                path[i][j] = Integer.MAX_VALUE; 
            }
        }
        path[0][0] = 0; // start 

        // Starting at (0, 0) with effort 0
        PriorityQueue<Cell> pq = new PriorityQueue<>();
        pq.add(new Cell(0, 0, 0));

        // Move all directions
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // Keep popping the smallest effort cell
        while (pq.size() > 0) {
            Cell curr = pq.remove();
            int r = curr.r;
            int c = curr.c;
            int currEffort = curr.effort;

            // If we popped the destination, return immediately
            if (r == rows - 1 && c == cols - 1) {
                return currEffort;
            }

            // If we already found a better way to this cell, ignore this old copy
            if (currEffort > path[r][c]) {
                continue;
            }

            // Check all directions
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                // Boundary conditions
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    int diff = Math.abs(heights[nr][nc] - heights[r][c]);
                    int newEffort = Math.max(currEffort, diff);

                    // Only push if we found a smaller effort
                    if (newEffort < path[nr][nc]) {
                        path[nr][nc] = newEffort;
                        pq.add(new Cell(nr, nc, newEffort));
                    }
                }
            }
        }
        return 0;
    }

    // Q4 : Min operations to halve arr sum
    public static int minOps(int[] arr){
        // Max-Heap storing doubles (largest number comes out first)
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());
        double totalsum = 0;

        for(int i=0; i<arr.length; i++){
            double val = (double)arr[i];
            totalsum += val;
            pq.add(val);
        }
        
        double target = totalsum / 2;
        double currsum = totalsum;
        int ops = 0;
        
        // Keep halving the largest number until target
        while(currsum > target){
            double currval = pq.remove();
            currval /= 2;

            currsum -= currval; // Subtract the amount we reduced
            pq.add(currval); // Put the halved number back in case we need to halve it again
            ops++;
        }
        return ops;
    }

    // Q5: Merge k Sorted LL
    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node mergeKlists(Node[] lists){
        if(lists == null || lists.length == 0)
            return null;
        
        // Min heap sorted by node data
        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.data - b.data);
        for(int i=0; i<lists.length; i++){
            if(lists[i] != null) // Add head of every list
                pq.add(lists[i]);
        }

        Node dummy = new Node(-1); // dummy node will build our ans
        Node temp = dummy;

        while(!pq.isEmpty()){
            Node minNode = pq.remove(); // remove the smallest node
            temp.next = minNode; // attach to the rail
            temp = temp.next; // move the pointer

            if(minNode.next != null) // add remaining nodes of a list
                pq.add(minNode.next);
        }
        return dummy.next;
    }

    public static void main(String[] args){
        int[] arr = {19, 5, 1, 8};
        System.out.println(minOps(arr));
    }
}

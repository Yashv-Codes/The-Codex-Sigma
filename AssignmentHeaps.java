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
            return this.effort - other.effort; // Min-Heap: smallest effort comes out first
        }
    }

    public static int PathwithMinEffort(int[][] heights){
        int rows = heights.length;
        int cols = heights[0].length;

        // 1. dist[r][c] stores the smallest effort needed to reach (r, c)
        int[][] dist = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                dist[i][j] = Integer.MAX_VALUE;
            }
        }
        dist[0][0] = 0;

        // 2. Min-Heap starting at (0, 0) with effort 0
        PriorityQueue<Cell> pq = new PriorityQueue<>();
        pq.add(new Cell(0, 0, 0));

        // Helper arrays to move Up, Down, Left, Right
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        // 3. Keep popping the cheapest cell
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
            if (currEffort > dist[r][c]) {
                continue;
            }

            // Check all 4 neighbors
            for (int i = 0; i < 4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                // Make sure neighbor is inside the grid
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    int diff = Math.abs(heights[nr][nc] - heights[r][c]);
                    int newEffort = Math.max(currEffort, diff);

                    // Only save and push if we found a smaller effort
                    if (newEffort < dist[nr][nc]) {
                        dist[nr][nc] = newEffort;
                        pq.add(new Cell(nr, nc, newEffort));
                    }
                }
            }
        }

        return 0;
    }

    public static void main(String[] args){
        int[][] heights = {{1, 2, 2},
                          {3, 8, 2},
                          {5, 3, 5}};
        System.out.println(PathwithMinEffort(heights));
    }
}

import java.util.*;

public class Assignment1Graph {
    static class Edge {
        int src, dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    static class Pair {
        int node, parent;

        public Pair(int n, int p) {
            this.node = n;
            this.parent = p;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Cycle: 9 - 5 - 1 - 9 (Undirected)
        graph[9].add(new Edge(9, 5));
        graph[5].add(new Edge(5, 9));

        graph[9].add(new Edge(9, 1));
        graph[1].add(new Edge(1, 9));

        graph[5].add(new Edge(5, 1));
        graph[1].add(new Edge(1, 5));

        graph[5].add(new Edge(5, 2));
        graph[2].add(new Edge(2, 5));

        graph[2].add(new Edge(2, 4));
        graph[4].add(new Edge(4, 2));
    }

    public static boolean detectCycleBFS(ArrayList<Edge>[] graph) {
        boolean[] vis = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i] && detectCycle(graph, i, vis))
                return true;
        }
        return false;
    }

    public static boolean detectCycle(ArrayList<Edge>[] graph, int st, boolean[] vis) {
        Queue<Pair> q = new LinkedList<>();
        vis[st] = true;
        q.add(new Pair(st, -1));

        while (!q.isEmpty()) {
            Pair curr = q.remove();
            int u = curr.node;
            int par = curr.parent;

            for (int i = 0; i < graph[u].size(); i++) {
                Edge e = graph[u].get(i);

                // Case 1: neighbor not visited -> mark visited and push with u as parent
                if (!vis[e.dest]) {
                    vis[e.dest] = true;
                    q.add(new Pair(e.dest, u));
                }

                // Case 2: neighbor visited AND it's not our parent -> CYCLE!
                else if (e.dest != par)
                    return true;

                // Case 3: neighbor visited AND it IS our parent -> ignore
            }
        }
        return false;
    }

    // PROBLEM 2
    static class Node {
        int data;
        Node left, right;

        public Node(int d) {
            this.data = d;
        }
    }

    static class Pair1 {
        Node node;
        int depth;

        public Pair1(Node n, int d) {
            this.node = n;
            this.depth = d;
        }
    }

    public static int minDepthOfTree(Node root) {
        if (root == null)
            return 0;

        Queue<Pair1> q = new LinkedList<>();
        q.add(new Pair1(root, 1));

        while (!q.isEmpty()) {
            Pair1 curr = q.remove();
            Node node = curr.node;
            int depth = curr.depth;

            if (node.left == null && node.right == null)
                return depth;

            if (node.left != null)
                q.add(new Pair1(node.left, depth + 1));

            if (node.right != null)
                q.add(new Pair1(node.right, depth + 1));
        }
        return 0;
    }

    // PROBLEM 3
    public static int rottenOranges(int[][] grid) {
        int m = grid.length, n = grid[0].length, fresh = 0, minutes = 0;
        Queue<int[]> q = new LinkedList<>();

        // Add all initially rotten oranges and count fresh ones
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2)
                    q.add(new int[] { i, j });

                else if (grid[i][j] == 1)
                    fresh++;
            }
        }

        int[] dr = { -1, 1, 0, 0 }; // Up, down, left, right
        int[] dc = { 0, 0, -1, 1 }; // Same

        while (!q.isEmpty() && fresh > 0) {
            int size = q.size(); // Snapshot current minute's batch so newly rotten oranges wait for the next
                                 // minute
            minutes++;

            for (int i = 0; i < size; i++) {
                int[] curr = q.remove();
                int r = curr[0];
                int c = curr[1];

                for (int k = 0; k < 4; k++) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    // Check bounds and if neighbor is a fresh orange
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2; // Mark as rotten
                        fresh--;
                        q.add(new int[] { nr, nc });
                    }
                }
            }
        }
        // Return total minutes or -1 if unreachable fresh oranges remain
        return fresh == 0 ? minutes : -1;
    }

    // PROBLEM 4
    static int[] dr = { -1, -1, -1, 0, 0, 1, 1, 1 };
    static int[] dc = { -1, 0, 1, -1, 1, -1, 0, 1 };

    public static int largestRegion(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length, maxArea = 0;
        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1 && !vis[i][j]) { // Start DFS only if it's a 1 and NOT visited yet
                    int area = dfs(matrix, vis, i, j, m, n);
                    maxArea = Math.max(area, maxArea);
                }
            }
        }
        return maxArea;
    }

    public static int dfs(int[][] matrix, boolean[][] vis, int r, int c, int m, int n) {
        // Base case: out of bounds, is a 0, or already visited
        if (r < 0 || r >= m || c < 0 || c >= n || matrix[r][c] == 0 || vis[r][c])
            return 0;

        vis[r][c] = true; // Mark curr cell as visited
        int count = 1; // count the curr cell

        // Check all 8 neighbors
        for (int k = 0; k < 8; k++) {
            int nr = r + dr[k];
            int nc = c + dc[k];
            count += dfs(matrix, vis, nr, nc, m, n);
        }
        return count;
    }

    // PROBLEM 5
    public static int Wordladder(String beginword, String endword, ArrayList<String> words) {
        // Put all dictionary words in a HashSet for instant O(1) lookup
        HashSet<String> set = new HashSet<>(words);
        Queue<String> q = new LinkedList<>();

        if (!set.contains(endword)) // target not exists in dictionary
            return 0;

        q.add(beginword);
        int steps = 1; // beginWord counts as word#1

        while (!q.isEmpty()) {
            int size = q.size(); // Snapshot: only process words at the current wave/level

            for (int i = 0; i < size; i++) { // Try changing each letter position
                String word = q.remove();
                char[] arr = word.toCharArray();

                for (int j = 0; j < arr.length; j++) { // Try replacing it with 'a' to 'z'
                    char original = arr[j];

                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == original)
                            continue;
                        arr[j] = ch;
                        String nextword = new String(arr);

                        if (nextword.equals(endword)) // Reached the target!
                            return steps + 1;
                        
                        // If it's exists in dictionary, add to queue and remove from set
                        if (set.contains(nextword)) { 
                            q.add(nextword);
                            set.remove(nextword); // mark visited
                        }
                    }
                    arr[j] = original; // restore original letter before next position
                }
            }
            steps++; // 1 full wave finished = 1 step taken
        }
        return 0; // No transformation sequence exists
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        int V = 10;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);

        Node root = new Node(1);
        root.left = new Node(8);
        root.right = new Node(2);
        root.left.left = new Node(6);
        root.left.right = new Node(5);
        root.right.left = new Node(9);

        int[][] matrix = { { 0, 0, 1, 1, 0 },
                { 0, 0, 1, 1, 0 },
                { 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 1 } };
        
        List<String> words = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        String beginword = "hit", endword = "cog";
        System.out.println(Wordladder(beginword, endword, words));
    }
}

import java.util.*;
public class practice {
    static class Edge{
        int src, dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }
    
    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));

        graph[6].add(new Edge(6, 5));
    }

    public static void bfs(ArrayList<Edge>[] graph){
        boolean[] vis = new boolean[graph.length];
        for(int i=0; i<graph.length; i++){
            if(!vis[i])
                bfsUtil(graph, vis, i);
        }
    }

    public static void bfsUtil(ArrayList<Edge>[] graph, boolean[] vis, int src){
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        while(!q.isEmpty()){
            int curr = q.remove();
            if(!vis[curr]){
                System.out.print(curr+" ");
                vis[curr] = true;
            }

            for(int i=0; i<graph[curr].size(); i++){
                Edge e = graph[curr].get(i);
                if(!vis[e.dest])
                    q.add(e.dest);
            }
        }
    }

    public static void dfs(ArrayList<Edge>[] graph){
        boolean[] vis = new boolean[graph.length];
        for(int i=0; i<graph.length; i++){
            if(!vis[i])
                dfsUtil(graph, i, vis);
        }
    }

    public static void dfsUtil(ArrayList<Edge>[] graph, int curr, boolean[] vis){
        System.out.print(curr+" ");
        vis[curr] = true;

        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if(!vis[e.dest])
                dfsUtil(graph, e.dest, vis);
        }
    }

    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest){
        boolean[] vis = new boolean[graph.length];
        if(src == dest)
            return true;

        vis[src] = true;

        for(int i=0; i<graph[src].size(); i++){
            Edge e = graph[src].get(i);
            if(!vis[e.dest] && hasPath(graph, e.dest, dest))
                return true;
        }
        return false;
    }

    public static boolean isCycle(ArrayList<Edge>[] graph){
        boolean[] vis = new boolean[graph.length];
        for(int i=0; i<graph.length; i++){
            if(!vis[i] && isCycleUtil(graph, vis, i, -1))
                return true;
        }
        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge>[] graph, boolean[] vis, int curr, int par){
        vis[curr] = true;

        for(int i=0; i<graph[curr].size(); i++){
            Edge e = graph[curr].get(i);

            if(!vis[e.dest] && isCycleUtil(graph, vis, e.dest, curr))
                return true;

            else if(e.dest != par)
                return true;
        }
        return false;
    }

    public static boolean isbipartite(ArrayList<Edge>[] graph){
        int[] col = new int[graph.length];
        Arrays.fill(col, -1);

        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<graph.length; i++){
            if(col[i] == -1){
                q.add(col[i]);
                col[i] = 0;
            }
            while(!q.isEmpty()){
                int curr = q.remove();

                for(int j=0; j<graph[curr].size(); j++){
                    Edge e = graph[curr].get(i);

                    if(col[e.dest] == -1){
                        int nxtcol = (col[curr] == 0) ? 1 : 0;
                        col[e.dest] = nxtcol;
                        q.add(e.dest);
                    }

                    else if(col[e.dest] == col[curr])
                        return false;
                }
            }
        }
        return true;
    }
    
    @SuppressWarnings("unchecked")
    public static void main(String[] args){
        int V = 7;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);
        System.out.println(isbipartite(graph));
    }
}

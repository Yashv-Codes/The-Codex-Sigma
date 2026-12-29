import java.util.*;
public class practice {
    static class Edge{
        int src, dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }
    
    public static void bfs(ArrayList<Edge>[] graph, boolean[] vis){
        boolean[] vis = new boolean[graph.length];
        for(int i=0; i<graph.length; i++){
            if(!vis[i])
                bfsUtil(graph);
        }
    }

    public static void bfsUtil(ArrayList<Edge>[] graph){
        boolean[] vis = new boolean[graph.length];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);

        for(int i=0)
    }
}

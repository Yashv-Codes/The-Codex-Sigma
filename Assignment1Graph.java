import java.util.*;

public class Assignment1Graph {
    static class Edge{
        int src, dest;

        public Edge(int s, int d){
            this.src = s;
            this.dest = d;
        }
    }

    static class Pair{
        int node, parent;

        public Pair(int n, int p){
            this.node = n;
            this.parent = p;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph){
        for(int i=0; i<graph.length; i++){
            graph[i] = new ArrayList<>();
        }

        graph[]
    }
}

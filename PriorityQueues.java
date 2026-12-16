import java.util.*;
public class PriorityQueues {
    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.add(4);
        pq.add(2);
        pq.add(7);
        pq.add(1);
        while(!pq.isEmpty()){
            System.out.println(pq.remove());
        }
    }
}

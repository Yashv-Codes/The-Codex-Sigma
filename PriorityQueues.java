import java.util.*;
public class PriorityQueues {
    static class Student implements Comparable<Student>{}

    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        while(!pq.isEmpty()){
            System.out.println(pq.remove());
        }
    }
}

import java.util.*;
public class PriorityQueues {
    static class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2){
            return 
        }
    }

    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        while(!pq.isEmpty()){
            System.out.println(pq.remove());
        }
    }
}

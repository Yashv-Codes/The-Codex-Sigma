import java.util.*;
public class Heaps {
    static class Student implements Comparable<Student>{
        String name;
        int rank;

        public Student(String name, int rank){
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2){
            return this.rank - s2.rank;
        }
    }

    static class Heap{
        ArrayList<Integer> arr = new ArrayList<>();
        public void add(int data){
            arr.add(data); // add at last idx
        
            int x = arr.size() - 1; // child's idx
            int par = (x - 1) / 2;

            while(arr.get(x) < arr.get(par)){ // O(logn)
                // swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                // update pointers
                x = par;
                par = (x-1) / 2;
            }
        }
        // min element
        public int peek(){
            return arr.get(0);
        }

        
    }

    public static void main(String[] args){
        PriorityQueue<Student> pq = new PriorityQueue<>();
        
        pq.add(new Student("A", 4));
        pq.add(new Student("B", 5));
        pq.add(new Student("C", 2));
        pq.add(new Student("D", 12));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().name +" -> "+ pq.peek().rank);
            pq.remove();
        }
    }
}

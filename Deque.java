import java.util.*;
public class DEQUE{
    static class Stack{
        static Deque<Integer> dq = new LinkedList<>();

        public static void push(int data){
            dq.addLast(data);
        }

        public static int pop(){
            return dq.removeLast();
        }

        public static int peek(){
            return dq.getLast();
        }
    }

    static class Queue{
        static Deque<Integer> dq = new LinkedList<>();
        public static void add(int data){
            dq.addLast(data);
        }

        public static int remove(){
            return dq.removeFirst();
        }

        public static int peek(){
            return dq.getFirst();
        }
    }

    public static void main(String[] args){
        Queue.add(1);
        Queue.add(2);
        Queue.add(3);
        System.out.println(Queue.remove());
        System.out.println(Queue.remove());
        System.out.println(Queue.remove());
    }
}

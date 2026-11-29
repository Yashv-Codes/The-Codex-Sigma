import java.util.*;
public class DEQUE{
    static class Stack{
        static Deque<Integer> dq = new LinkedList<>();

        public static void push(int data){
            dq.addLast(data);
        }

        public static push remove(){
            return dq.removeLast();
        }

        public static int peek(){
            return dq.getLast();
        }
    }

    public static 
}

import java.util.*;
public class DEQUE{
    static class Stack{
        static Deque<Integer> dq = new LinkedList<>();

        public static void add(int data){
            dq.addLast(data);
        }

        public static int remove(){
            return dq.removeLast();
        }
    }
}

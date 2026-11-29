import java.util.*;
public class DEQUE{
    static class Stack{
        Deque<Integer> dq = new LinkedList<>();

        public static void add(int data){
            dq.addLast(data);
        }
    }
}

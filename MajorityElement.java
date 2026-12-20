import java.util.*;
public class MajorityElement {
    public static void main(String[] args){
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] arr = {1, 3, 2, 5, 1, 3, 1, 5, 1};

        for(int i=0; i<arr.length; i++){
            int num = arr[i];
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Integer key : map.keySet()) {
            if(map.get(key) > arr.length / 3)
                System.out.println(key);
        }
    }
}

import java.util.*;
public class CountDistinctElements {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        int[] nums = {4, 3, 2, 3, 4, 7, 9};
        
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        
        System.out.println("ans = "+set.size());
    }
}

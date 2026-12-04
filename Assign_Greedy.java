//import java.util.*;
public class Assign_Greedy {
    public static int balancePartition(String str){
        int balance = 0;
        int ans = 0;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);

            if(ch == 'L')
                balance++;
            else
                balance--;

            if(balance == 0)
                ans++;
        }
        return ans;
    }

    public static int KthLargestOdd(int L, int R, int k){
        if(k <= 0)
            return 0; 

        int count = 0;
        for(int i=R; i>=L; i--){
            if(i % 2 != 0)
                count++;
            
            if(count == k)
                return i;
        }
        //return 0; // not exists in range

        // Optimized version
        int largestOdd = (R % 2 != 0)? R : R - 1;
        int ans = largestOdd - 2 * (k - 1);
        if(ans < L)
            return 0; // not in range
        return ans;
    }

    public static void main(String[] args){
        // String str = "LRRRRLLRLLRL";
        // System.out.println("Max balance partition = "+balancePartition(str));
        System.out.println("Kth Largest odd no = "+KthLargestOdd(-10, -4, 2));
    }
}

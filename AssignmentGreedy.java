import java.util.*;
public class AssignmentGreedy {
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

        // OPTIMIZED
        int largestOdd = (R % 2 != 0)? R : R - 1;
        int ans = largestOdd - 2 * (k - 1); 
        if(ans < L)
            return 0; // not in range
        return ans;
    }

    public static String lexicoSmallestStr(int n, int k){
        char[] boxes = new char[n];
        Arrays.fill(boxes, 'a');

        // We already spent 'n' points (1 per box)
        int extrapoints = k - n;
        
        // Walk from the RIGHTMOST box to the LEFTMOST box
        for(int i=n-1; i>=0 && extrapoints > 0; i--){

            // Each box already has 1 ('a'), so it can hold at most 25 MORE points (to reach 26 = 'z')
            int dumpHere = Math.min(25, extrapoints);
            boxes[i] += dumpHere;

            // leftover points
            extrapoints -= dumpHere;
        }
        return new String(boxes);
    }

    public static int buyAndsell(int[] prices){
        if(prices.length <= 1)
            return 0;

        int buyprice = prices[0];
        int maxprofit = 0;

        for(int i=1; i<prices.length; i++){
            if(buyprice < prices[i]){
                int profit = prices[i] - buyprice;
                maxprofit = Math.max(profit , maxprofit);
            }
            else
                buyprice = prices[i];
        }
        return maxprofit;
    }

    public static void main(String[] args){
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("Max profit = "+buyAndsell(prices));
    }
}

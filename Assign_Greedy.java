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

    public static int KthLargestOdd(i)

    public static void main(String[] args){
        String str = "LRRRRLLRLLRL";
        System.out.println("Max balance partition = "+balancePartition(str));
    }
}

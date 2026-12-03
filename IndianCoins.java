import java.util.*;
public class IndianCoins {
    public static void main(String[] args){
        Integer coins[] = {1, 2, 5, 10, 20, 50, 100, 500, 2000};
        int amt = 456;
        int countOfcoins = 0;

        // Desc order
        Arrays.sort(coins, Comparator.reverseOrder());

        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<coins.length; i++){
            if(coins[i] <= amt){
                while(coins[i] <= amt){
                    countOfcoins++;
                    ans.add(coins[i]);
                    amt -= coins[i];
                }
            }
        }
        System.out.println("Total min coin/note used = "+countOfcoins);
        for(int i=0; i<ans.size(); i++){
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();
    }
}

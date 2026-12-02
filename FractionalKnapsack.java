import java.util.*;
public class FractionalKnapsack {
    public static void main(String[] args){
        int[] val = {60, 100, 120};
        int[] wt = {10, 20, 30};
        int W = 50;
        int n = val.length;

        // Store in 2D Array
        double[][] ratio = new double[n][2];
        for(int i=0; i<n; i++){
            ratio[i][0] = i; // Original idx
            ratio[i][1] = (double)val[i] / wt[i];
        }

        // Ascending order
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));
        int Capacity = W;
        double totalval = 0.0;

        // Backwards loop
        for(int i=n-1; i>=0; i--){
            int idx = (int)ratio[i][0]; // get org idx of this item
            if(Capacity >= wt[idx]){
                totalval += val[idx]; // take full item
                Capacity -= wt[idx];
            }
            else{
                // Fractional weight
                totalval += (ratio[i][1] * Capacity);
                Capacity = 0;
                break; // Bag full
            }
        }
        System.out.println("Total val = "+totalval);
    }
}

import java.util.*;
public class ChocolaProblem {
    public static int minCutCost(Integer[] costVer, Integer[] costHor){
        // Sort in Desc order
        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());

        int h = 0, v = 0; // pointers
        int hp = 1, vp = 1; // pieces
        int cost = 0;

        while(h < costHor.length && v < costVer.length){
            // Horizontal cut cost
            if(costVer[v] <= costHor[h]){
                cost += (costHor[h] * vp);
                hp++;
                h++;
            }
            // Vertical cut cost
            else{
                cost += (costVer[v] * hp);
                vp++;
                v++;
            }
        }

        // Leftover Cuts
        while(h < costHor.length){
            cost += (costHor[h] * vp);
            hp++;
            h++;
        }

        while(v < costVer.length){
            cost += (costVer[v] * hp);
            vp++;
            v++;
        }
        return cost;
    }

    public static void main(String[] args){
        Integer[] costVer = {2, 1, 3, 1, 4};
        Integer[] costHor = {4, 1, 2};
        System.out.println("Min cost of cuts = "+minCutCost(costVer, costHor));
    }
}

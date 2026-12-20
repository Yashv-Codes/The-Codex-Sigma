import java.util.*;
public class Union_Intersection {
    public static void main(String[] args){
        int[] arr1 = {7, 3, 9};
        int[] arr2 = {6, 3, 9, 2, 9, 4};

        // Union
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr1.length; i++){
            set.add(arr1[i]);
        }

        for(int j=0; j<arr2.length; j++){
            set.add(arr2[j]);
        }

        System.out.println("Union = "+set.size());

        // Intersection
        set.clear();
        for(int i=0; i<arr1.length; i++){
            set.add(arr1[i]);
        }
        
        int freq = 0;
        for(int j=0; j<arr2.length; j++){
            if(set.contains(arr2[j])){
                freq++;
                set.remove(arr2[j]);
            }
        }

        System.out.println("Intersection = "+freq);
    }
}

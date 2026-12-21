import java.util.*;
public class SubarraySumEqualsK {
    public static int subarraySum(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>(); // sum -> count

        // Crucial base case: prefix sum 0 has occurred once (empty subarray)
        map.put(0, 1);

        int sum = 0;
        int ans = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j]; // current prefix sum

            if (map.containsKey(sum - k)) {
                ans += map.get(sum - k);
            }

            // Record the current prefix sum in the map
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {10, 2, -2, -20, 10};
        int k = -10;
        System.out.println(subarraySum(arr, k)); // Prints: 3
    }
}

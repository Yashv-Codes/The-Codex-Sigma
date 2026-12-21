import java.util.HashMap;

public class LargestSubarrayZeroSum {
    public static int maxLen(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>(); // sum -> first index

        int sum = 0;
        int len = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];

            if (sum == 0) {
                // Subarray from index 0 to j itself sums to 0
                len = j + 1;
            } else if (map.containsKey(sum)) {
                // Same sum seen before! Subarray between (firstIdx + 1) and j sums to 0
                len = Math.max(len, j - map.get(sum));
            } else {
                // First time seeing this sum -> save it
                map.put(sum, j);
            }
        }

        return len;
    }

    public static void main(String[] args) {
        int[] arr = {15, -2, 2, -8, 1, 7, 10, 23};
        System.out.println(maxLen(arr)); // Prints: 5
    }
}

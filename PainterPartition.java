// TRIGGER: Minimize the max time/sum across K contiguous boards
// PATTERN: Binary Search [max ... sum] + Greedy Board-Painting

public class PainterPartition {
    public static boolean isPossible(int[] arr, int n, int k, int maxAllowedtime){
        int painter = 1, time = 0;
        for(int i=0; i<n; i++){
            if(time + arr[i] <= maxAllowedtime) // current painter can paint in maxAllowedtime
                time += arr[i]; // yes -> give him the board

            else{ // current painter exceeds time limit
                painter++; 
                time = arr[i]; // new time for new painter
            }
        }
        return painter <= k;
    }
    public static int minTimetoPaint(int[] arr, int n, int k){
        int sum = 0, max = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            sum += arr[i];
            max = Math.max(arr[i], max);
        }

        int st = max, end = sum, ans = -1;
        while(st <= end){
            int mid = st + (end - st) / 2;
            if(isPossible(arr, n, k, mid)){
                ans = mid; // maxAllowedtime
                end = mid - 1; // left -> b/c have to find min time
            }
            else
                st = mid + 1; // right
        }
        return ans; // Min time to paint
    }

    public static void main(String[] args){
        int[] arr = {40, 30, 10, 20};
        System.out.println("Min time to paint all boards = "+minTimetoPaint(arr, arr.length, 3));
    }
}

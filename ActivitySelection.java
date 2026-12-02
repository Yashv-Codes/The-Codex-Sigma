import java.util.*;

public class ActivitySelection {

    public static void maxActivities(int[] start, int[] end) {
        int n = start.length;

        // 1. Store [originalIndex, startTime, endTime] in a 2D array
        int[][] activities = new int[n][3];
        for (int i = 0; i < n; i++) {
            activities[i][0] = i;        // original index
            activities[i][1] = start[i]; // start time
            activities[i][2] = end[i];   // end time
        }

        // 2. Sort rows by end time (column 2) ascending
        Arrays.sort(activities, new Comparator<int[]>() {
            public int compare(int[] a, int[] b) {
                return a[2] - b[2];
            }
        });

        // 3. Always pick the first activity (earliest end time)
        ArrayList<Integer> ans = new ArrayList<>();
        int maxAct = 1;
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];

        // 4. Pick next activity whose start time >= lastEnd
        for (int i = 1; i < n; i++) {
            if (activities[i][1] >= lastEnd) {
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("Max Activities = " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Unsorted end times example
        int[] start = {5, 1, 3, 0, 8, 5};
        int[] end   = {9, 2, 4, 6, 9, 7};

        maxActivities(start, end);
        // Output:
        // Max Activities = 4
        // A1 A2 A5 A4
    }
}

import java.util.*;
public class Assign_Queue {
    static class Job{
        char id;
        int deadline;
        int profit;

        public Job(char id, int deadline, int profit){
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }
    public static void generateBinary(int n){ // T.C. = O(n)
        Queue<String> q = new LinkedList<>();
        q.add("1");

        for(int i=1; i<=n; i++){
            String curr = q.remove();
            System.out.println(curr);

            q.add(curr + "0");
            q.add(curr + "1");
        }
    }

    public static int getMin(Queue<Integer> q1, Queue<Integer> q2){
        if(q1.isEmpty())
            return q2.remove();

        if(q2.isEmpty())
            return q1.remove();

        if(q1.peek() <= q2.peek())
            return q1.remove();
        else  
            return q2.remove();
    }

    public static int MinimumCost(int[] ropes){ // T.C. = O(nlogn)
        if(ropes.length <= 1)
            return 0; 
        
        // Sort for min values
        Arrays.sort(ropes);

        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        for(int i=0; i<ropes.length; i++){
            q1.add(ropes[i]);
        }
        
        int totalcost = 0;
        // Merge the two smallest ropes until only 1 rope remains
        while(q1.size() + q2.size() > 1){
            int first = getMin(q1, q2);
            int second = getMin(q1, q2);
            
            int merge = first + second;
            totalcost += merge;
            q2.add(merge);
        }
        return totalcost;
    }

    public static void jobSequencing(Job[] jobs){
        // Sort jobs in descending order of profit (highest profit first)
        Arrays.sort(jobs, new Comparator<Job>(){
            public int compare(Job a, Job b){
                return b.profit - a.profit;
            }
        });
        
        // Find the maximum deadline to size our slots 
        int maxdeadline = 0;
        for(int i=0; i<jobs.length; i++){
           maxdeadline = Math.max(maxdeadline, jobs[i].deadline);
        }

        // Create slots array (index 1 to maxDeadline)
        char[] slots = new char[maxdeadline+1];
        for(int i=0; i<slots.length; i++){
            slots[i] = '-';
        }
        int countJobs = 0;
        int totalprofit = 0;

        // Pick highest-profit jobs first
        for(int i=0; i<jobs.length; i++){
            Job curr = jobs[i]; // curr works as obj of class Job
            for(int j=curr.deadline; j>=1; j--){
                if(slots[j] == '-'){
                    slots[j] = curr.id;
                    countJobs++;
                    totalprofit += curr.profit;
                    break;
                }
            }
        }
        System.out.println("Jobs completed = "+countJobs);
        System.out.println("Max profit = "+totalprofit);
        for(int i=1; i<slots.length; i++){
            System.out.println(slots[i]);
        }
    }

    public static void reverseFirstK(Queue<Integer> q, int k){
        if(k <= 0 || k > q.size())
            return;

        Stack<Integer> s = new Stack<>();
        for(int i=0; i<k; i++){
            s.push(q.remove());
        }

        while(!s.isEmpty()){
            q.add(s.pop());
        }

        for(int i=0; i<q.size()-k; i++){
            q.add(q.remove());
        }
    }

    public static int[] maxSlidingWindow(int[] arr, int k){
        if(arr.length == 0 || k <= 0 || k > arr.length)
            return new int[0];

        int n = arr.length;
        int[] ans = new int[n-k+1];
        int max = 0;

        for(int i=0; i<=n-k; i++){ // At i = n-k , the j will have last valid window of k size
            for(int j=i; j<i+k; j++){
                max = Math.max(max, arr[j]);
            }
            ans[i] = max; // store value in ans of all k size windows
        }
        return Arrays.toString(ans);
    }
    
    public static void main(String[] args){
        // int[] ropes = {4, 6, 2, 3};
        // System.out.println(MinimumCost(ropes));
        // Job[] jobs = { new Job('A', 2, 100),
        //                new Job('B', 1, 50),
        //                new Job('C', 2, 20)};
        // jobSequencing(jobs);
        // Queue<Integer> q = new LinkedList<>();
        // q.add(10);
        // q.add(20);
        // q.add(30);
        // q.add(40);
        // q.add(50);
        // reverseFirstK(q,3);
        // while(!q.isEmpty()){
        //     System.out.print(q.remove()+" ");
        // }
        // System.out.println();
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        maxSlidingWindow(arr, 3);
        System.out.println(Arrays.toString(ans));
    }
}
    



//https://www.geeksforgeeks.org/dsa/find-minimum-time-to-finish-all-jobs-with-given-constraints/
//i am gonna use backtracking
//and to my suprise i got this in first try
//read the question if you wanna know what this is

public class rough {
    static int min=Integer.MAX_VALUE;
    public static void main(String[] args) {
        int[] job={4, 5, 10};
        int k=2;
        int t=5; //t is the time required by the worker to finish a job
        solve(job,k,t,0,0); 
        System.out.println(min);
    }
    public static void solve(int[] job,int k,int t,int pos,int curr){
        //base case:
        //if we traversed all the jobs and assigned them to the workers
        if(pos==job.length && k==0){
            min=Math.min(min,curr);
            return;
        }
        if(pos==job.length || k==0){ //no jobs or workers present means return
            return;
        }
        if(curr>min){
            return; //not worth it
        }
        int cost=0;
        //we can continue to assign the task to a single worker or give them to another
        for(int i=pos;i<job.length;i++){
            int time=job[i]*t; //time taken by the worker to finish this job
            cost+=time;
            //okay we will push the remaining jobs to the other workers
            solve(job,k-1,t,i+1,Math.max(curr,cost));
            //what if i continue assign jobs to the same person
        }
    }
}

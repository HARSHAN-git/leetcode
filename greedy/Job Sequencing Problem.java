//https://www.geeksforgeeks.org/problems/job-sequencing-problem-1587115620/1
/*
Finally a worthy oponent,if you dont remeber this sum then please go through it
Its an important greedy + DSU problem

Points to implement
1.its kinda like DSU(disjoint set union)
2.use the higher slot first and move to its slot before
3.the max deadline will be the no of slots we need
*/
import java.util.*;
class Solution {
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        int mx=deadline[0]; //mx no of slots
        for(int i:deadline){
            if(i>mx){
                mx=i;
            }
        }
        int[] slots=new int[mx+1]; //3rd point (mx+1 because we wont be using ind 0)
        //lets set initial conditions such that they specify wheather they are occupied or not
        for (int i=0;i<=mx;i++) {
            slots[i]=i;
        }
        //let sort the jobs according to the highest profit first
        //this helps us in alocating the right job with the highest profit first
        int[][] jobs=new int[deadline.length][2];
        for(int i=0;i<deadline.length;i++){
            jobs[i][0]=deadline[i];
            jobs[i][1]=profit[i];
        }
        //for each row a,b 
        //sort by profits b[1],a[1] in decending order
        Arrays.sort(jobs,(a,b)->Integer.compare(b[1],a[1])); 

        //lets implement 2nd point(allocating jobs to the slots)
        int count = 0;
        int sum = 0;
        for(int i=0;i<deadline.length;i++){
            int whereto=find(slots,jobs[i][0]); //check for this deadline
            if(whereto!=0){ 
                count++;
                sum+=jobs[i][1]; 
                // Mark slot as occupied
                slots[whereto] = find(slots, whereto - 1);
                //this line says that for example slot 4 is taken but slot 3 is free
            }
        }
        
        //lets create the resultant array
        ArrayList<Integer> lst=new ArrayList<>();
        lst.add(count);
        lst.add(sum);
        return lst;
    } 
    //this fun implements point 1(DSU)
    public int find(int[] slot,int deadline){
        //base condition
        if(deadline==0){
            return 0;   //doesnt have any slots
        }
        if(slot[deadline]==deadline){
            return deadline; //we have a slot for this job
        }
        //dont forget to update the parent
        return slot[deadline]=find(slot,slot[deadline]); //look for the lesser slot
    }
}
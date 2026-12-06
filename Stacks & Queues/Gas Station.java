//https://www.geeksforgeeks.org/problems/circular-tour-1587115620/1
//its a logic to eliminate the unnecessary candidates
//keep track of the expenses(total) and if we get a negetive tank then
//rule out the possiblity of the candidates up to i
/*
eg:gas[] = [4, 5, 7, 4], cost[]= [6, 6, 3, 5]
i=0) diff=gas[0]-cost[0]=4-6=-2; total=0+(-2)=-2; tank=diff=-2
so, tank=0 ,start=i+1=1 (anything below 0 is not the candidate)

i=1) diff=-1; total=-3; tank=-1;
so, tank=0 ,start=2

i=2) diff=4; total=1; tank=4;
so, tank=0 ,start=2 (remains unchanged)

i=3) diff=-1; total=0; tank=3; (in different prespective (8-5=3))
so, tank=3 ,start=2 (remains unchanged)

so 2 is the candidate
*/
class Solution {
    public int startStation(int[] gas, int[] cost) {
        int total=0;
        int tank=0;
        int start=0;
        for(int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            total+=diff;
            tank += diff;
            if(tank < 0) {
                start=i+1;
                tank=0;
            }
        }
        return (total>=0) ? start : -1;
    }
}
//brute force using backtracking -failed
// class Solution {
//     public int startStation(int[] gas, int[] cost) {
//         //lets try to start our jorney in each index
//         for(int i=0;i<gas.length;i++){
//             if(journey(gas,cost,(i+1)%gas.length,gas[i]-cost[i],1)){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public boolean journey(int[] gas,int[] cost,int pos,int tank,int traveled){
//         //if gas runs out then return false,even if it traveled around
//         //so this condition should be checked first
//         if(tank<0){
//             return false;
//         }
//         if(traveled==gas.length){ //if we did a circular tour
//             return true;
//         }
//         //check if its possible to go the next station from the given gas
//         //gas needed to get to the next statation -> cost[pos]
//         //given gas -> gas[pos]
//         //the pos should be update accordingly for ciruclar traversal
//         return journey(gas,cost,(pos+1)%gas.length,
//                       tank+gas[pos]-cost[pos],traveled+1);
//     }
// }
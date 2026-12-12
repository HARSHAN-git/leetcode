//https://www.geeksforgeeks.org/problems/min-cut-square3303/1
/*(i am honestly supprised that i could understand this question ,but now it seems easy)
Observations:
These are the important observations:
- Greedy fails because choosing the largest available square doesn't guarantee the optimal answer.
- We represent the rectangle using a heights[] array.
- We always start placing squares at the leftmost position having the minimum height.
- We explore different square sizes.
- We backtrack after every placement.
- Memoization prevents us from solving previously encountered states again.
That's the entire foundation of this approach.

This is the hardest question i have encountered till now 
we can never simulate this code for higher dimentions 
so its better to understand the approach rather than simulating it
(imagine a 2 x 3 rectange and apply the logic ,answer=3)

This question is the backtracking final boss which utilizes a weapon called memoization
we use base -14 encoding cause the constraints are 0 to 14

greedy approach fails:
So simply picking the largest square doesn't guarantee the minimum

We use a technique called Skyline DP with Memoization:
8 × 5 rectangle 

so first we will explore placing all 1x1 squares in the rectangle until 
we try out every posibilitity of placing different sized squares, and 
here the memoization is the god in helping us that what 
a current state would give if we tried exploring again

1. Start at the leftmost position that hasn't been filled.
2. Try placing a 1×1 square.
3. Recursively explore every possible arrangement from that resulting state.
4. Backtrack.
5. Try placing a 2×2 square.
6. Again, recursively explore every possible arrangement.
7. Continue for all valid square sizes.
*/
class Solution {
    //we need a hashmap to store the states(key) and 
    //the min squares required(value)
    HashMap<Long,Integer> hm=new HashMap<>(); //we use base-14 encoding for key
    //to remember diff states after placing squares of diff dimentions 
    
    int H,W; //acts as the rectangle hight to compare with
    public int minCut(int a, int b) {
        //we need to set the smallest of (a,b) for W
        //to minimize the arr size and maximize the square size placement
        H=Math.max(a,b);
        W=Math.min(a,b);
        //lets create the heights array that is used to fit in squares and  simulate
        int[] heights=new int[W];
        return solve(heights);
    }
    public int solve(int[] h){
        //we gotta find the minheight(mh) and position(pos) for the square to be placed
        int mh=H; //lets initialize it as the maximum
        int pos=-1;
        for(int i=0;i<h.length;i++){
            if(h[i]<mh){
                mh=h[i]; //found the minimum height and its location
                pos=i;
            }
        }
        //if mh==H then we have reached the maximum size of square that we can place
        if(mh==H){
            return 0;
        }
        
        //lets record this state of filling such that it is not checked again
        Long key=0L;
        for(int heights:h){
            key=key*14+heights; //base 14 encoding according to the constraints
        }
        
        //if the state is already recorded(calculated) then return its min no of squares(ans)
        if(hm.containsKey(key)){
            return hm.get(key);
        }
        
        //since its a new state of filling lets explore our chances
        //okay now we know were to place the sqaure(pos)
        //we gotta find upto which width the sqaure can be placed without overlaping
        //we gotta find the maxsize either vertically(h) or horizontally(w)
        int ms=Math.min(H-mh,W-pos); //cool move we played here to find the remaining size
        
        //okay we can only utilize this size if the squares are the same occupying the area
        int limit=0;
        while(limit<ms && h[pos+limit]==mh){
            limit++;
        }
        int ans=Integer.MAX_VALUE; //we want the min no of squares possible
        //okay now lets start placing the squares with the least size first
        for(int size=1;size<=limit;size++){
            //place the curr size
            for(int i=pos;i<pos+size;i++){  //yeah each size can be placed within its own width right
                h[i]+=size; //changing smaller square into bigger ones
            }
            //+1 because for each recursion you place a square
            ans=Math.min(ans,1+solve(h)); //after placing the square recurse
            ////undo (backtrack-> what if we place a different square instaed of this)
            for(int i=pos;i<pos+size;i++){  
                h[i]-=size; //removing the square from there and restoring the old square placed there
            }
        }
        hm.put(key,ans);
        return ans;
    }
}
// guillotine partition fails: 
//cause we only split the rectangle into halfs and try to find the answer recursively
// We gotta use DP and geometry:
// -geometry says not every rectangle is a square but vise versa is true
// -rectangle is square if length==breath
// Your task:
// 1. Initialize a 2D DP array.
// 2. Set square rectangles to 1.
// 3. Try every horizontal cut.
// 4. Try every vertical cut.
// 5. Store the minimum.
// */
// class Solution {
//     public int minCut(int a, int b) {
//         //this dp stores the minimal sqares required for each dimention i x j
//         int[][] dp=new int[a+1][b+1]; //we start from 1 x 1 dimensions
//         //storing highest values
//         for(int[] row:dp){
//             Arrays.fill(row,a*b);
//         }
//         //lets calculate the squares for each dimension 
//         //lets start from 1 x 1
//         for(int i=1;i<=a;i++){ // here '<=' cause we need the answer for a x b dimention 
//             for(int j=1;j<=b;j++){
//                 //if its a square then the min no of squares for that dimension is 1
//                 if(i==j){
//                     dp[i][j]=1;
//                 }
//                 else{
//                     //lets try guillotine partition
//                     //try different horizontal cuts
//                     for(int h=1;h<i;h++){
//                         //after a cut we get two pices ->dp[h][j] , dp[i-h][j];
//                         dp[i][j]=Math.min(dp[i][j],dp[h][j]+dp[i-h][j]);
//                     }
//                     //try different vertical cuts
//                     for(int v=1;v<j;v++){
//                         dp[i][j]=Math.min(dp[i][j],dp[i][v]+dp[i][j-v]);
//                     }
//                     //we are checking the dp[i][j] for the min cause,we dont know
//                     //wheather the horizontal or vertical cut will give us the minimum squares
//                 }
//             }
//         }
        
//         //so for the given rectangle the no of squares required is
//         return dp[a][b];
//     }
// }
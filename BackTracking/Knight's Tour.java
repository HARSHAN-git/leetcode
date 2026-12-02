//https://www.geeksforgeeks.org/problems/the-knights-tour-problem/1
//since this question asks for a solution our backtrack function should return a boolean result      
import java.util.*;          
class Solution {
    //lets define the directions that the knight can move
    int[][] dir={
        //upper moves
        {-1,-2},{-2,-1},{-2,1},{-1,2},
        //lower moves
        {1,-2},{2,-1},{2,1},{1,2}
    };
    public ArrayList<ArrayList<Integer>> knightTour(int n) {
        //lets create a board
        int[][] board=new int[n][n];
        for (int[] row : board) { //cause its a 2D array
            Arrays.fill(row, -1);
        }
        ArrayList<ArrayList<Integer>> res=new ArrayList<ArrayList<Integer>>();
        if(!fun(board,n,0,0,0)){ //we should return a empty list if its not possible
            return res;
        }
        //lets store the board in a list to return it
        for(int i=0;i<n;i++){
            ArrayList<Integer> curr=new ArrayList<Integer>();
            for(int j=0;j<n;j++){
                curr.add(board[i][j]);
            }
            res.add(curr);
        }
        return res;
    }
    public boolean fun(int[][] board,int n,int r,int c,int order){
        //check if the curr position is valid
        if(r<0 || c<0 || r>=n || c>=n || board[r][c]!=-1){
            return false;
        }
        board[r][c]=order; //place the knight before checking the wining condition
        //this means the knight has visited every cell
        if(order==(n*n)-1){
            return true;
        }
        for(int[] d:dir){
            int nr=r+d[0];
            int nc=c+d[1];
            if(fun(board,n,nr,nc,order+1)){
                return true;
            }
        }
        board[r][c]=-1; //undo
        return false;
    }
}
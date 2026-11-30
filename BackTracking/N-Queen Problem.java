//https://www.geeksforgeeks.org/problems/n-queen-problem0315/1
/*
the queen of bactracking is here
*/
import java.util.*;
class Solution {
    public ArrayList<ArrayList<Integer>> nQueen(int n) {
        ArrayList<ArrayList<Integer>> res=new ArrayList<ArrayList<Integer>>();
        //lets create a board first ig,since they didnt give one
        boolean[][] board=new boolean[n][n];
        nqueens(0,board,res,new ArrayList<Integer>()); //(board,queensplaced,no of possible ways)
        return res;
    }
    //function to check if a queen can be placed in that cell
    public boolean ifpossible(boolean[][] board,int r,int c){
        //since the rows below dont have any queens placed yet
        //we have to only check the row above 
        //1.check upper left diagonal
        int i=r,j=c;
        int n=board.length;
        while(i>=0 && i<n && j>=0 && j<n){
            if(board[i][j]){ //if queen present
                return false;
            }
            i--;
            j--;
        }
        //2.check upper right diagonal
        //reset pointers first
        i=r;
        j=c;
        while(i>=0 && i<n && j>=0 && j<n){
            if(board[i][j]){ 
                return false;
            }
            i--;
            j++;
        }
        //3.check vertically above
        i=r;
        j=c;
        while(i>=0 && i<n && j>=0 && j<n){
            if(board[i][j]){ 
                return false;
            }
            i--;
        }
        return true;
    }
    //main bactracking function
    public void nqueens(int starti,boolean[][] board,ArrayList<ArrayList<Integer>> res,ArrayList<Integer> curr){
        if(curr.size()==board.length){
            res.add(new ArrayList<Integer>(curr));
            return;
        }
        int n=board.length;
        //lets place the queens in every possible cell
        int r=starti;
        for(int c=0;c<n;c++){
            if(ifpossible(board,r,c)){
                board[r][c]=true;
                curr.add(c+1);
                nqueens(r+1,board,res,curr);
                //undo
                curr.remove(curr.size()-1);
                board[r][c]=false;
            }
        }
    }
}
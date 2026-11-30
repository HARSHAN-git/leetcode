//https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1
/*
well well if it isnt the classic backtracking problem
damn i did it in first try
*/
import java.util.*;
class Solution {
    int[][] dir={
        {1,0},
        {0,1},
        {-1,0},
        {0,-1}
    };
    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> res=new ArrayList<>();
        //one edge case
        if(maze[0][0] == 0){
            return res;
        }
        StringBuilder sb=new StringBuilder();
        boolean[][] visited=new boolean[maze.length][maze[0].length]; //its sqaure matrix so u can just pass the same length as row
        dfs(maze,res,sb,0,0,visited);
        Collections.sort(res); //they asked for lexicographically increasing order
        return res;
    }
    public void dfs(int[][] maze,ArrayList<String> res,StringBuilder sb,int r,int c,boolean[][] visited){
        if(r<0 || r>=maze.length || c<0 || c>=maze[0].length || maze[r][c]==0 || visited[r][c]){
            return;
        }
        if(r==maze.length-1 && c==maze[0].length-1){
            res.add(sb.toString());
            return;
        }
        visited[r][c]=true;
        for(int[] d:dir){
            if(d[0]==1){    //down
                sb.append("D");
                dfs(maze,res,sb,r+1,c,visited); //check this path
                sb.deleteCharAt(sb.length()-1); //undo
            }
            else if(d[1]==1){    //right
                sb.append("R");
                dfs(maze,res,sb,r,c+1,visited); //check this path
                sb.deleteCharAt(sb.length()-1); //undo
            }
            else if(d[0]==-1){    //up
                sb.append("U");
                dfs(maze,res,sb,r-1,c,visited); //check this path
                sb.deleteCharAt(sb.length()-1); //undo
            }
            else if(d[1]==-1){    //left
                sb.append("L");
                dfs(maze,res,sb,r,c-1,visited); //check this path
                sb.deleteCharAt(sb.length()-1); //undo
            }
        }
        visited[r][c]=false;
        return;
    }
}
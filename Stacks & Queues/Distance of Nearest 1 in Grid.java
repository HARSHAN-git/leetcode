//https://www.geeksforgeeks.org/problems/distance-of-nearest-cell-having-1-1587115620/1
//lets try using bfs because we need the shortest path
//not dfs not bfs, use multi source bfs where the end path travels to the source and marks its path distance
import java.util.*;
class Solution {
    int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] res=new int[n][m];
        //lets do bfs which is optimal
        //All the ones become starting points of the same BFS
        //which 1 reaches the 0 first becomes its shortest path
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    res[i][j]=0;
                    q.offer(new int[]{i,j});
                }
                else{ //lets say that the 0's initially dont have any paths
                    res[i][j]=-1;
                }
            }
        }
        //Multi-source BFS
        //this is truly phenomenal
        while(!q.isEmpty()){
            int[] curr=q.poll();
            int r=curr[0];
            int c=curr[1];
            for(int[] d:dir){
                int nr=r+d[0];
                int nc=c+d[1];
                if(nr<0 || nc<0 || nr>=grid.length || nc>=grid[0].length
                || res[nr][nc]!=-1){ //we go through only 0's to say that i am here as a 1
                    continue;
                }
                res[nr][nc]=res[r][c]+1;
                q.offer(new int[]{nr,nc});
            }
        }
        ArrayList<ArrayList<Integer>> ans=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> lst=new ArrayList<>();
            for(int j=0;j<m;j++){
                lst.add(res[i][j]);
            }
            ans.add(lst);
        }
        return ans;
    }
}
//dfs is a real slow poke you know
/*
class Solution {
    int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[][] res=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==0){
                    boolean[][] visited=new boolean[n][m];
                    res[i][j]=dfs(grid,visited,0,Integer.MAX_VALUE,i,j);
                }
            }
        }
        ArrayList<ArrayList<Integer>> ans=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> lst=new ArrayList<>();
            for(int j=0;j<m;j++){
                lst.add(res[i][j]);
            }
            ans.add(lst);
        }
        return ans;
    }
    public int dfs(int[][] grid,boolean[][] visited,
                    int distance,int min,int r,int c){
        if(distance>=min){
            return min;
        }
        if(r<0 || c<0 || r>=grid.length || c>=grid[0].length
        || visited[r][c]){
            return min;
        }
        if(grid[r][c]==1){
            return Math.min(min,distance);
        }
        visited[r][c]=true;
        for(int[] d:dir){
            int nr=r+d[0];
            int nc=c+d[1];
            min=dfs(grid,visited,distance+1,min,nr,nc);
        }
        visited[r][c]=false; //backtracking
        return min;
    }
}
*/




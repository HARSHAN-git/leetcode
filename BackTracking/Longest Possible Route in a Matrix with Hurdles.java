//https://www.geeksforgeeks.org/problems/longest-possible-route-in-a-matrix-with-hurdles/1
/*
okay lets use dfs and instead of finding and storing the path
lets find each paths length without storing them
*/
class Solution {
    int mx=-1; //if unreachable we should print -1 so we initialize it as -1    
    int[][] dir={
        {1,0},
        {0,1},
        {-1,0},
        {0,-1}
    };
    public int longestPath(int[][] mat, int xs, int ys, int xd, int yd) {
        boolean[][] visited=new boolean[mat.length][mat[0].length];
        dfs(mat,xs,ys,xd,yd,visited,0);
        return mx;
    }
    public void dfs(int[][] mat, int xs, int ys, int xd, int yd,boolean[][] visited,int curr){
        if(xs<0 || xs>=mat.length || ys<0 || ys>=mat[0].length || visited[xs][ys] || mat[xs][ys]==0){
            return;
        }
        if(xs==xd && ys==yd){
            mx=Math.max(mx,curr);
            return;
        }
        visited[xs][ys]=true;
        for(int[] d:dir){
            //we are using temporary next indices instead of chaning the source
            int nx=xs+d[0];
            int ny=ys+d[1];
            dfs(mat,nx,ny,xd,yd,visited,curr+1); //do the ading thing here
        }
        //we dont need to subtract the cost cause,if you are here means we didnt add it in the first place
        //we are undoing this path,not taking this in the first place
        visited[xs][ys]=false;
    }
}
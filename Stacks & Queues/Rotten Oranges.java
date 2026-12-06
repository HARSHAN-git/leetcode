//https://www.geeksforgeeks.org/problems/rotten-oranges2536/1
//the king of bfs is here
import java.util.*;
class Solution {
    public int orangesRot(int[][] mat) {
        int[][] dir={{0,1},{0,-1},{1,0},{-1,0}};
        int n=mat.length;
        int m=mat[0].length;
        Queue<int[]> q=new LinkedList<>();
        //lets count the no of fresh oranges so that we can verify
        //if all oranges are rotten at the end
        int fresh=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==1){
                    fresh++;
                }
                else if(mat[i][j]==2){
                    //lets add this rotten orage indx,which is our source to q
                    q.offer(new int[]{i,j});
                }
            }
        }
        if(fresh==0){
            return 0;
        }
        int counter=0; //lets increase this counter for each bfs level
        //if you dont add the fresh condition then it will traverse for each
        //rotten oranges even if there is no fresh fruits available
        while(!q.isEmpty() && fresh>0){ 
            int size=q.size();
            //for each level we increment the counter
            //no need for visited cause we make changes in actual mat
            counter++;
            for(int i=0;i<size;i++){
                int[] curr=q.poll();
                int r=curr[0];
                int c=curr[1];
                for(int[] d:dir){
                    int nr=r+d[0];
                    int nc=c+d[1];
                    if(nr<0 || nc<0 || nr>=n || nc>=m 
                    || mat[nr][nc]!=1){
                        continue;
                    }
                    if(mat[nr][nc]==1){
                        fresh--;
                        mat[nr][nc]=2;
                        q.offer(new int[]{nr,nc});
                    }
                }
            }
        }
        if(fresh!=0){
            return -1;
        }
        else{
            return counter;
        }
    }
}
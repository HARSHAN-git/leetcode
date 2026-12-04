//https://www.geeksforgeeks.org/dsa/find-paths-from-corner-cell-to-middle-cell-in-maze/
//if you know dfs ,this question is a breeze
//tip:instead of jumping by one value jump mat[r][c] steps for each direction
import java.util.*;
public class rough {
    static int[][] dir={
        {0,1},{1,0},{0,-1},{-1,0}
    };
    public static void main(String[] args) {
        int[][] mat = {
            { 3, 5, 4, 4, 7, 3, 4, 6, 3 },
            { 6, 7, 5, 6, 6, 2, 6, 6, 2 },
            { 3, 3, 4, 3, 2, 5, 4, 7, 2 },
            { 6, 5, 5, 1, 2, 3, 6, 5, 6 },
            { 3, 3, 4, 3, 0, 1, 4, 3, 4 },
            { 3, 5, 4, 3, 2, 2, 3, 3, 5 },
            { 3, 5, 4, 3, 2, 6, 4, 4, 3 },
            { 3, 5, 1, 3, 7, 5, 3, 6, 4 },
            { 6, 2, 4, 3, 4, 5, 4, 5, 1 }
        };
        boolean[][] visited=new boolean[mat.length][mat[0].length];
        List<int[]> res=new ArrayList<>();
        res.add(new int[]{0,0});
        if(solve(mat,0,0,res,visited)){
            for(int i=0;i<res.size();i++){
                int[] curr=res.get(i);
                System.out.print("["+curr[0]+","+curr[1]+"]");
                if(i!=res.size()-1){
                    System.out.print("->");
                }
            }
        }
        else{
            System.out.print("Not possible to reach the middle");
        }
    }
    public static boolean solve(int[][] mat,int r,int c,List<int[]> res,boolean[][] visited){
        //base case
        if(r==mat.length/2 && c==mat[0].length/2){
            return true;
        }
        if(r<0 || c<0 || r>=mat.length || c>=mat[0].length || visited[r][c]){
            return false;
        } 
        visited[r][c]=true;
        for(int[] d:dir){
            if(d[1]==1){ //right
                int nr=r;
                int nc=c;
                nc+=mat[r][c];
                res.add(new int[]{nr,nc}); /
                if(solve(mat,nr,nc,res,visited)){
                    return true;
                }
                res.remove(res.size()-1);//undo
            }
            if(d[1]==-1){ //left
                int nr=r;
                int nc=c;
                nc-=mat[r][c];
                res.add(new int[]{nr,nc});
                if(solve(mat,nr,nc,res,visited)){
                    return true;
                }
                res.remove(res.size()-1);//undo
            }
            if(d[0]==1){ //down
                int nr=r;
                int nc=c;
                nr+=mat[r][c];
                res.add(new int[]{nr,nc});
                if(solve(mat,nr,nc,res,visited)){
                    return true;
                }
                res.remove(res.size()-1);//undo
            }
            if(d[0]==-1){ //up
                int nr=r;
                int nc=c;
                nr-=mat[r][c];
                res.add(new int[]{nr,nc});
                if(solve(mat,nr,nc,res,visited)){
                    return true;
                }
                res.remove(res.size()-1);//undo
            }
        }
        visited[r][c]=false;
        return false;
    }
}

//hamiltonian-cycle is nothing but starting from the source and coming back to the source
import java.util.*;
public class rough {
    public static void main(String[] args) {
        int[][] adjMat = {
            {0, 1, 0, 1, 0},
            {1, 0, 1, 1, 1},
            {0, 1, 0, 0, 1},
            {1, 1, 0, 0, 1},
            {0, 1, 1, 1, 0}
        };

        int[] path = hamCycle(adjMat);

        if (path[0] == -1) {
            System.out.println("Solution does not Exist");
        } 
        else {
            for (int i = 0; i < path.length; i++) {
                System.out.print(path[i] + "->");
            }
            System.out.print(path[0]);
        }
    }
    public static int[] hamCycle(int[][] mat){
        int n=mat[0].length; //either way its a square matrix
        int[] path=new int[n];
        Arrays.fill(path,-1);
        //the path should start with source 0
        path[0]=0;
        if(dfs(mat,path,1,n)){ 
            return path;
        }
        return new int[]{-1};
    }
    public static boolean dfs(int[][] mat,int[] path,int pos,int n){
        if(pos==n){ //we traveresed all vertices
            //lets check if the last path reached has a connection to the source(first) vertex
            return mat[path[pos-1]][0]==1;
            //if there is a connection then we found a hamiltonian cycle
        }
        for(int v=1;v<n;v++){ //okay which neighbouring node should i choose
            //we are gonna do a two step verification
            if(isSafe(v,mat,path,pos)){ //step1:can we choose this vertex
                path[pos]=v; //lets traverse this vertex
                if(dfs(mat,path,pos+1,n)){ //step2:lets see if this path leads to a cycle
                    return true; 
                }
                path[pos]=-1; //we are not choosing this path(undo)
            }
        }
        //okay you are here means either you checked all paths or the current path doesnt lead to a cycle
        return false;
    }
    public static boolean isSafe(int v,int[][] mat,int[] path,int pos){
        // The vertex must be adjacent to the previous
        //lets say if we start of with pos=1
        //then we are picking vertex 1,this vertex should be a neighbour of pos[0] which is 0
        //not with pos[1] which is not decided yet
        if(mat[path[pos-1]][v]==0){ 
            return false;
        }
        // The vertex must not already be in the path
        for(int i=0;i<pos;i++){ //we have explored only until pos-1 yet
            if(path[i]==v){
                return false;
            }
        }
        return true;
    }
}

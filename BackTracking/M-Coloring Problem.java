//https://www.geeksforgeeks.org/problems/m-coloring-problem-1587115620/1
/*
here adjacency list gives us the nodes conected to its vertex which are in order
eg:0th vertex is connected to [1,3,2] nodes,likewise 1th vertex->[0,3] nodes
now our logic involves:
1.go through each vortex and assign a color to it from 1 to m
2.check safe condition while assiging colors to a vertex
3.safe condition->check if the connected nodes have the curr color of the vertex,
  if so then we cant assign the current color and choose a different color
4.we should undo the changes such that what happens if we didnt assign this color
  to this vertex
  
these small problems really help me understand backtracking and the control flow
*/
import java.util.*;
class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int[] colors=new int[adj.size()]; //initially all 0 (every vertex is colorless)
        //we are initiallizing the vertex here itself as a parameter
        //so there is no need to put a loop of vertexes
        return fun(adj,m,colors,0); //start from the first vertex
    }
    public boolean fun(ArrayList<ArrayList<Integer>> adj,int m,int[] colors,int vertex){
        //if all vertexes are filled safely
        if(vertex==adj.size()){
            return true;
        }
        //lets try different colors for the curr vertex
        //we color only from 1 , 0 means not yet colored
        for(int c=1;c<=m;c++){
            if(isSafe(adj,colors,c,vertex)){
                colors[vertex]=c;
                if(fun(adj,m,colors,vertex+1)){
                    return true;
                }
                colors[vertex]=0; // dont pick this color
            }
        }
        return false;
    }
    public boolean isSafe(ArrayList<ArrayList<Integer>> adj,int[] colors,int color,int vertex){
        ArrayList<Integer> neighbours=adj.get(vertex); //but the list is 0 based indexing
        for(int i:neighbours){
            if(colors[i]==color){ 
                return false;
            }
        }
        return true;
    }
}
//https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
// mat[][] = [ [1, 1, 0], 
//             [0, 1, 0], 
//             [0, 1, 1] ]
//as easy as for loop language
class Solution {
    public int celebrity(int mat[][]) {
        for(int i=0;i<mat.length;i++){
            boolean heishim=true;
            for(int j=0;j<mat[0].length;j++){
                if(j!=i && mat[i][j]==1){
                    heishim=false;
                    break;
                }
            }
            if(heishim){
                boolean ishehim=true;
                for(int k=0;k<mat.length;k++){
                    if(mat[k][i]==0){
                        ishehim=false;
                        break;
                    }
                }
                if(ishehim){
                    return i;
                }
            }
        }
        return -1;
    }
}
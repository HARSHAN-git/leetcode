//https://www.geeksforgeeks.org/problems/largest-square-formed-in-a-matrix0806/1https://www.geeksforgeeks.org/problems/largest-square-formed-in-a-matrix0806/1
class Solution {
    public int maxSquare(int mat[][]) {
        int n=mat.length;
        int m=mat[0].length;
        int[][] dp=mat;
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==1){
                    int top=0;
                    int left=0;
                    int topleft=0;
                    //top
                    if(i-1>=0){
                        top=mat[i-1][j];
                        //left
                        if(j-1>=0){
                            left=mat[i][j-1];
                            //topleft
                            if(i-1>=0 && j-1>=0){
                                topleft=mat[i-1][j-1];
                                dp[i][j]=1+Math.min(top,Math.min(left,topleft));
                            }
                        }
                    }
                }
            }
        }
        //lets find the max length
        int mx=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]>mx){
                    mx=mat[i][j];
                }
            }
        }
        return mx;
    }
}
// https://www.geeksforgeeks.org/problems/solve-the-sudoku-1587115621/1
/*
This guy is the king of backtracking
*/
class Solution {
  public void solveSudoku(int[][] mat) {
    solve(mat);
  }
  // fun to check if its possible to place the curr number in the cell
  public boolean ispossible(int num, int[][] mat, int r, int c) {
    // 1.check the entier row
    for (int i = 0; i < 9; i++) {
      if (mat[r][i] == num) {
        return false;
      }
    }
    // 2.check the entier column
    for (int i = 0; i < 9; i++) {
      if (mat[i][c] == num) {
        return false;
      }
    }
    // 3.check if the subbox contains this number
    // remeber these formulas to loop find starting indices of r,c in the box
    int starti = (r / 3) * 3;
    int startj = (c / 3) * 3;
    for (int i = starti; i < starti + 3; i++) {
      for (int j = startj; j < startj + 3; j++) {
        if (mat[i][j] == num) {
          return false;
        }
      }
    }
    return true;
  }
  // recursive function for backtracking
  public boolean solve(int[][] mat) {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        //check if its a empty cell
        if(mat[r][c]==0){
            // we should try number from 1 to 9
            for (int num = 1; num < 10; num++) {
              if (ispossible(num, mat, r, c)) {
                mat[r][c] = num;  // put
                if (solve(mat)) { // if the number i have put is correct then we get true
                  return true;
                }
                mat[r][c] = 0; // undo
              }
            }
            return false; //this is a important part because,you tried all numbers but its not possible
        }
      }
    }
    return true;
  }
}
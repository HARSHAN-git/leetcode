
//https://www.geeksforgeeks.org/problems/find-shortest-safe-route-in-a-matrix/1
//we gotta do bfs for this problem,no questions asked
//and one more thing,bfs do not need backtracking cause its a sigma sigma male sigma male ..uhm(..sorry)
//gotta mark the four sides of a landmine cause we cannot go through there
//after that leave everthing to bfs
import java.util.*;

class Solution {
    int[][] dir = { { 0, 1 }, { -1, 0 }, { 1, 0 }, { 0, -1 } };

    int shortestPath(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        mark(mat, n, m); // marking the four surroundings of the mine
        boolean[][] visited = new boolean[n][m];
        // queue for our bfs
        Queue<int[]> q = new LinkedList<>();
        // the left edge are the starting points for our search so lets add that to the
        // queue
        for (int i = 0; i < n; i++) {
            if (mat[i][0] != 0) { // only add safe cells dude
                q.offer(new int[] { i, 0, 1 }); // we need r,c, the distance travelled for the curr cell(cost)
                visited[i][0] = true;
            }
        }
        while (!q.isEmpty()) {
            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];
            int dist = cell[2];
            if (c == m - 1) {
                return dist; // the first time bfs reaching the cell is the shortest path
            }
            for (int[] d : dir) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr >= 0 && nc >= 0 && nr < n && nc < m && !visited[nr][nc] && mat[nr][nc] != 0) { // && instead of
                                                                                                      // || ,duh
                    visited[nr][nc] = true;
                    q.offer(new int[] { nr, nc, dist + 1 });
                }
            }
        }
        return -1; // if our bfs cannot reach the destination then nobody can
    }

    // fun to mark the four sides of a landmine
    void mark(int[][] mat, int n, int m) {
        // dont change the cells from the getgo it could mess up mistaking those as a
        // land mine
        // instead store those land mine cells and then you change them
        List<int[]> mines = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 0) {
                    mines.add(new int[] { i, j });
                }
            }
        }
        // now place mines on all four directions for each mine
        for (int[] mine : mines) {
            for (int[] d : dir) {
                int nr = mine[0] + d[0];
                int nc = mine[1] + d[1];
                if (nr < 0 || nc < 0 || nr >= n || nc >= m || mat[nr][nc] == 0) {
                    continue;
                }
                mat[nr][nc] = 0;
            }
        }
    }
}
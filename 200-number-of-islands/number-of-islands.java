
class Solution {
    public int numIslands(char[][] grid) {
        int nr = grid.length;
        int nc = grid[0].length;
        int cnt = 0;

        for (int i = 0; i < nr; i++) {
            for (int j = 0; j < nc; j++) {
                if (grid[i][j] == '1') {
                    cnt++;
                    dfs(grid, i, j, nr, nc);
                }
            }
        }
        return cnt;
    }

    public void dfs(char[][] grid, int i, int j, int nr, int nc) {

        if (i < 0 || i >= nr || j < 0 || j >= nc || grid[i][j] != '1') {
            return;
        }

        grid[i][j] = '0';

        dfs(grid, i, j + 1, nr, nc); // Right
        dfs(grid, i + 1, j, nr, nc); // Down
        dfs(grid, i, j - 1, nr, nc); // Left
        dfs(grid, i - 1, j, nr, nc); // Up
    }
}

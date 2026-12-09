class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // First row: can only come from LEFT, so keep adding
        for (int j = 1; j < n; j++) {
            grid[0][j] = grid[0][j] + grid[0][j-1];
        }

        // First column: can only come from TOP, so keep adding
        for (int i = 1; i < m; i++) {
            grid[i][0] = grid[i][0] + grid[i-1][0];
        }

        // Rest of boxes: Price + min(Top, Left)
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                grid[i][j] = grid[i][j] + Math.min(grid[i-1][j], grid[i][j-1]);
            }
        }

        return grid[m-1][n-1];
    }
}
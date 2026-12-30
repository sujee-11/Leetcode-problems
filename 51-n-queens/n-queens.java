class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] grid = new char[n][n];
        for (char[] c : grid) Arrays.fill(c, '.');
        backtrack(0, n, grid, new int[n], new int[2 * n - 1], new int[2 * n - 1], res);
        return res;
    }

    void backtrack(int col, int n, char[][] grid, int[] r, int[] l, int[] u, List<List<String>> res) {
        if (col == n) {
            List<String> b = new ArrayList<>();
            for (char[] c : grid) b.add(new String(c));
            res.add(b);
            return;
        }
        for (int row = 0; row < n; row++) {
            int li = row + col, ui = n - 1 + col - row;
            if (r[row] == 0 && l[li] == 0 && u[ui] == 0) {
                grid[row][col] = 'Q';
                r[row] = l[li] = u[ui] = 1;
                backtrack(col + 1, n, grid, r, l, u, res);
                grid[row][col] = '.';
                r[row] = l[li] = u[ui] = 0;
            }
        }
    }
}
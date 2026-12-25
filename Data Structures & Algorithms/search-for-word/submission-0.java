
class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        boolean vis[][] = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (board[i][j] == word.charAt(0)) {

                    vis[i][j] = true;

                    if (word.length() == 1) {
                        return true;
                    }

                    if (dfs(board, word, i, j, 1, vis)) {
                        return true;
                    }

                    vis[i][j] = false;
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, String word,
                       int i, int j, int idx,
                       boolean[][] vis) {

        if (idx == word.length()) {
            return true;
        }

        int row[] = {-1, 0, 1, 0};
        int col[] = {0, -1, 0, 1};

        for (int k = 0; k < 4; k++) {

            int nrow = i + row[k];
            int ncol = j + col[k];

            if (nrow >= 0 && nrow < board.length &&
                ncol >= 0 && ncol < board[0].length &&
                !vis[nrow][ncol] &&
                board[nrow][ncol] == word.charAt(idx)) {

                vis[nrow][ncol] = true;

                if (dfs(board, word, nrow, ncol,
                        idx + 1, vis)) {
                    return true;
                }

                // Backtracking
                vis[nrow][ncol] = false;
            }
        }

        return false;
    }
}

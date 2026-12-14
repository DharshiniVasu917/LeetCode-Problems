class Solution {
    char[][] board;
    int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {-1, -1}, {-1, 1}, {1, -1}, {0, -1}, {-1, 0}};
    int n;
    int m;
    public char[][] updateBoard(char[][] board, int[] click) {
        this.board = board;
        n = board.length;
        m = board[0].length;

        dfs(click[0], click[1]);

        return board;
    }
    private void dfs(int x, int y) {
        if(board[x][y] == 'M') {
            board[x][y] = 'X';
        } else {
            int count = 0;
            for (int i = 0; i < 8; i++) {
                int r = x + directions[i][0];
                int c = y + directions[i][1];

                if ((r < 0 || r >= n || c < 0 || c >= m)) {
                    continue;
                }
                if (board[r][c] == 'M' || board[r][c] == 'X') {
                    count++;
                }
            }
            if (count > 0) {
                board[x][y] = (char) (count + '0');
            } else {
                board[x][y] = 'B';
                for (int i = 0; i < 8; i++) {
                    int r = x + directions[i][0];
                    int c = y + directions[i][1];

                    if ((r < 0 || r >= n || c < 0 || c >= m)) {
                        continue;
                    }
                    if (board[r][c] == 'E') {
                        dfs(r, c);
                    }
                }
            }
        }
    }
}

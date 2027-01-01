/*
    My approach is to use Depth-First Search to explore all the regions with 'O's. I initially mark the region as unsafe and change this flag
    if the cell on the edge is reached. I store the cells of the currently explored region in the list, so if the region ends up being unsafe
    I iterate over that list and change the cell values. Additionally, I create a matrix of boolean values where each cell represents the
    processing state of the respective cell in the board matrix. I make this, so the matrix is processed only once.

    Time Complexity: O(M * N), where M - the number of rows, N - the number of columns
    Space Complexity: O(M * N)
*/

class Solution {
    public void solve(char[][] board) {
        boolean[][] visited = new boolean[board.length][board[0].length];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 'O' && !visited[i][j]) {
                    boolean[] isSafe = new boolean[1]; // the flag if the currently explored region is safe
                    List<int[]> region = new ArrayList<>(); // store the cells of the current region
                    
                    dfs(board, visited, isSafe, region, i, j);
                    
                    if (!isSafe[0]) { // update the unsafe cells
                        for (int[] cell : region) board[cell[0]][cell[1]] = 'X';
                    }
                }
            }
        }
    }

    public void dfs(char[][] board, boolean[][] visited, boolean[] isSafe, List<int[]> region, int i, int j) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[i].length) return;
        if (visited[i][j] || board[i][j] != 'O') return;

        visited[i][j] = true;
        region.add(new int[]{i, j});
        
        if (i == 0 || j == 0 || i == board.length - 1 || j == board[i].length - 1) isSafe[0] = true;
        
        dfs(board, visited, isSafe, region, i + 1, j); // bottom
        dfs(board, visited, isSafe, region, i - 1, j); // top
        dfs(board, visited, isSafe, region, i, j + 1); // right
        dfs(board, visited, isSafe, region, i, j - 1); // left
    }
}
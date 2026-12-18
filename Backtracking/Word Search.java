/*
    My approach is to use backtracking to find the provided word in the matrix. For each cell, if it matches the currently checked letter,
    four new paths are opened. Additionally, for each loop I maintain the constraint of using a particular letter only once by changing its
    value in the matrix to '.'.

    Time Complexity: O(m * n * 3^L)
    Space Complexity: O(1)
*/

class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (backtrack(board, word, i, j,0)) return true;
                }
            }
        }

        return false;
    }

    public boolean backtracking(char[][] board, String word, int i, int j, int k) {
        if (k == word.length() - 1) return true;

        char saved = board[i][j];
        board[i][j] = '.'; // change the current letter so it cannot be used anymore in the current loop

        boolean flag = false;

        // Check left
        if (j > 0) {
            if (board[i][j - 1] == word.charAt(k + 1)) {
                flag = flag || backtrack(board, word, i, j - 1, k + 1);
            }
        }

        // Check right
        if (j < board[i].length - 1) {
            if (board[i][j + 1] == word.charAt(k + 1)) {
                flag = flag || backtrack(board, word, i, j + 1, k + 1);
            }
        }

        // Check top
        if (i > 0) {
            if (board[i - 1][j] == word.charAt(k + 1)) {
                flag = flag || backtrack(board, word, i - 1, j, k + 1);
            }
        }

        // Check bottom
        if (i < board.length - 1) {
            if (board[i + 1][j] == word.charAt(k + 1)) {
                flag = flag || backtrack(board, word, i + 1, j, k + 1);
            }
        }

        board[i][j] = saved;

        return flag;
    }
}
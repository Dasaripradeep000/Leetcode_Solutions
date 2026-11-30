import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> results = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i =0; i< n; i++) {
            for (int j= 0; j<n; j++) {
                board[i][j] = '.';
            }
        }
        solve(0, board, results, n);
        return results;
    }

    public void solve(int row, char[][] board, List<List<String>> results, int n) {
        if (row == n) {
            results.add(printboard(board));
            return;
        }
        for (int col =0; col<n; col++) {
            if (isSafe(board, row, col, n)) {
                board[row][col] = 'Q';
                solve(row + 1, board, results, n);
                board[row][col] = '.'; 
            }
        }
    }
    public boolean isSafe(char[][] board, int row, int col, int n) {
        for (int i=0; i< row; i++) {
            if (board[i][col] == 'Q') 
            return false;
        }
        for (int i =row -1, j = col -1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') 
            return false;
        }
        for (int i= row- 1, j=col +1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') 
            return false;
        }
        return true;
    }

    public List<String> printboard(char[][] board) {
        List<String> res = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            res.add(new String(board[i]));
        }
        return res;
    }
}
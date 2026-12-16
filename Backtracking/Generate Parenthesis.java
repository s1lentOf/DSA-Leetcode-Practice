/*
    My approach is to use backtracking technique to generate all possible parenthesis combinations. By using backtracking, I can
    discard wrong combinations before even entering these paths. For each iteration, I try to move both ways: 1. By opening a new parenthesis; 
    2. By closing the current parenthesis. I maintain the flags 'used' and 'unclosed' to verify the availability. The base case is when
    the string reaches the length of n * 2.

    Time Complexity: O(n * 4^n)
    Space Complexity: O(n)
*/

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> results = new ArrayList<>();
        backtracking(n, 0, 0, new StringBuilder(), results);

        return results;
    }

    public void backtracking(int n, int used, int unclosed, StringBuilder curr, List<String> results) {
        if (curr.length() == n * 2) {
            results.add(curr.toString());
            return;
        }

        if (used < n) {
            curr.append("(");
            backtracking(n, used + 1, unclosed + 1, curr, results);
            curr.deleteCharAt(curr.length() - 1);
        }

        if (unclosed > 0) {
            curr.append(")");
            backtracking(n, used, unclosed - 1, curr, results);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
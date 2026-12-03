/*
 * AnyPush — AI explanation
 * Problem: M-Coloring Problem (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach:
 * This solution uses backtracking to color the graph vertex by vertex. For each
 * node, it tries every color from 1 to m, checks if the color conflicts with
 * any already-colored neighbors, and recursively attempts to color the rest
 * of the graph. If a dead end is reached, it backtracks by resetting the color.
 *
 * Complexity:
 * - Time Complexity: O(m^n) in the worst case, as each of the n nodes can
 *   potentially be assigned any of the m colors.
 * - Space Complexity: O(n) to store the color array and recursion call stack.
 *
 * Why this approach works well:
 * Backtracking is ideal here because the problem asks for the existence of a
 * valid coloring rather than an optimal one. Pruning the search space early
 * via isSafe() avoids exploring invalid branches entirely.
 *
 * What could be improved:
 * A naive brute-force approach would generate all m^n possible colorings
 * without checking constraints until the very end, resulting in immense wasted
 * work. While this backtracking solution is standard and optimal for general
 * graphs, it could be further optimized using Welsh-Powell or degree-based
 * heuristics to color more constrained nodes first.
 */

class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n = adj.size();
        int[] color = new int[n];
        return solve(0, adj, color, m, n);
    }

    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int m, int n) {
        if (node == n)
            return true;

        for (int c = 1; c <= m; c++) {
            if (isSafe(node, adj, color, c)) {
                color[node] = c;
                if (solve(node + 1, adj, color, m, n))
                    return true;
                color[node] = 0;
            }
        }

        return false;
    }

    private boolean isSafe(int node, ArrayList<ArrayList<Integer>> adj, int[] color, int c) {
        for (int neighbor : adj.get(node))
            if (color[neighbor] == c)
                return false;
        return true;
    }
}

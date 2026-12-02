/*
 * AnyPush — AI explanation
 * Problem: Bipartite Graph (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Core Idea:
 * Determine if the graph is bipartite (2-colorable) using Breadth-First Search (BFS).
 * We iterate through all vertices to handle disconnected components, coloring unvisited
 * nodes alternately (0 and 1). If an adjacent node already has the same color, a conflict
 * arises and the graph is not bipartite.
 *
 * Complexity:
 * - Time Complexity: O(V + E) since every vertex and edge is visited a constant number of times.
 * - Space Complexity: O(V) to store the color array and BFS queue.
 *
 * Why this approach:
 * BFS layer-by-layer traversal is ideal for cycle detection and distance/coloring problems
 * without risking the stack overflow overhead associated with deep DFS recursions on
 * dense graphs.
 *
 * Room for improvement:
 * A naive brute-force attempt would try every possible subset assignment (2^V), which is
 * exponential and completely impractical. While our BFS approach is optimal, using an
 * iterative DFS with an explicit stack could slightly reduce queue-overhead, though the
 * practical performance difference here is negligible.
 */

class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] color = new int[n];
        Arrays.fill(color, -1);

        ArrayDeque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                color[i] = 0;
                queue.offer(i);

                while (!queue.isEmpty()) {
                    int curr = queue.poll();
                    for (int next : adj.get(curr))
                        if (color[next] == -1) {
                            color[next] = 1 - color[curr];
                            queue.offer(next);
                        } else 
                            if (color[next] == color[curr])
                                return false;
                }
            }
        }

        return true;
    }
}

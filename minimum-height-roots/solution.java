/*
 * AnyPush — AI explanation
 * Problem: Minimum Height Roots (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach:
 * Finds the minimum height roots of a tree using topological pruning (onion peeling).
 * We iteratively strip away leaf nodes (degree 1) level by level until 1 or 2 nodes remain,
 * which are guaranteed to be the centers of the tree and thus yield the minimum possible height.
 *
 * Complexity:
 * - Time: O(V) because each node and edge is processed a constant number of times.
 * - Space: O(V) to store degrees, adjacency list, and queue arrays for level traversal.
 *
 * Why this approach:
 * A naive approach would compute the tree height from every possible node using BFS/DFS,
 * resulting in O(V^2) time, which fails for large trees. This peeling method avoids
 * redundant path calculations by working inward from the outer edges simultaneously.
 *
 * Room for improvement:
 * Using raw arrays as a queue avoids standard Collection overhead, but the solution
 * still relies on GeeksforGeeks' ArrayList-of-ArrayLists graph representation, which
 * incurs extra memory overhead and pointer chasing compared to a flat primitive CSR format.
 */

class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();
        if (n == 1) {
            ans.add(0);
            return ans;
        }

        int[] deg = new int[n];
        int[] leaves = new int[n];
        int head = 0, tail = 0;

        for (int i = 0; i < n; i++) {
            deg[i] = adj.get(i).size();
            if (deg[i] == 1)
                leaves[tail++] = i;
        }

        int remaining = n;
        while (remaining > 2) {
            int sz = tail - head;
            remaining -= sz;
            for (int i = 0; i < sz; i++) {
                int u = leaves[head++];
                for (int v : adj.get(u))
                    if (--deg[v] == 1)
                        leaves[tail++] = v;
            }
        }

        while (head < tail)
            ans.add(leaves[head++]);
        return ans;
    }
}

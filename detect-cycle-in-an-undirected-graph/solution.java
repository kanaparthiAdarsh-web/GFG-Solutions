/*
 * AnyPush — AI explanation
 * This solution employs Breadth-First Search (BFS) to detect cycles in an undirected graph. We systematically traverse the graph, marking nodes as visited and keeping track of their immediate parents. A cycle is identified when we encounter a node that has already been visited, and this visited node is *not* the direct parent of our current node, implying an alternate path has formed a loop.
 *
 * Time Complexity: O(V + E), as each vertex and edge is processed at most once during the BFS traversal.
 * Space Complexity: O(V) for the `visited` array, `parent` array, and the BFS queue.
 *
 * BFS is an excellent choice here due to its iterative nature, which inherently avoids potential stack overflow issues that can occur with recursive DFS on very deep graphs. It offers a clear and robust method for parent tracking and cycle detection in undirected graphs.
 *
 * A more naive DFS implementation without proper parent tracking could mistakenly identify a tree edge back to the immediate parent as a cycle. Alternatively, a Disjoint Set Union (DSU) approach could also solve this problem efficiently, offering a different algorithmic perspective.
 */

class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        ArrayDeque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                queue.offer(i);

                while (!queue.isEmpty()) {
                    int curr = queue.poll();
                    for (int next : adj.get(curr))
                        if (!visited[next]) {
                            visited[next] = true;
                            parent[next] = curr;
                            queue.offer(next);
                        } else if (next != parent[curr])
                            return true;
                }
            }
        }

        return false;
    }
}

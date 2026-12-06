/*
 * AnyPush — AI explanation
 * Problem: Ancestor Nodes in DAG (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Core Idea:
 * Treating the problem in reverse, for every node,
 */

class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(
        ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(n);
        for (int i = 0; i < n; i++)
            ans.add(new ArrayList<>());

        int[] vis = new int[n];
        int[] stack = new int[n];

        for (int anc = 0; anc < n; anc++) {
            int stamp = anc + 1;
            int top = 0;
            vis[anc] = stamp;
            stack[top++] = anc;

            while (top > 0) {
                int u = stack[--top];
                for (int v : adj.get(u))
                    if (vis[v] != stamp) {
                        vis[v] = stamp;
                        ans.get(v).add(anc);
                        stack[top++] = v;
                    }
            }
        }

        return ans;
    }
}

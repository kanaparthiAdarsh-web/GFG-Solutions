# Undirected Graph CycleSolved
> GeeksforGeeks · Medium · [problem](https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1)

## 📝 Problem

> Given an undirected graph with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.
>
> Return true if the graph contains a cycle; otherwise, return false.
>
> Note: The graph may consist of multiple connected components.
>
> Examples:
>
> Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]]
> Output: true
> Explanation:
>
> 1 -> 2 -> 0 -> 1 is a cycle.
>
> Input: adj[][] = [[1], [0, 2], [1, 3], [2]]
> Output: false
> Explanation:
>
> No cycle in the graph.

AnyPush tracked this solution across **1 step**.

## Journey
1. **Step 1 · first solve** _(2026-12-01)_  
   This solution employs Breadth-First Search (BFS) to detect cycles in an undirected graph. We systematically traverse the graph, marking nodes as visited and kee

> ✅ **Merged** — the per-step files were collapsed into `solution.java`. The journey above is the kept record.

## Current solution
See [`solution.java`](./solution.java).

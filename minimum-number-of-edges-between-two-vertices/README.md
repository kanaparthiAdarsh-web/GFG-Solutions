# Minimum Edges Between Two VerticesSolved
> GeeksforGeeks · Easy · [problem](https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1)

## 📝 Problem

> Given an undirected graph represented by an adjacency list adj[][] and two vertices u and v, find the minimum number of edges in a path from vertex u to vertex v.
>
> If no path exists between the two vertices, return -1.
>
> Examples:
>
> Input: adj[][] = [[1], [0, 2], [1, 3], [2, 4, 5], [3, 5], [4, 3]], u = 2, v = 5
>
> Output: 2
> Explanation: The path between vertex 2 and vertex 5: 2 -> 3 -> 5, has 2 edges.
>
> Input: adj[][] = [[2, 3], [2], [1, 0], [0], [5], [4]], u = 1, v = 5
>
> Output: -1
> Explanation: There is no path between the two vertices.

AnyPush tracked this solution across **1 step**.

## Journey
1. **Step 1 · first solve** _(2026-11-29)_  
   This solution efficiently finds the minimum edges using Breadth-First Search (BFS). BFS is optimal for unweighted graphs as it explores layer by layer, guarante

> ✅ **Merged** — the per-step files were collapsed into `solution.java`. The journey above is the kept record.

## Current solution
See [`solution.java`](./solution.java).

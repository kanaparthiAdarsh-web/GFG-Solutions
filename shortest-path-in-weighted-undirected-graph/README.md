# Shortest Path from Source to DestinationSolved
> GeeksforGeeks · Medium · [problem](https://www.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1)

## 📝 Problem

> Given an undirected weighted graph with V vertices numbered from 1 to V, represented by an adjacency list adj[][][], where adj[u] contains pairs [v, w] representing an undirected edge between vertices u and v with weight w.
>
> You are also given two vertices src and dest. Find the shortest path from src to dest.
>
> If multiple shortest paths exist with the same total weight, return the one whose sequence of vertices is lexicographically smallest.
> If no path exists between src and dest, return {-1}.
>
> Note: The graph contains only positive-weighted edges.
>
> Examples:
>
> Input: adj[][][] = [[[2, 2], [4, 1]], [[1, 2], [5, 5], [3, 4]], [[2, 4], [4, 3], [5, 1]], [[1, 1], [3, 3]], [[2, 5], [3, 1]]], src = 1, dest = 5
> Output: [1, 4, 3, 5]
> Explanation: The shortest path from vertex 1 to vertex 5 is 1 -> 4 -> 3 -> 5 with a total weight of 5.
>
>
> Input: adj[][][] = [[[2, 1], [3, 1]], [[1, 1], [4, 1], [5, 2]], [[1, 1], [4, 1]], [[2, 1], [3, 1], [6, 1]], [[2, 2], [6, 1]], [[4, 1], [5, 1]]], src = 1, dest = 6
> Output: [1, 2, 4, 6]
> Explanation: There are two shortest paths from 1 to 6 with total weight 3: 1 -> 2 -> 4 -> 6 and 1 -> 3 -> 4 -> 6.
> Since [1, 2, 4, 6] is lexicographically smaller, it is returned.
>
>
> Input: adj[][][] = [[[2, 4]], [[1, 4], [3, 2]], [[2, 2]], [[5, 1]], [[4, 1]]], src = 1, dest = 5
> Output: [-1]
> Explanation: Since there is no path between vertices 1 and 5, so return [-1].

AnyPush tracked this solution across **1 step**.

## Journey
1. **Step 1 · first solve** _(2026-12-18)_ — `v1.java`  
   (AnyPush: AI explanation unavailable — Failed to fetch)

## Current solution
See [`solution.java`](./solution.java).

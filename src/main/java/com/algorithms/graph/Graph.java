package com.algorithms.graph;

import java.util.*;

/**
 * Adjacency-list directed/undirected graph with BFS and DFS.
 */
public class Graph {

    private final int vertices;
    private final boolean directed;
    private final List<List<Integer>> adj;

    public Graph(int vertices, boolean directed) {
        this.vertices = vertices;
        this.directed = directed;
        adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int v) {
        adj.get(u).add(v);
        if (!directed) adj.get(v).add(u);
    }

    // ── BFS ────────────────────────────────────────────────────────────────
    /** Returns vertices reachable from src in BFS order. O(V + E) */
    public List<Integer> bfs(int src) {
        boolean[] visited = new boolean[vertices];
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        visited[src] = true;
        queue.offer(src);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            order.add(v);
            for (int neighbor : adj.get(v)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        return order;
    }

    // ── DFS ────────────────────────────────────────────────────────────────
    /** Returns vertices reachable from src in DFS order. O(V + E) */
    public List<Integer> dfs(int src) {
        boolean[] visited = new boolean[vertices];
        List<Integer> order = new ArrayList<>();
        dfsHelper(src, visited, order);
        return order;
    }

    private void dfsHelper(int v, boolean[] visited, List<Integer> order) {
        visited[v] = true;
        order.add(v);
        for (int neighbor : adj.get(v))
            if (!visited[neighbor]) dfsHelper(neighbor, visited, order);
    }

    // ── Topological Sort (Kahn's Algorithm) ────────────────────────────────
    /** O(V + E). Only valid for DAGs; returns empty list if cycle detected. */
    public List<Integer> topologicalSort() {
        int[] inDegree = new int[vertices];
        for (int u = 0; u < vertices; u++)
            for (int v : adj.get(u)) inDegree[v]++;

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < vertices; i++)
            if (inDegree[i] == 0) queue.offer(i);

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();
            result.add(u);
            for (int v : adj.get(u))
                if (--inDegree[v] == 0) queue.offer(v);
        }
        return (result.size() == vertices) ? result : Collections.emptyList();
    }

    // ── Dijkstra's Shortest Path ────────────────────────────────────────────
    /** O((V + E) log V). Requires non-negative weights. */
    public int[] dijkstra(int[][] weightedAdj, int src) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0], d = curr[1];
            if (d > dist[u]) continue;
            for (int[] edge : weightedAdj) {
                if (edge[0] == u) {
                    int v = edge[1], w = edge[2];
                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        pq.offer(new int[]{v, dist[v]});
                    }
                }
            }
        }
        return dist;
    }

    public int getVertices() { return vertices; }
}

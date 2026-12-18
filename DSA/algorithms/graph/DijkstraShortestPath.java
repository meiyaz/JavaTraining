package com.training.dsa.algorithms.graph;

import java.util.*;

/**
 * Dijkstra's Shortest Path Algorithm
 * Finds shortest path from source to all other nodes in a weighted graph
 */
public class DijkstraShortestPath {

    static class Edge {
        int destination;
        int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    // Dijkstra's algorithm implementation
    public static int[] dijkstra(List<List<Edge>> graph, int source) {
        int n = graph.size();
        int[] distances = new int[n];
        Arrays.fill(distances, Integer.MAX_VALUE);
        distances[source] = 0;

        // Priority queue to get minimum distance vertex
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{source, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int vertex = current[0];
            int currentDistance = current[1];

            // Skip if we already found a better path
            if (currentDistance > distances[vertex]) {
                continue;
            }

            // Check all neighbors
            for (Edge edge : graph.get(vertex)) {
                int neighbor = edge.destination;
                int newDistance = currentDistance + edge.weight;

                // If shorter path found
                if (newDistance < distances[neighbor]) {
                    distances[neighbor] = newDistance;
                    pq.add(new int[]{neighbor, newDistance});
                }
            }
        }

        return distances;
    }

    // Print shortest path from source to destination
    public static List<Integer> getPath(int[] distances, int[] parent, int destination) {
        List<Integer> path = new ArrayList<>();
        if (distances[destination] == Integer.MAX_VALUE) {
            return path; // No path exists
        }

        for (int node = destination; node != -1; node = parent[node]) {
            path.add(0, node);
        }
        return path;
    }

    public static void main(String[] args) {
        int n = 6; // Number of vertices
        List<List<Edge>> graph = new ArrayList<>();

        // Initialize graph
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges (directed graph)
        graph.get(0).add(new Edge(1, 4));
        graph.get(0).add(new Edge(2, 1));
        graph.get(1).add(new Edge(3, 1));
        graph.get(2).add(new Edge(1, 2));
        graph.get(2).add(new Edge(3, 5));
        graph.get(3).add(new Edge(4, 3));
        graph.get(4).add(new Edge(5, 1));

        int source = 0;
        int[] distances = dijkstra(graph, source);

        System.out.println("Shortest distances from node " + source + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("Node " + i + ": " + (distances[i] == Integer.MAX_VALUE ? "∞" : distances[i]));
        }

        // Example path reconstruction (would need parent array tracking)
        System.out.println("\nNote: For path reconstruction, we would need to track parent nodes");
        System.out.println("This implementation focuses on distance calculation");
    }
}
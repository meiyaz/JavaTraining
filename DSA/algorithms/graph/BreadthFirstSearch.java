package com.training.dsa.algorithms.graph;

import java.util.*;

/**
 * Breadth-First Search (BFS) Algorithm
 * Used for traversing graphs level by level
 */
public class BreadthFirstSearch {

    // Graph representation using adjacency list
    private Map<Integer, List<Integer>> graph;

    public BreadthFirstSearch() {
        this.graph = new HashMap<>();
    }

    // Add edge to the graph
    public void addEdge(int source, int destination) {
        graph.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
        graph.computeIfAbsent(destination, k -> new ArrayList<>()).add(source); // Undirected graph
    }

    // BFS traversal starting from a given node
    public void bfs(int startNode) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        System.out.println("BFS Traversal starting from node " + startNode + ":");

        while (!queue.isEmpty()) {
            int currentNode = queue.poll();
            System.out.print(currentNode + " ");

            // Visit all adjacent nodes
            for (int neighbor : graph.getOrDefault(currentNode, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Find shortest path between two nodes using BFS
    public List<Integer> shortestPath(int start, int end) {
        Map<Integer, Integer> parent = new HashMap<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);
        parent.put(start, null);

        boolean found = false;
        while (!queue.isEmpty() && !found) {
            int current = queue.poll();

            for (int neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    parent.put(neighbor, current);

                    if (neighbor == end) {
                        found = true;
                        break;
                    }
                }
            }
        }

        // Reconstruct path
        List<Integer> path = new ArrayList<>();
        if (found) {
            for (Integer node = end; node != null; node = parent.get(node)) {
                path.add(0, node);
            }
        }

        return path;
    }

    public static void main(String[] args) {
        BreadthFirstSearch bfs = new BreadthFirstSearch();

        // Create a sample graph
        bfs.addEdge(0, 1);
        bfs.addEdge(0, 2);
        bfs.addEdge(1, 3);
        bfs.addEdge(1, 4);
        bfs.addEdge(2, 5);
        bfs.addEdge(2, 6);

        // Perform BFS
        bfs.bfs(0);

        // Find shortest path
        List<Integer> path = bfs.shortestPath(0, 4);
        System.out.println("Shortest path from 0 to 4: " + path);
    }
}
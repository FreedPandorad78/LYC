package grafos;

import java.util.*;

public class BFS {
    private int V;
    private List<List<Integer>> adj;

    public BFS(int V) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int u, int to) {
        adj.get(u).add(to);
    }

    // BFS: Retorna el arreglo de "padres" para reconstruir el camino
    public int[] bfs(int start) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[V];
        int[] padres = new int[V];
        Arrays.fill(padres, -1);

        visited[start] = true;
        q.add(start);

        System.out.print("Orden de visita BFS: ");
        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    padres[neighbor] = node; // Guardamos de dónde venimos
                    q.add(neighbor);
                }
            }
        }
        System.out.println();
        return padres;
    }

    // Imprime el camino reconstruyendo desde el final hacia atrás
    public void mostrarCamino(int start, int end, int[] padres) {
        LinkedList<Integer> camino = new LinkedList<>();
        for (int at = end; at != -1; at = padres[at]) {
            camino.addFirst(at);
        }
        if (camino.getFirst() == start) {
            System.out.println("Camino más corto de " + start + " a " + end + ": " + camino);
        } else {
            System.out.println("No hay camino.");
        }
    }

    // DFS: Muestra la secuencia por la que pasa
    public void dfs(int start) {
        boolean[] visited = new boolean[V];
        System.out.print("Orden de visita DFS: ");
        dfsRec(start, visited);
        System.out.println();
    }

    private void dfsRec(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) dfsRec(neighbor, visited);
        }
    }

    public static void main(String[] args) {
        BFS g = new BFS(6);
        g.addEdge(0, 1); g.addEdge(1, 0);
        g.addEdge(0, 2); g.addEdge(1, 3);
        g.addEdge(2, 4); g.addEdge(3, 4);
        g.addEdge(4, 1); g.addEdge(3, 2);

        // Prueba BFS y camino
        int[] padres = g.bfs(0);
        g.mostrarCamino(0, 4, padres);

        // Prueba DFS
        g.dfs(0);
    }
}
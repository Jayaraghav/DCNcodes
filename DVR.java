import java.util.*;

public class DVR {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter number of routers: ");
        int n = scn.nextInt();
        scn.nextLine();

        int[][] cost = new int[n][n];
        System.out.println("\nEnter the cost adjacency matrix:");
        System.out.println("0 --> same node, 'INF' --> no direct link");

        // Read cost adjacency matrix
        for (int i = 0; i < n; i++) {
            String[] parts = scn.nextLine().trim().split("\\s+");
            for (int j = 0; j < n; j++) {
                if (parts[j].equalsIgnoreCase("INF"))
                    cost[i][j] = Integer.MAX_VALUE;
                else
                    cost[i][j] = Integer.parseInt(parts[j]);
            }
        }

        int[][] distance = new int[n][n];
        String[][] path = new String[n][n];

        // Compute Bellman-Ford for each router
        for (int src = 0; src < n; src++) {
            int[] parent = new int[n];
            distance[src] = bellmanFord(src, n, cost, parent);

            // Build paths using parent array
            for (int dest = 0; dest < n; dest++) {
                if (distance[src][dest] == Integer.MAX_VALUE) {
                    path[src][dest] = "No path";
                } else {
                    path[src][dest] = buildPath(src, dest, parent);
                }
            }
        }

        // Print Distance Table
        System.out.println("\nDistance Vector Routing Table:");
        System.out.print("\t");
        for (int i = 0; i < n; i++) System.out.print("R" + i + "\t");
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.print("R" + i + "\t");
            for (int j = 0; j < n; j++) {
                if (distance[i][j] == Integer.MAX_VALUE)
                    System.out.print("INF\t");
                else
                    System.out.print(distance[i][j] + "\t");
            }
            System.out.println();
        }

        // Print paths
        System.out.println("\nShortest Paths:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println("From R" + i + " to R" + j + ": " + path[i][j]);
            }
            System.out.println();
        }

        scn.close();
    }

    private static int[] bellmanFord(int src, int n, int[][] cost, int[] parent) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        // Relax all edges n-1 times
        for (int k = 0; k < n - 1; k++) {
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (cost[u][v] != Integer.MAX_VALUE && dist[u] != Integer.MAX_VALUE &&
                        dist[u] + cost[u][v] < dist[v]) {
                        dist[v] = dist[u] + cost[u][v];
                        parent[v] = u; // Track route
                    }
                }
            }
        }
        return dist;
    }

    private static String buildPath(int src, int dest, int[] parent) {
        List<Integer> route = new ArrayList<>();
        for (int v = dest; v != -1; v = parent[v]) {
            route.add(v);
        }
        Collections.reverse(route);

        // If source is not at the beginning, path is invalid
        if (route.get(0) != src)
            return "No path";

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < route.size(); i++) {
            sb.append("R").append(route.get(i));
            if (i < route.size() - 1) sb.append(" → ");
        }
        return sb.toString();
    }
}

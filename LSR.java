import java.util.*;

public class LSR {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter number of routers: ");
        int n = scn.nextInt();
        scn.nextLine();

        int[][] cost = new int[n][n];
        System.out.println("\nEnter the cost adjacency matrix:");
        System.out.println("(0 --> same node, 'INF' --> no direct link)");

        for (int i = 0; i < n; i++) {
            String[] parts = scn.nextLine().trim().split("\\s+");
            for (int j = 0; j < n; j++) {
                if (parts[j].equalsIgnoreCase("INF"))
                    cost[i][j] = Integer.MAX_VALUE;
                else
                    cost[i][j] = Integer.parseInt(parts[j]);
            }
        }

        int[][] shortest = new int[n][n];
        String[][] path = new String[n][n]; // To store paths

        for (int src = 0; src < n; src++) {
            int[] dist = new int[n];
            boolean[] visited = new boolean[n];
            int[] parent = new int[n];

            Arrays.fill(dist, Integer.MAX_VALUE);
            Arrays.fill(parent, -1);
            dist[src] = 0;

            for (int count = 0; count < n - 1; count++) {
                int i = minDistance(dist, visited);
                if (i == -1) break;
                visited[i] = true;

                for (int j = 0; j < n; j++) {
                    if (!visited[j] && cost[i][j] != Integer.MAX_VALUE &&
                        dist[i] != Integer.MAX_VALUE &&
                        dist[i] + cost[i][j] < dist[j]) {
                        dist[j] = dist[i] + cost[i][j];
                        parent[j] = i; // Track path
                    }
                }
            }

            shortest[src] = dist;

            // Build paths for each destination
            for (int dest = 0; dest < n; dest++) {
                if (dist[dest] == Integer.MAX_VALUE) {
                    path[src][dest] = "No path";
                } else {
                    path[src][dest] = buildPath(src, dest, parent);
                }
            }
        }

        // Print cost table
        System.out.println("\nShortest Path Cost:");
        System.out.print("\t");
        for (int i = 0; i < n; i++) System.out.print("R" + i + "\t");
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.print("R" + i + "\t");
            for (int j = 0; j < n; j++) {
                if (shortest[i][j] == Integer.MAX_VALUE)
                    System.out.print("INF\t");
                else
                    System.out.print(shortest[i][j] + "\t");
            }
            System.out.println();
        }

        // Print path table
        System.out.println("\nShortest Paths:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println("From R" + i + " to R" + j + ": " + path[i][j]);
            }
            System.out.println();
        }

        scn.close();
    }

    private static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIndex = -1;
        for (int i = 0; i < dist.length; i++) {
            if (!visited[i] && dist[i] <= min) {
                min = dist[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    private static String buildPath(int src, int dest, int[] parent) {
        List<Integer> route = new ArrayList<>();
        for (int v = dest; v != -1; v = parent[v]) {
            route.add(v);
        }
        Collections.reverse(route);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < route.size(); i++) {
            sb.append("R").append(route.get(i));
            if (i < route.size() - 1) sb.append(" → ");
        }
        return sb.toString();
    }
}

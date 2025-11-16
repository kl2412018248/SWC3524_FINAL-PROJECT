import java.util.Arrays;

public class MaritimeReliefRouteOptimization {

    // Distance Matrix (Adjacency Matrix)
    static int[][] distanceMatrix = {
            {0, 15, 25, 35},
            {15, 0, 30, 28},
            {25, 30, 0, 20},
            {35, 28, 20, 0}
    };

    // Location names
    static String[] locations = {"Port A", "Port B", "Relief Center C", "Relief Center D"};

    // Global variables to store the optimal path and its cost
    private static int minCostBacktracking = Integer.MAX_VALUE;
    private static String bestPathBacktracking = "";

    // Main public method to start the backtracking process
    public static String backtrackingTSP(int[][] dist) {
        // Reset global variables for a fresh run
        minCostBacktracking = Integer.MAX_VALUE;
        bestPathBacktracking = "";
        
        int n = dist.length;
        boolean[] visited = new boolean[n];
        
        // Start the tour from the first location (Port A)
        visited[0] = true;
        
        // Call the recursive helper function
        tspBacktracking(0, dist, visited, n, 1, 0, new StringBuilder(locations[0]));
        
        // Format and return the final result
        return String.format("Backtracking TSP Route: %s -> %s | Total Distance: %d nm", 
                             bestPathBacktracking, locations[0], minCostBacktracking);
    }

    // Private recursive helper method for backtracking
    private static void tspBacktracking(int currentPos, int[][] dist, boolean[] visited, 
                                        int n, int count, int cost, StringBuilder path) {
        // Base case: if all cities have been visited
        if (count == n) {
            int totalCost = cost + dist[currentPos][0];
            if (totalCost < minCostBacktracking) {
                minCostBacktracking = totalCost;
                bestPathBacktracking = path.toString();
            }
            return;
        }

        // Recursive step: explore unvisited neighbors
        for (int i = 0; i < n; i++) {
            // Pruning: if the path is not promising, skip it
            if (!visited[i] && (cost + dist[currentPos][i] < minCostBacktracking)) {
                visited[i] = true;
                path.append(" -> ").append(locations[i]);

                tspBacktracking(i, dist, visited, n, count + 1, cost + dist[currentPos][i], path);
                
                // Backtrack: undo the choice for the next iteration
                visited[i] = false;
                path.setLength(path.lastIndexOf(" -> "));
            }
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        String result = backtrackingTSP(distanceMatrix);
        System.out.println(result);
    }
}


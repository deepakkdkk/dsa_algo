import java.util.*;

class BellmanFord {
    public int[] bellmanFord(int V, int[][] edges, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, 100000000);
        dist[src] = 0;
        
        for(int k = 0; k < V - 1; k++){
            for(int i = 0; i < edges.length; i++){
                int u = edges[i][0];
                int v = edges[i][1];
                int weight = edges[i][2];
                
                if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                }
            }
        }
        
        // Check for negative cycles
        for(int i = 0; i < edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            int weight = edges[i][2];
            
            if (dist[u] != 100000000 && dist[u] + weight < dist[v]) {
                // Negative cycle detected
                return new int[]{-1};
            }
        }
        
        return dist;
        
    }
}

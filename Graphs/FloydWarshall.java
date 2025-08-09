public class FloydWarshall {
    public void floydWarshall(int[][] dist) {
       
       int[][] ans = new int[dist.length][dist[0].length];
       for(int i =0 ; i < dist.length; i++){
           for(int j = 0; j < dist.length; j++){
               ans[i][j] = dist[i][j];
           }
       }
       int len = dist.length;
       for(int k = 0; k < len; k++){
           for(int i = 0; i < len; i++){
               for(int j = 0; j < len; j++){
                   if(dist[i][k] != 100000000 && dist[k][j] != 100000000)
                   dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
               }
           }
       }
       
    }
} 
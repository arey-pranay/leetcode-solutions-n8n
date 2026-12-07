class Solution {
    // static int[] neigh = new int[]{-1,0,1,0,-1};
    // humko neighbour order chahiye-> r,l,b,t
    static int[] xNeigh = new int[]{0,0,1,-1};
    static int[] yNeigh = new int[]{1,-1,0,0};
    
    public int minCost(int[][] grid) {
        // har ek node ka minCost rkhle, ki wahan tk aane ke liye, minimum itna kharcha to krna pdega (dijkstra)
        int m = grid.length, n = grid[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int[][] minCost = new int[m][n];
        for(int[] temp : minCost) Arrays.fill(temp,Integer.MAX_VALUE);
        minCost[0][0] = 0;
        q.offerFirst(new int[]{0,0});
        while(!q.isEmpty()){
            int[] curr = q.pollFirst();
            int x = curr[0], y = curr[1];
            // if hum signs follow krte jaaye and we reach dest, then return 0;
            // chaaro neighbour me se jo next natural step hai, usko rkhlete hai front me
            // and baaki teeno neighbours me cost add krke unko last me rkhlege
            for(int i=0;i<4;i++){
                int X = x+xNeigh[i], Y = y+yNeigh[i];
                int cost = grid[x][y] == (i+1) ? 0 : 1;
                if(X<0 || Y<0 || X==m || Y==n || minCost[X][Y] <= minCost[x][y]+cost) continue;
                minCost[X][Y] = minCost[x][y] + cost;
                if(cost == 0) q.offerFirst(new int[]{X,Y});
                else q.offerLast(new int[]{X,Y});
            }
        }
        return minCost[m-1][n-1];
    }
}
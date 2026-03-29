class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m=grid.length, n= grid[0].length;
        int[][] dirs = new int[][] {{0,1}, {1,0}, {-1,0}, {0,-1}};

        Queue<int[]> q = new LinkedList<>(); // Queue for BFS

        // Add all possible potential starting points in queue
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] == 0)
                    q.add(new int[]{i, j});
            }
        }
        int level = 0;
        while(!q.isEmpty()) {
            level++;
            int[] cur = q.poll();

            for(int[] dir : dirs) {
                int x = cur[0]+dir[0], y = cur[1]+dir[1]; 
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == Integer.MAX_VALUE) {
                    grid[x][y] = grid[cur[0]][cur[1]] + 1; // Distance is previous cell + 1
                    q.add(new int[]{x, y});
                }
            }
        }
    }
}

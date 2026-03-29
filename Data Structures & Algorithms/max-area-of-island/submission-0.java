class Solution {
    int[][] dirs = new int[][] {{0,1}, {1,0}, {-1,0}, {0,-1}};
    int maxArea = 0;
    public int maxAreaOfIsland(int[][] grid) {
        int m=grid.length, n= grid[0].length;
        boolean[][] visited = new boolean[m][n];

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(!visited[i][j] && grid[i][j] == 1)
                    dfs(grid, i, j, m, n, visited);
            }
        }

        return maxArea;
    }

    private int dfs(int[][] grid, int i, int j, int m, int n, boolean[][] visited) {
        if(i<0 || i>m-1 || j<0 || j> n-1 || grid[i][j] == 0 || visited[i][j])
            return 0;
        // act on current cell
        visited[i][j] = true; // mark visited
        int area = 1;
        for(int[] dir : dirs) {
            area += dfs(grid, i+dir[0], j+dir[1], m, n, visited);
        }
        maxArea = Math.max(area, maxArea);
        return area;
    }
}

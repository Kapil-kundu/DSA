class Solution {

    public void dfs(char[][] grid, int i, int j) {
        
        int n = grid.length;
        int m = grid[0].length;

        if(i < 0 || j < 0 || i >= n || j >= m || grid[i][j] == '0') {
            return;
        }

        grid[i][j] = '0';

        int x[] = {-1, -1, -1, 0, 0, 1, 1, 1};
        int y[] = {-1, 0, 1, -1, 1, -1, 0, 1};

        for(int k = 0; k < 8; k++) {
            dfs(grid, i + x[k], j + y[k]);
        }


    }


    public int numIslands(char[][] grid) {
       
       int numberOfIslands = 0;

       int n = grid.length;
       int m = grid[0].length;

       int result = 0;

       for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == '1') {
                    result++;
                    dfs(grid, i, j);
                }
            }
       }

       return result;


    }
}


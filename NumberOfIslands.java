
/* 
======================== Number of Islands – Approach (DFS / BFS)===============================

            We can solve this problem using DFS (Depth-First Search). We can also solve it using BFS (Breadth-First Search).
            
            First, let's understand the problem.
            
            We are given a 2D grid containing 1s and 0s, where:
            
            1 represents land.
            
            0 represents water.
            
            Our task is to find the total number of islands in the given grid.
            
            An island is formed by connecting adjacent land cells. In this problem, we consider all 8 directions, including diagonals.
            
            Now, let's understand this with an example:
            
            1  1  1  0  1  0
            0  1  0  0  0  1
            1  1  0  0  1  0
            1  0  1  0  0  0
            0  0  0  0  1  0
            1  0  0  0  0  1
            
            If we consider all 8 directions, we have a total of 4 islands in this grid.
            
=========================     Approach   ===================================
            
            Now, let's understand how we are going to solve this problem.
            
            We will traverse the entire grid using two nested loops.
            
            At every iteration, we will check whether the current cell contains 1 or 0.
            
            If we find 0, it means the current cell is water, so we simply move to the next cell.
            
            If we find 1, it means we have discovered a new island. So, we increment our island count by one.
            
            Now, we start the DFS traversal from that cell and explore all 8 directions to find the connected land cells.
            
            Whenever we visit a land cell, we convert its value from 1 to 0. This ensures that we don't visit the same cell again.
            
            We continue this DFS traversal until we have visited all the connected land cells belonging to that island.
            
            Once the DFS is completed, we continue traversing the grid to find another unvisited land cell.
            
            We repeat this process until the entire grid has been traversed.
            
            Finally, we return the total number of islands.
    
*/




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


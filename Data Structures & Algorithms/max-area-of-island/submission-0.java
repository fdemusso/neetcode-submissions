class Solution {
    public int maxAreaOfIsland(int[][] grid) {

        int best = 0; 
        int rows = grid.length;
        int columns = (rows > 0) ? grid[0].length : 0;

        for (int i = 0 ; i < rows; i++){
            for(int j = 0; j < columns; j++){

                if (grid[i][j] == 1){

                int currentArea = 0;
                currentArea = dfs(grid, i, j);
                best = Math.max(currentArea, best);

                }

            }
        }


        return best;
        
    }


    private int dfs(int[][] grid, int row, int column){

        int sum = 0;

        if (row < 0 || column < 0 || row >= grid.length || column >= grid[0].length) return sum;
        if (grid[row][column] != 1) return sum;

        grid[row][column] = 2;
        sum++;

        sum += dfs(grid, row + 1, column);
        sum += dfs(grid, row - 1, column);
        sum += dfs(grid, row , column + 1);
        sum += dfs(grid, row , column - 1);

        return sum;
    }
}

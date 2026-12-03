class Solution {
    public int numIslands(char[][] grid) {

        int counter = 0; 
        int rows = grid.length;
        int columns = (rows > 0) ? grid[0].length : 0;

        for (int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){

                if (grid[i][j] == '1' ) { dfs(grid, i, j); counter++; }

            }
        }
        return counter;
        
    }

    private void dfs(char[][] grid, int row, int column){

        if( row < 0 || column < 0 || row >= grid.length || column >= grid[0].length) return;

        if (grid[row][column] != '1') return;

        grid[row][column] = '#';

        dfs(grid, row - 1, column);
        dfs(grid, row + 1, column);
        dfs(grid, row , column + 1);
        dfs(grid, row , column - 1);

        return;


    }
}

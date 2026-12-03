class Solution {
    public int orangesRotting(int[][] grid) {

        Deque<int[]> queue = new ArrayDeque<>();

        int minutes = -1;

        int rows = grid.length;
        int columns = (rows>0) ? grid[0].length : 0;

        int fresh = 0;

        for (int i = 0; i < rows; i++){
            for (int j = 0; j < columns; j++){

                if (grid[i][j] == 1) {fresh++;}
                else if ((grid[i][j]== 2)) {queue.offer(new int[]{i,j});}
         

            }
        }
        if (fresh == 0 ) return 0;

        while(! queue.isEmpty()){

            int size = queue.size();

            for (int i = 0; i < size; i++){

                int[] cords = queue.poll();
                int x = cords[0];
                int y = cords[1];
                
                if ( validate(grid, x + 1 , y) && grid[x + 1 ][y] == 1){

                    grid[x + 1][y] = 2;
                    fresh--;
                    queue.offer(new int[] {x + 1, y});

                }
                if (validate(grid,x - 1 , y) && grid[x - 1 ][y] == 1){

                    grid[x - 1][y] = 2;
                    fresh--;
                    queue.offer(new int[] {x - 1, y});
                    
                }
                if (validate(grid,x , y + 1) && grid[x][y +1] == 1){

                    grid[x][y + 1] = 2;
                    fresh--;
                    queue.offer(new int[] {x, y+1});
                    
                }
                if (validate(grid,x , y - 1) && grid[x][y - 1] == 1){

                    grid[x][y - 1] = 2;
                    fresh--;
                    queue.offer(new int[] {x, y- 1});
                    
                }
               


            }

            minutes++;

        }
        
        if (fresh == 0 ) return minutes;

        return -1;
    }

    private boolean validate(int grid[][], int r, int c) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length)
            return false;
        return true;
    }
}

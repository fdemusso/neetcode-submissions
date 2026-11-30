class Solution {
    public boolean isValidSudoku(char[][] board) {

    Set<Character>[] rows  = new HashSet[9];   
    Set<Character>[] cols  = new HashSet[9];   
    Set<Character>[] boxes = new HashSet[9];  

    for (int k = 0; k < 9; k++) rows[k] = new HashSet<>();
    for (int k = 0; k < 9; k++) cols[k] = new HashSet<>();
    for (int k = 0; k < 9; k++) boxes[k] = new HashSet<>();

    for (int i = 0; i < 9 ; i ++){
        for (int j = 0; j < 9; j++){

            if (board[i][j] == '.') continue;
            int box = (i / 3) * 3 + (j / 3);

            if (!rows[i].add(board[i][j])) return false;
            if (!cols[j].add(board[i][j])) return false;
            if (!boxes[box].add(board[i][j])) return false;

        }
    }
    return true;

        
    }
}

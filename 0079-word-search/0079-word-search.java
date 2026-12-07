class Solution {
    int[][] directions  = new int[][] {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(dfs(board, word, i, j, 0)){
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int j, int wordLen){
        if(wordLen == word.length()){
            return true;
        }

        if(i < 0 || j < 0 || i >= board.length || j >= board[0].length || board[i][j] != word.charAt(wordLen) || board[i][j] == '#'){
            return false;
        }

        char temp = board[i][j];
        board[i][j] = '#';

        for(int[] dir : directions){
            if (dfs(board, word, i + dir[0], j + dir[1], wordLen + 1)){
                board[i][j] = temp;
                return true;
            }
        }
        board[i][j] = temp;
        return false;
    }
}

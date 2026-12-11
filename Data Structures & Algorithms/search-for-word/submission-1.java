class Solution {
    int[][] dirs = {{0,1},{0,-1},{-1,0},{1,0}};
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(dfs(board, word, i, j, 0)) return true;
            }
        }
        return false;
    }

    public boolean dfs(char[][]board, String word, int r, int c, int k){
        if( k == word.length()){
            return true;
        }
        if(r < 0 || c < 0 || r >= board.length || c >= board[0].length){
            return false;
        }
        if(board[r][c] != word.charAt(k)) return false;
        char temp = board[r][c];
        board[r][c] = '#';

        boolean found = false;
        for (int[] d : dirs) {
            if (dfs(board, word, r + d[0], c + d[1], k + 1)) {
                found = true;
                break;
            }
        }

        board[r][c] = temp;
        return found;
    }
}

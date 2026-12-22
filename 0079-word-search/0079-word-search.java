class Solution {
    public boolean exist(char[][] board, String word) {
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(dfs(i, j, board, word, 0)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean dfs(int i, int j, char[][] board, String w, int k){
        if(k == w.length()) return true;
        if(i < 0 || i >= board.length || j < 0 || j >= board[0].length || board[i][j] != w.charAt(k)){
            return false;
        }
        char ch = board[i][j];
        board[i][j] = '.';
        boolean ok = dfs(i + 1, j, board, w, k + 1) || dfs(i - 1, j, board, w, k + 1) || dfs(i, j + 1, board, w, k + 1) ||
        dfs(i, j - 1, board, w, k + 1);
        board[i][j] = ch;
        return ok;
    }

}
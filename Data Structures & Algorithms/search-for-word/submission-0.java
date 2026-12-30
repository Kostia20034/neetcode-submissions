class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] seen = new boolean[board.length][board[0].length];
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                if(dfs(new StringBuilder(),board,word,seen,i,j)) return true;
            }
        }
        return false;
    }
    public boolean dfs(StringBuilder s, char[][] board, String word, boolean[][] seen, int i, int j){
        if(word.equals(s.toString())) return true;
        if(s.length() > word.length() || i < 0 || j < 0 || i >= board.length || j >= board[0].length || seen[i][j]) return false;
        s.append(board[i][j]);
        seen[i][j] = true;
        boolean res = 
        dfs(s,board,word,seen,i + 1,j) ||
        dfs(s,board,word,seen,i - 1,j) ||
        dfs(s,board,word,seen,i,j+1) ||
        dfs(s,board,word,seen,i,j-1);
        seen[i][j] = false;
        s.deleteCharAt(s.length() - 1);
        return res;
    }
}

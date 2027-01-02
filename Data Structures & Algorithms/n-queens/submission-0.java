class Solution {
    public List<List<String>> solveNQueens(int n) {
        String s = "";
        for(int i = 0; i < n; i++){
            s += '.';
        }
        List<String> grid = new ArrayList<>();
            for(int j = 0; j < n; j++){
                grid.add(s);
        }
        List<List<String>> res = new ArrayList<>();
        dfs(grid,0,res,n);
        return res;
    }

    public void dfs(List<String> grid, int r, List<List<String>> res,int n){
        if(r == n){
            res.add(new ArrayList<>(grid));
            return;
        }
            for(int j = 0; j < n; j++){
                if(checker(grid,r,j,n)){
                    char[] row = grid.get(r).toCharArray();
                    row[j] = 'Q';
                    grid.set(r,new String(row));
                    dfs(grid,r+1,res,n);
                    row[j] = '.';
                    grid.set(r,new String(row));
                }
            }
    }

    public boolean checker(List<String> grid, int r, int c,int n){
        for(int i = r - 1; i >= 0; i--){
            if(grid.get(i).charAt(c) == 'Q') return false;
        }
        int i = r-1;
        int j = c-1;
        while(i >= 0 && j >=0){
             if(grid.get(i).charAt(j) == 'Q') return false;
             i--;
             j--;
        }
        i = r-1;
        j = c+1;
        while(i >= 0 && j < n){
             if(grid.get(i).charAt(j) == 'Q') return false;
             i--;
             j++;
    }
    return true;
    }
}

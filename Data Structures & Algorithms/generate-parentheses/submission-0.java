class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
      dfs(n,n,new StringBuilder(),res);  
      return res;
    }

    public void dfs(int i, int j, StringBuilder s, List<String> list){
        if(i == 0 && j == 0){
            list.add(s.toString());
            return;
        }
        if(i > j || i < 0 || j < 0) return;
        s.append(')');
        dfs(i,j-1,s,list);
        s.deleteCharAt(s.length() - 1);

        s.append('(');
        dfs(i-1,j,s,list);
        s.deleteCharAt(s.length() - 1);
    }
}

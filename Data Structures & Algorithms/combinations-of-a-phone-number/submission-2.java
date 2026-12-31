class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits.length() == 0) return res;
         String[] list = {
    "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
};
    dfs(0,list,res,new StringBuilder(),digits);
    return res;
}
    public void dfs(int index, String[] list, List<String> res, StringBuilder s, String digits){
        if(index == digits.length()){
            res.add(s.toString());
            return;
        } 
        char d = digits.charAt(index);
            for(char c : list[d - '0'].toCharArray()){
            s.append(c);
            dfs(index+1,list,res,s,digits);
            s.deleteCharAt(s.length() - 1);
            }
    }
}

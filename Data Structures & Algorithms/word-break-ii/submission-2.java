class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        List<String> res = new ArrayList<>();
        dfs(s,set,res,0,s.length(),new StringBuilder());
        return res;
    }

    public void dfs(String s, Set<String> set, List<String> res, int index,int n, StringBuilder b){
        if(index == n){
            res.add(b.toString().trim());
            return;
        }
        for(int i = index; i < n; i++){
            String word = s.substring(index, i + 1);
            if(set.contains(word)){
                b.append(word);
                b.append(" ");
                dfs(s,set,res,i+1,n,b);
                for(int j = 0; j < word.length();j++){
                    if(b.length() > 0) b.deleteCharAt(b.length() - 1);
                }

                if(b.length() > 0) b.deleteCharAt(b.length() - 1);
            }
        }
    }
}
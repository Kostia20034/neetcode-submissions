class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        dfs(new StringBuilder(s),0,new ArrayList<>(), res);
        return res;
    }

    public void dfs(StringBuilder s,int index, List<String> list, List<List<String>> res ){
        if(index == s.length()){
            res.add(new ArrayList<>(list));
            return;
        }
        StringBuilder temp = new StringBuilder();
        for(int i = index; i < s.length(); i++){
            temp.append(s.charAt(i));
            if(isPalindrom(temp.toString())){
                list.add(temp.toString());
                dfs(s,i+1,list,res);
                list.remove(list.size() - 1);
            }
        }
    }

    public boolean isPalindrom(String s){
        int l = 0;
        int r = s.length() - 1;
        while(l < r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}

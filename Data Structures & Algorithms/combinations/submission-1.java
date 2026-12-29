class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(1,n,k,new ArrayList<>(), result);
        return result;
    }

    public void dfs(int i, int n, int k, List<Integer> list, List<List<Integer>> res){
            if(list.size() == k){
                res.add(new ArrayList<>(list));
                return;
            }
            if(i > n - k + list.size() + 1) return;
        list.add(i);
        dfs(i+1,n,k,list,res);
        list.remove(list.size() - 1);

        dfs(i+1,n,k,list,res);
    }
}
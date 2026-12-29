class Solution {
    public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> list = new LinkedList<>();
    boolean[] used = new boolean[nums.length];
    dfs(nums,new ArrayList<>(), used, list);
    return list;
    }

    public void dfs(int[] nums, List<Integer> temp, boolean[] used, List<List<Integer>> res){
        if(temp.size() == nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }

        for(int i = 0; i < nums.length; i++){
            if(used[i]) continue;
            temp.add(nums[i]);
            used[i] = true;
            dfs(nums,temp,used,res);
            used[i] = false;
            temp.remove(temp.size() - 1);
        }
    }
}

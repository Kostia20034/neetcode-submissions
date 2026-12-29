class Solution {
    public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> list = new LinkedList<>();
    dfs(nums,new ArrayList<>(), new HashSet<>(), list);
    return list;
    }

    public void dfs(int[] nums, List<Integer> temp, Set<Integer> set, List<List<Integer>> res){
        if(temp.size() == nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }

        for(int i = 0; i < nums.length; i++){
            if(set.contains(nums[i])) continue;
            temp.add(nums[i]);
            set.add(nums[i]);
            dfs(nums,temp,set,res);
            set.remove(nums[i]);
            temp.remove(temp.size() - 1);
        }
    }
}

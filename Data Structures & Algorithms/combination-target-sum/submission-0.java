class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        dfs(nums,0, new ArrayList<>(), target, list);
        return list;
    }
    public void dfs(int[] nums, int index, List<Integer> temp, int target, List<List<Integer>> result){
        if(index == nums.length || target < 0) return;
        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        dfs(nums,index,temp,target - nums[index], result);
        temp.remove(temp.size() - 1);

        dfs(nums,index + 1,temp ,target,result);
    }
}

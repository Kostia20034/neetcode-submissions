class Solution {
    public int subsetXORSum(int[] nums) {
        return dfs(nums,0,0);
    }

    public int dfs(int[] nums, int index, int total){
        if(index == nums.length) return total;

        int include = dfs(nums, index + 1, total ^ nums[index]);
        int exclude = dfs(nums,index + 1, total);
        return include + exclude;
    }
}
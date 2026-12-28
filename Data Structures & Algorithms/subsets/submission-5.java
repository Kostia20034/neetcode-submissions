class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(nums,0,new ArrayList<>(), result);
        return result;
    }

    public void dfs(int[] nums, int index, List<Integer> temp, List<List<Integer>> result){
        if(nums.length == index){
            result.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        dfs(nums,index+1,temp,result);
        temp.remove(temp.size() - 1);

        dfs(nums,index + 1,temp, result);
    }
}

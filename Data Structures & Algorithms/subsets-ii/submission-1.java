class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        dfs(0,nums, new ArrayList<>(), res);
        return res;
    }


    public void dfs(int start, int nums[], List<Integer> temp, List<List<Integer>> list){
            list.add(new ArrayList<>(temp));
        for(int i = start; i < nums.length; i++){
            if(i > start && nums[i] == nums[i - 1]) continue;
                    temp.add(nums[i]);
                    dfs(i+1,nums,temp,list);
                    temp.remove(temp.size() - 1);
        }
    }
}

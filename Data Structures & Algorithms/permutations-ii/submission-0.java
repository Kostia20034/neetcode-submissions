class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        boolean[] seen = new boolean[nums.length];
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(0,nums,seen,new ArrayList<>(), res);
        return res;
    }

    public void dfs(int root, int[] nums, boolean[] seen, List<Integer> list, List<List<Integer>> res){
        if(list.size() == nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i = 0; i < nums.length; i++){
            if(seen[i]) continue;
            list.add(nums[i]);
            seen[i] = true;
            dfs(i,nums,seen,list,res);
            seen[i] = false;
            list.remove(list.size() - 1);
            while(i < nums.length - 1 && nums[i] == nums[i+1]) i++;
        }
    }
}
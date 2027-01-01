class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for(int n : nums){
            sum += n;
        }
        if(nums.length < k || sum % k != 0) return false;
        boolean[] visited = new boolean[nums.length];
        int target = sum / k;
        return dfs(nums,k,visited,target,target);
    }

    public boolean dfs(int[] nums, int k, boolean[] visited, int currentsum, int target){
        if(k == 1 && currentsum == 0) return true;
        if(currentsum == 0){
            currentsum = target;
            k--;
        } 

        for(int i = 0; i < nums.length; i++){
            if(visited[i]) continue;
            if(currentsum - nums[i] >= 0){
                visited[i] = true;
                if(dfs(nums,k,visited,currentsum - nums[i], target)) return true;
                visited[i] = false;
                if (target == currentsum || target - nums[i] == 0) return false;
            }

        }
        return false;
    }
}
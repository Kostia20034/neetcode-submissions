class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum = 0;
        for(int a : matchsticks){
            sum += a;
        }
        
        if(matchsticks.length < 4 || sum % 4 != 0) return false;
        int target = sum / 4;
        for(int a : matchsticks){
            if(a > target) return false;
        }
        boolean[] seen = new boolean[matchsticks.length];
        Arrays.sort(matchsticks);
        return dfs(matchsticks,seen,target,target,0);
    }

    public boolean dfs(int[] num, boolean[] seen, int target,int base,int index){
        if(index == num.length && target == 0) return true;
        if(target == 0) target = base;
        for(int i = 0; i < num.length;i++){
            if(seen[i]) continue;
            if(target - num[i] >= 0){
                seen[i] = true;
                if(dfs(num,seen,target - num[i],base,index+1)) return true;
                seen[i] = false;
            }
            if (target == base || target - num[i] == 0) return false;
        }
        return false;
    }
}
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        for(int i=1;i<n;i++){
            nums[i]+=nums[i-1];
        }    
        for(int i=1;i<n;i++){
            cost[i]+=cost[i-1];
        }
        long[] dp=new long[n+1];
        Arrays.fill(dp,Long.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<=n;i++){
            for(int j=0;j<i;j++){
                long subcost=cost[i-1]-(j==0?0:cost[j-1]);
                long remainingcost=cost[n-1]-(j==0?0:cost[j-1]);
                long total=dp[j]+nums[i-1]*subcost+k*remainingcost;
                dp[i]=Math.min(dp[i],total);
            }
        }
        return dp[n];
    }
}
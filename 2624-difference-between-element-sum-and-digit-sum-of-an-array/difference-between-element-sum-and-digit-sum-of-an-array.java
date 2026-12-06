class Solution {
    public int differenceOfSum(int[] nums) {
        int sum=0,sum1=0;
        for(int num:nums){
            sum+=num;
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]<10) sum1+=nums[i];
            else{
                while(nums[i]>0){
                    int x=nums[i]%10;
                    sum1+=x;
                    nums[i]/=10;
                }
            }
        }    
        return Math.abs(sum-sum1);
    }
}
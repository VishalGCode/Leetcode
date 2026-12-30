class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n=nums.length;
        int ans=0, flip=0;
        int[] fliped=new int[n];
        for(int i=0;i<n;i++){
            if(i>=k) flip^=fliped[i-k];
            int curr=nums[i]^flip;
            if(curr==0){
                if(i+k>n) return -1;
                fliped[i]=1;
                flip^=1;
                ans++;
            }
        }
        return ans;
    }
}
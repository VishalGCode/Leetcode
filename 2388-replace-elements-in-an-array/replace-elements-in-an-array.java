class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            for(int j=0;j<2;j+=2){
                int idx=map.get(operations[i][j]);
                nums[idx]=operations[i][j+1];  
                map.remove(operations[i][j]);
                map.put(operations[i][j+1],idx);  
            }
        }
        return nums;
    }
}
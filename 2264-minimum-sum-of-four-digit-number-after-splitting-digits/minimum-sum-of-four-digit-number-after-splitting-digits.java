class Solution {
    public int minimumSum(int num) {
        int[] digits = new int[4];
        for(int i=0;i<4;i++){
            digits[i]=num%10;
            num/=10;
        }
        Arrays.sort(digits);
        int x=10*digits[0]+1*digits[3];
        int y=10*digits[1]+1*digits[2];
        return x+y;
    }
}
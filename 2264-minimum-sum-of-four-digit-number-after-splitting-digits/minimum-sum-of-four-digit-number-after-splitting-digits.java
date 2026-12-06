class Solution {
    public int minimumSum(int num) {
        int[] digits = String.valueOf(num).chars().map(c -> c - '0').toArray();
        Arrays.sort(digits);
        int x=10*digits[0]+1*digits[3];
        int y=10*digits[1]+1*digits[2];
        return x+y;
    }
}
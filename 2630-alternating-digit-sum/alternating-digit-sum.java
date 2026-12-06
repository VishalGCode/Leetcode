class Solution {
    public int alternateDigitSum(int n) {
        int sum=0;
        int length = String.valueOf(Math.abs(n)).length();///3
        while(n>0){
            int x=n%10;
            if(length%2==0) sum-=x;
            else sum+=x;
            n/=10;
            length-=1;
        }    
        return sum;
    }
}
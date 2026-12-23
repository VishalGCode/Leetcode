class Solution {
    public long appealSum(String s) {
        long sum=0;
        int[] pos=new int[26];
        Arrays.fill(pos,-1);
        long curr=0;
        for(int i=0;i<s.length();i++){
            int c=s.charAt(i)-'a';
            curr+=(i-pos[c]);
            sum+=curr;
            pos[c]=i;
        }
        return sum;   
    }
}
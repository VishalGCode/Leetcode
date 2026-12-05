class Solution {
    public String resultingString(String s) {
        StringBuilder ans=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(ans.length()>0){
                int t=Math.abs(ans.charAt(ans.length()-1)-ch);
                if(t==1||t==25){
                    ans.deleteCharAt(ans.length()-1);
                    continue;
                }
            }
            ans.append(ch);
        }            
        return ans.toString();
    }
}
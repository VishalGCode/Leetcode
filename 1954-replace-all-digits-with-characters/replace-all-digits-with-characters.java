class Solution {
    public String replaceDigits(String s) {
        StringBuilder result=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2!=0) result.append((char)(s.charAt(i-1)+s.charAt(i)-'0'));
            else result.append(s.charAt(i));
        }    
        return result.toString();
    }
}
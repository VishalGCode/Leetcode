class Solution {
    public int secondHighest(String s) {
        Set<Integer> set=new HashSet<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)) set.add(Character.getNumericValue(c));
        }    
        if(set.size()<2) return -1;
        List<Integer> digits=new ArrayList<>(set);
        Collections.sort(digits);
        return digits.get(digits.size()-2);
    }
}
class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map=new HashMap<>();
        for(char c: s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int remove=map.size()-k;
        List<Integer> freq=new ArrayList<>(map.values());
        Collections.sort(freq);
        int delete=0;
        for(int i=0;i<remove;i++){
            delete+=freq.get(i);
        }
        return delete;
    }
}
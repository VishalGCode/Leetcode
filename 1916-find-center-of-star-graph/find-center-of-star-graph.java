class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int[] edge:edges){
            for(int node:edge){
                // int node=edges[i][j];
                int count=map.getOrDefault(node,0)+1;
                if(count==edges.length) return node;
                map.put(node,count);
            }
        }
        return -1;
    }
}
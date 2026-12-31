class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[0].length;j++){
                int node=edges[i][j];
                int count=map.getOrDefault(node,0)+1;
                if(count==edges.length) return node;
                map.put(node,count);
            }
        }
        return -1;
    }
}
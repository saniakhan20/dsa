class Solution {
    public int findCenter(int[][] edges) {
        int m=edges.length;
        for(int i=0;i<m-1;i++)
        {
            if(edges[i][0]==edges[i+1][1] || edges[i][0]==edges[i+1][0]) return edges[i][0] ;
            if(edges[i][1]==edges[i+1][0] || edges[i][1]==edges[i+1][1]) return edges[i][1];
        }
        return 0;
    }
}
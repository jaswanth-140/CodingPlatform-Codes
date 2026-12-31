class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> m=new HashMap<>();
        int i,j;
        for(i=0;i<edges.length;i++)
        {
            for(j=0;j<edges[i].length;j++)
            {
                int t=edges[i][j];
                m.put(t,m.getOrDefault(t,0)+1);
            }
        }
        int ans=0;
        for(int ele:m.keySet())
        {
            if(m.get(ele)>=2)
            {
                ans=ele;
            }
        }
        return ans;
    }
}
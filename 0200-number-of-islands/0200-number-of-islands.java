class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int[] di={-1,0,1,0};
        int[] dj={0,1,0,-1};
        int i,j;
        boolean[][] vis=new boolean[n][m];
        int count=0;
        for(i=0;i<n;i++)
        {
            for(j=0;j<m;j++)
            {
                if(grid[i][j]=='1'&&!vis[i][j])
                {
                    count++;
                    Queue<Pair> q=new LinkedList<>();
                    q.add(new Pair(i,j));
                    vis[i][j]=true;
                    while(!q.isEmpty())
                    {
                        Pair p=q.remove();
                        int x=p.i;
                        int y=p.j;
                        vis[x][y]=true;
                        for(int k=0;k<4;k++)
                        {
                            int ni=x+di[k];
                            int nj=y+dj[k];
                            if(ni>=0&&nj>=0&&ni<n&&nj<m&&!vis[ni][nj]&&grid[ni][nj]=='1')
                            {
                                q.add(new Pair(ni,nj));
                                vis[ni][nj]=true;
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
class Pair{
    int i,j;
    Pair(int i,int j)
    {
        this.i=i;
        this.j=j;
    }
}
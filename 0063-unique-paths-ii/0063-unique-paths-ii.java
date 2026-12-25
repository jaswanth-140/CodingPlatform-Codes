class Solution {
    public int uniquePathsWithObstacles(int[][] o) {
        int n=o.length;
        int m=o[0].length;
        int i,j;
        int[][] dp=new int[n][m];

        for(i=0;i<n;i++)
        {
            if(i==0)
            {
                if(o[i][0]==1)
                {
                    dp[i][0]=0;
                }
                else
                {
                    dp[i][0]=1;
                }
            }
            else if(o[i][0]==0&&dp[i-1][0]==1)
            {
                dp[i][0]=1;
            }
            else if(o[i][0]==1||dp[i-1][0]==0)
            {
                dp[i][0]=0;
            }
        }

        for(j=1;j<m;j++)
        {
            if(o[0][j]==0&&dp[0][j-1]==1)
            {
                dp[0][j]=1;
            }
            else
            {
                dp[0][j]=0;
            }
        }

        for(i=1;i<n;i++)
        {
            for(j=1;j<m;j++)
            {
                if(o[i][j]==0)
                {
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
                else
                {
                    dp[i][j]=0;
                }
            }
        }
        return dp[n-1][m-1];
    }
}
import java.util.*;

public class ninja2d_dp {
    public static int nin(int day, int last, int[][] p, int[][] dp )
    {
        if(dp[day][last] != -1) return dp[day][last];
        if(day==0)
        {
            int max=0;
            for(int i=0;i<2;i++)
            {
                if(i != last)
                {max=Math.max(max,p[0][i]);}
            }
            return dp[day][last]=max;
        }
        int max1=0;
        for(int i=0;i<2;i++)
        {
            if(i != last)
            {
                int act = p[day][i] + nin(day-1, i,p,dp);
                max1=Math.max(max1,act);
            }
        }
        return dp[day][last]=max1;

    }
    static int maxnin(int n, int[][] p)
    {
        int[][] dp = new int[n][4];
        for(int[] row : dp)
        {
            Arrays.fill(row,-1);
        }
        return nin(n-1,3,p,dp);
    }

    public static void main(String[] args) {
        int[][] points = {{10, 40, 70},
                {20, 50, 80},
                {30, 60, 90}};

        int n = points.length;
        System.out.println(maxnin(n, points));
    }
}

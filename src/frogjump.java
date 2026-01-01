//import java.util.*;
//public class frogjump {
//    public static int solve(int idx,int[] height,int[] dp)
//    {
//        if(idx==0)return 0;
//        if(dp[idx] != -1 ) return dp[idx];
//        int j2=Integer.MAX_VALUE;
//        int j1=solve(idx-1,height,dp) + Math.abs(height[idx]-height[idx-1]);
//        if(idx>1)
//        {
//            j2=solve(idx-2,height,dp) + Math.abs(height[idx]-height[idx-2]);
//        }
//        return Math.min(j1,j2);
//    }
//
//    public static void main(String[] args) {
//        int[] height={30,10,60 , 10 , 60 , 50};
//        int n=height.length;
//        int[] dp = new int[n+1];
//        Arrays.fill(dp,-1);
//        System.out.println(solve(n-1,height,dp));
//
//
//    }
//}

import java.util.*;
class frogjump{
    public static void main(String[] args) {

        int[] height={30,10,60,10,60,50};
        int n=height.length;
        int prev=0;
        int prev2=0;
        for(int i=1;i<n;i++){

            int jumpTwo = Integer.MAX_VALUE;
            int jumpOne= prev + Math.abs(height[i]-height[i-1]);
            if(i>1)
                jumpTwo = prev2 + Math.abs(height[i]-height[i-2]);

            int cur_i=Math.min(jumpOne, jumpTwo);
            prev2=prev;
            prev=cur_i;

        }
        System.out.println(prev);
    }
}

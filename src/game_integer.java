import java.util.*;
public class game_integer{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        int t=sc.nextInt();
        while( t-- > 0)
        {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] a = new int[n];
            int sum=0;
            int max=0;
            for(int j=0 ; j<n; j++)
            {
                a[j]=sc.nextInt();
                sum += a[j];
                max=Math.max(max,a[j]);
            }
            int distribution = (sum + x -1)/x;
            System.out.println(Math.max(max,distribution));
        }
    }
}
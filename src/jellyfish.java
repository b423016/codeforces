import java.util.*;
public class jellyfish {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            long a=sc.nextLong();
            long b=sc.nextLong();
            long n=sc.nextLong();
            long sum = b;
            for(int i=0;i<n;i++)
            {
                int x=sc.nextInt();
                sum += Math.min(a-1,x);
                
            }
            System.out.println(sum);
        }
    }
}

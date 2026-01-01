import java.util.*;
class  maxplus{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int[] arr=new int[n];
            int max=0;
            for(int i=0;i<n;i++) {
                arr[i] = sc.nextInt();
                max=Math.max(max,arr[i]);

            }
            if(n%2==0)
            {
                System.out.println(max);
            }
            else{
                System.out.println(max + n/2 - 1);
            }

        }
        sc.close();
    }

}
import java.util.Scanner;
public class Wrong_subs {
    public static int sub(int n,  int k)
    {
        for(int i=0;i<k;i++)
        {
            if(n%10==0)
                n=n/10;
            else{
                n=n-1;
            }
        }
        return n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        System.out.println(sub(n, k));
        sc.close();
    }
}
